// js/motores.js
let listaMotores = [];
let modalMotor;

document.addEventListener('DOMContentLoaded', async () => {
    modalMotor = new bootstrap.Modal(document.getElementById('modalMotor'));
    await cargarAreasEnSelect();
    await listarMotores();
});

async function cargarAreasEnSelect() {
    const areas = await api.getAreas();
    const select = document.getElementById('id_area');
    select.innerHTML = '<option value="">Seleccione un área...</option>';
    areas.forEach(a => select.innerHTML += `<option value="${a.idArea}">${a.nombreArea}</option>`);
}

async function listarMotores() {
    listaMotores = await api.getMotores();
    const tbody = document.getElementById('tablaMotores');
    tbody.innerHTML = '';

    // ==========================================
    // 1. Calcular los KPIs (Tarjetas de arriba)
    // ==========================================
    const total = listaMotores.length;
    const operativos = listaMotores.filter(m => m.estadoOperativo === 'Operativo').length;
    const mantenimiento = listaMotores.filter(m => m.estadoOperativo === 'Mantenimiento').length;
    const conVfd = listaMotores.filter(m => m.tieneVfd).length;

    document.getElementById('kpiTotal').textContent = total;
    document.getElementById('kpiOperativos').textContent = operativos;
    document.getElementById('kpiMantenimiento').textContent = mantenimiento;
    document.getElementById('kpiVFD').textContent = conVfd;

    // ==========================================
    // 2. Llenar la tabla con todos los datos
    // ==========================================
    listaMotores.forEach(m => {
        const colorEstado = m.estadoOperativo === 'Operativo' ? 'bg-success' :
            (m.estadoOperativo === 'Mantenimiento' ? 'bg-warning text-dark' : 'bg-danger');

        const vfdBadge = m.tieneVfd
            ? `<span class="badge bg-success">SÍ</span>`
            : `<span class="badge bg-secondary">NO</span>`;

        tbody.innerHTML += `
            <tr>
                <td><strong>${m.codigoEquipo}</strong></td>
                <td>${m.equipo}</td>
                <td>${m.nombreArea}</td>
                <td>${m.marca || '-'}</td>
                <td>${m.modelo || '-'}</td>
                <td>
                    ${m.potencia || '-'} 
                    ${m.potenciaKw ? `<br><small class="text-muted">${m.potenciaKw} kW</small>` : ''}
                </td>
                <td>${m.voltaje || '-'}</td>
                <td>${m.amperaje || '-'}</td>
                <td>
                    ${m.rpm ? m.rpm + ' RPM' : '-'} 
                    ${m.frecuenciaHz ? `<br><small class="text-muted">${m.frecuenciaHz} Hz</small>` : ''}
                </td>
                <td>${vfdBadge}</td>
                <td>${m.tipoArranque || '-'}</td>
                <td><span class="badge ${colorEstado}">${m.estadoOperativo}</span></td>
                <td class="text-center">
                    <button class="btn btn-sm btn-info text-white" onclick="verFicha(${m.idMotor})" title="Ver Ficha"><i class="bi bi-eye"></i></button>
                    <button class="btn btn-sm btn-primary" onclick="editarMotor(${m.idMotor})" title="Editar"><i class="bi bi-pencil"></i></button>
                    <button class="btn btn-sm btn-danger" onclick="eliminarMotor(${m.idMotor})" title="Eliminar"><i class="bi bi-trash"></i></button>
                </td>
            </tr>
        `;
    });
}

function nuevoMotor() {
    document.getElementById('formMotor').reset();
    document.getElementById('id_motor').value = '';
    document.getElementById('tituloModalMotor').textContent = 'Nuevo Motor';
    modalMotor.show();
}

async function editarMotor(id) {
    const m = await api.getMotor(id);
    document.getElementById('id_motor').value = m.idMotor;
    document.getElementById('codigo_equipo').value = m.codigoEquipo;
    document.getElementById('equipo').value = m.equipo;
    document.getElementById('id_area').value = m.idArea;
    document.getElementById('marca').value = m.marca || '';
    document.getElementById('modelo').value = m.modelo || '';
    document.getElementById('potencia').value = m.potencia || '';
    document.getElementById('potencia_kw').value = m.potenciaKw || '';
    document.getElementById('voltaje').value = m.voltaje || '';
    document.getElementById('amperaje').value = m.amperaje || '';
    document.getElementById('rpm').value = m.rpm || '';
    document.getElementById('frecuencia_hz').value = m.frecuenciaHz || '';
    document.getElementById('tiene_vfd').value = m.tieneVfd ? 'true' : 'false';
    document.getElementById('tipo_arranque').value = m.tipoArranque || '';
    document.getElementById('estado_operativo').value = m.estadoOperativo;
    document.getElementById('observaciones').value = m.observaciones || '';

    document.getElementById('tituloModalMotor').textContent = 'Editar Motor';
    modalMotor.show();
}

async function guardarMotor() {
    const id = document.getElementById('id_motor').value;
    const data = {
        codigoEquipo: document.getElementById('codigo_equipo').value,
        equipo: document.getElementById('equipo').value,
        idArea: parseInt(document.getElementById('id_area').value),
        marca: document.getElementById('marca').value,
        modelo: document.getElementById('modelo').value,
        potencia: document.getElementById('potencia').value,
        potenciaKw: parseFloat(document.getElementById('potencia_kw').value) || null,
        voltaje: document.getElementById('voltaje').value,
        amperaje: document.getElementById('amperaje').value,
        rpm: parseInt(document.getElementById('rpm').value) || null,
        frecuenciaHz: parseInt(document.getElementById('frecuencia_hz').value) || 60,
        tieneVfd: document.getElementById('tiene_vfd').value === 'true',
        tipoArranque: document.getElementById('tipo_arranque').value,
        estadoOperativo: document.getElementById('estado_operativo').value,
        observaciones: document.getElementById('observaciones').value
    };

    try {
        if (id) await api.actualizarMotor(id, data);
        else await api.crearMotor(data);
        modalMotor.hide();
        await listarMotores();
    } catch (e) { alert("Error al guardar: " + e.message); }
}

async function eliminarMotor(id) {
    if (confirm('¿Eliminar este motor?')) {
        await api.eliminarMotor(id);
        await listarMotores();
    }
}

function verFicha(id) {
    window.location.href = `motor.html?id=${id}`;
}

function filtrarMotores() {
    const filtro = document.getElementById('buscarMotor').value.toLowerCase();
    document.querySelectorAll('#tablaMotores tr').forEach(fila => {
        fila.style.display = fila.innerText.toLowerCase().includes(filtro) ? '' : 'none';
    });
}