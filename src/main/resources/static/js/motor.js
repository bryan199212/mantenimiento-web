// js/motor.js
let idMotor = null;
let graficoMegados = null;
let graficoVibraciones = null;

document.addEventListener('DOMContentLoaded', async () => {
    const params = new URLSearchParams(window.location.search);
    idMotor = params.get('id');

    if (!idMotor) {
        alert("No se especificó un motor.");
        window.location.href = 'motores.html';
        return;
    }

    await cargarFichaMotor();
    await cargarMegados();
    await cargarVibraciones();
});

async function cargarFichaMotor() {
    const m = await api.getMotor(idMotor);

    // Header
    document.getElementById('motorCodigo').textContent = m.codigoEquipo;
    document.getElementById('motorEquipo').innerHTML = `<i class="bi bi-gear me-1"></i> ${m.equipo}`;
    document.getElementById('headerEstado').innerHTML = `<span class="header-status ${m.estadoOperativo === 'Operativo' ? 'operativo' : 'fuera'}">● ${m.estadoOperativo}</span>`;

    // Tabla de características completas
    document.getElementById('infoCodigo').textContent = m.codigoEquipo;
    document.getElementById('infoEquipo').textContent = m.equipo;
    document.getElementById('infoArea').textContent = m.nombreArea;
    document.getElementById('infoEstado').textContent = m.estadoOperativo;
    document.getElementById('infoMarca').textContent = m.marca || '-';
    document.getElementById('infoModelo').textContent = m.modelo || '-';
    document.getElementById('infoPotencia').textContent = m.potencia || '-';
    document.getElementById('infoPotenciaKw').textContent = m.potenciaKw ? `${m.potenciaKw} kW` : '-';
    document.getElementById('infoVoltaje').textContent = m.voltaje || '-';
    document.getElementById('infoAmperaje').textContent = m.amperaje || '-';
    document.getElementById('infoRPM').textContent = m.rpm ? `${m.rpm} RPM` : '-';
    document.getElementById('infoFrecuencia').textContent = m.frecuenciaHz ? `${m.frecuenciaHz} Hz` : '-';

    // VFD
    document.getElementById('infoTieneVfd').innerHTML = m.tieneVfd
        ? `<span class="badge bg-success">SÍ</span>`
        : `<span class="badge bg-secondary">NO</span>`;
    document.getElementById('infoTipoArranque').textContent = m.tipoArranque || '-';
    document.getElementById('infoFabVfd').textContent = m.fabricanteVfd || '-';
    document.getElementById('infoModVfd').textContent = m.modeloVfd || '-';

    // Observaciones
    document.getElementById('infoObservaciones').textContent = m.observaciones || 'Sin observaciones.';
}

// ==========================================
// GRÁFICO DE MEGADOS
// ==========================================
async function cargarMegados() {
    const megados = await api.getMegadosPorMotor(idMotor);
    const tbody = document.getElementById('tablaMegados');
    tbody.innerHTML = '';

    if (megados.length === 0) {
        tbody.innerHTML = '<tr><td colspan="6" class="text-center text-muted">No hay megados registrados</td></tr>';
        return;
    }

    const fechas = [], datosL1 = [], datosL2 = [], datosL3 = [];
    const megadosOrdenados = [...megados].reverse();

    megadosOrdenados.forEach((meg, index) => {
        fechas.push(meg.fechaMegado);
        datosL1.push(meg.l1TMohm);
        datosL2.push(meg.l2TMohm);
        datosL3.push(meg.l3TMohm);

        tbody.innerHTML += `
            <tr>
                <td>${index + 1}</td>
                <td>${meg.fechaMegado}</td>
                <td>${meg.voltajePrueba} V</td>
                <td>${meg.l1TMohm} MΩ</td>
                <td>${meg.l2TMohm} MΩ</td>
                <td>${meg.l3TMohm} MΩ</td>
            </tr>
        `;
    });

    const ctx = document.getElementById('graficoTendencia').getContext('2d');
    if (graficoMegados) graficoMegados.destroy();

    graficoMegados = new Chart(ctx, {
        type: 'line',
        data: {
            labels: fechas,
            datasets: [
                { label: 'Bobina L1-T', data: datosL1, borderColor: '#dc3545', borderWidth: 2, tension: 0.3, pointRadius: 4 },
                { label: 'Bobina L2-T', data: datosL2, borderColor: '#0d6efd', borderWidth: 2, tension: 0.3, pointRadius: 4 },
                { label: 'Bobina L3-T', data: datosL3, borderColor: '#ffc107', borderWidth: 2, tension: 0.3, pointRadius: 4 }
            ]
        },
        options: {
            responsive: true, maintainAspectRatio: false,
            plugins: { legend: { position: 'top' }, title: { display: true, text: 'Tendencia de Resistencia de Aislamiento (MΩ)' } },
            scales: { y: { beginAtZero: false, title: { display: true, text: 'Megaohmios (MΩ)' } } }
        }
    });
}

// ==========================================
// GRÁFICO DE VIBRACIONES
// ==========================================
async function cargarVibraciones() {
    const vibraciones = await api.getVibracionesPorMotor(idMotor);
    const tbody = document.getElementById('tablaVibraciones');
    tbody.innerHTML = '';

    if (vibraciones.length === 0) {
        tbody.innerHTML = '<tr><td colspan="9" class="text-center text-muted">No hay vibraciones registradas</td></tr>';
        return;
    }

    const fechas = [];
    const llH = [], llV = [], llA = [];
    const laH = [], laV = [], laA = [];

    const vibracionesOrdenadas = [...vibraciones].reverse();

    vibracionesOrdenadas.forEach((v, index) => {
        fechas.push(v.fechaMedicion);
        llH.push(v.llHorizontal); llV.push(v.llVertical); llA.push(v.llAxial);
        laH.push(v.laHorizontal); laV.push(v.laVertical); laA.push(v.laAxial);

        tbody.innerHTML += `
            <tr>
                <td>${index + 1}</td>
                <td>${v.fechaMedicion}</td>
                <td>${v.rpm || '-'}</td>
                <td>${v.llHorizontal || '-'}</td>
                <td>${v.llVertical || '-'}</td>
                <td>${v.llAxial || '-'}</td>
                <td>${v.laHorizontal || '-'}</td>
                <td>${v.laVertical || '-'}</td>
                <td>${v.laAxial || '-'}</td>
            </tr>
        `;
    });

    const ctx = document.getElementById('graficoVibraciones').getContext('2d');
    if (graficoVibraciones) graficoVibraciones.destroy();

    graficoVibraciones = new Chart(ctx, {
        type: 'line',
        data: {
            labels: fechas,
            datasets: [
                { label: 'Lado Libre - Horizontal', data: llH, borderColor: '#dc3545', borderWidth: 2, tension: 0.3 },
                { label: 'Lado Libre - Vertical', data: llV, borderColor: '#0d6efd', borderWidth: 2, tension: 0.3 },
                { label: 'Lado Acople - Horizontal', data: laH, borderColor: '#198754', borderWidth: 2, tension: 0.3 },
                { label: 'Lado Acople - Vertical', data: laV, borderColor: '#ffc107', borderWidth: 2, tension: 0.3 }
            ]
        },
        options: {
            responsive: true, maintainAspectRatio: false,
            plugins: { legend: { position: 'top' }, title: { display: true, text: 'Tendencia de Vibraciones (mm/s)' } },
            scales: { y: { beginAtZero: true, title: { display: true, text: 'Velocidad de Vibración' } } }
        }
    });
}

// ==========================================
// MODALES Y GUARDADO
// ==========================================
function abrirModalMegado() {
    document.getElementById('formMegado').reset();
    document.getElementById('fecha_megado').value = new Date().toISOString().split('T')[0];
    new bootstrap.Modal(document.getElementById('modalMegado')).show();
}

async function guardarMegado() {
    const data = {
        idMotor: parseInt(idMotor),
        fechaMegado: document.getElementById('fecha_megado').value,
        voltajePrueba: parseInt(document.getElementById('voltaje_prueba').value) || 500,
        l1TMohm: parseFloat(document.getElementById('l1_t').value) || 0,
        l2TMohm: parseFloat(document.getElementById('l2_t').value) || 0,
        l3TMohm: parseFloat(document.getElementById('l3_t').value) || 0
    };
    await api.crearMegado(data);
    bootstrap.Modal.getInstance(document.getElementById('modalMegado')).hide();
    await cargarMegados();
}

function abrirModalVibracion() {
    document.getElementById('formVibracion').reset();
    document.getElementById('fecha_vibracion').value = new Date().toISOString().split('T')[0];
    new bootstrap.Modal(document.getElementById('modalVibracion')).show();
}

async function guardarVibracion() {
    const data = {
        idMotor: parseInt(idMotor),
        fechaMedicion: document.getElementById('fecha_vibracion').value,
        rpm: parseInt(document.getElementById('rpm').value) || null,
        llHorizontal: parseFloat(document.getElementById('ll_h').value) || null,
        llVertical: parseFloat(document.getElementById('ll_v').value) || null,
        llAxial: parseFloat(document.getElementById('ll_a').value) || null,
        laHorizontal: parseFloat(document.getElementById('la_h').value) || null,
        laVertical: parseFloat(document.getElementById('la_v').value) || null,
        laAxial: parseFloat(document.getElementById('la_a').value) || null
    };
    await api.crearVibracion(data);
    bootstrap.Modal.getInstance(document.getElementById('modalVibracion')).hide();
    await cargarVibraciones();
}