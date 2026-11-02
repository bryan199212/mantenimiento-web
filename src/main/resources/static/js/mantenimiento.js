// js/mantenimiento.js
let modalMantenimiento;
let listaMantenimientos = [];

document.addEventListener('DOMContentLoaded', async () => {
    modalMantenimiento = new bootstrap.Modal(document.getElementById('modalMantenimiento'));
    await cargarMotoresEnSelect();
    await listarMantenimientos();
});

async function cargarMotoresEnSelect() {
    const motores = await api.getMotores();
    const select = document.getElementById('id_motor');
    select.innerHTML = '<option value="">Seleccione un equipo...</option>';
    motores.forEach(m => {
        // Mostramos el área y el código para que el operador sepa cuál elegir
        select.innerHTML += `<option value="${m.idMotor}">${m.nombreArea} - ${m.codigoEquipo} (${m.equipo})</option>`;
    });
}

async function listarMantenimientos() {
    listaMantenimientos = await api.getMantenimientos(); // Necesitamos agregar esto a api.js
    const tbody = document.getElementById('tablaMantenimientos');
    tbody.innerHTML = '';

    listaMantenimientos.forEach(m => {
        const estadoColor = m.estadoOt === 'CERRADO' ? 'bg-success' : (m.estadoOt === 'EN PROCESO' ? 'bg-warning text-dark' : 'bg-danger');

        tbody.innerHTML += `
            <tr>
                <td><strong>${m.numeroOt || '-'}</strong></td>
                <td>${m.fechaReporte || '-'}</td>
                <td>${m.codigoEquipo || '-'} <br><small class="text-muted">${m.tareaMantenimiento ? m.tareaMantenimiento.substring(0, 30) + '...' : ''}</small></td>
                <td>${m.tipoMantenimiento}</td>
                <td>${m.sistema || '-'}</td>
                <td>${m.fechaPlanificada ? m.fechaPlanificada.replace('T', ' ') : '-'}</td>
                <td><span class="badge ${estadoColor}">${m.estadoOt}</span></td>
                <td>${m.tecnicoLider || '-'}</td>
                <td class="text-center">
                    <button class="btn btn-sm btn-info text-white" onclick="verFicha(${m.idMotor})" title="Ver Ficha Motor"><i class="bi bi-gear"></i></button>
                    <button class="btn btn-sm btn-primary" onclick="editarOrden(${m.idMantenimiento})" title="Editar"><i class="bi bi-pencil"></i></button>
                    <button class="btn btn-sm btn-danger" onclick="eliminarOrden(${m.idMantenimiento})" title="Eliminar"><i class="bi bi-trash"></i></button>
                </td>
            </tr>
        `;
    });
}

function nuevaOrden() {
    document.getElementById('formMantenimiento').reset();
    document.getElementById('id_mantenimiento').value = '';
    document.getElementById('tituloModalMantenimiento').textContent = 'Registrar Nueva Orden de Trabajo';
    modalMantenimiento.show();
}

function editarOrden(id) {
    const m = listaMantenimientos.find(x => x.idMantenimiento === id);
    if (!m) return;

    document.getElementById('id_mantenimiento').value = m.idMantenimiento;
    document.getElementById('numero_ot').value = m.numeroOt || '';
    document.getElementById('fecha_reporte').value = m.fechaReporte || '';
    document.getElementById('id_motor').value = m.idMotor;
    document.getElementById('tecnico_lider').value = m.tecnicoLider || '';
    document.getElementById('tipo_mantenimiento').value = m.tipoMantenimiento || 'MONITOREO CONDICIONES';
    document.getElementById('tipo_actividad').value = m.tipoActividad || 'NO PROGRAMADO';
    document.getElementById('sistema').value = m.sistema || '';

    document.getElementById('fecha_planificada').value = m.fechaPlanificada || '';
    document.getElementById('horas_mantenimiento').value = m.horasMantenimiento || '';
    document.getElementById('estado_ot').value = m.estadoOt || 'ABIERTO';

    document.getElementById('fecha_inicial_real').value = m.fechaInicialReal || '';
    document.getElementById('fecha_final_real').value = m.fechaFinalReal || '';
    document.getElementById('horas_reales').value = m.horasReales || '';
    document.getElementById('horometro').value = m.horometro || '';

    if (m.requiereParada !== null && m.requiereParada !== undefined) {
        document.getElementById('requiere_parada').value = m.requiereParada.toString();
    }
    document.getElementById('hr_mto_24').value = m.hrMto24 || '';

    document.getElementById('tarea_mantenimiento').value = m.tareaMantenimiento || '';
    document.getElementById('operaciones').value = m.operaciones || '';
    document.getElementById('materiales').value = m.materiales || '';
    document.getElementById('personal').value = m.personal || '';
    document.getElementById('backlog_observaciones').value = m.backlogObservaciones || '';

    document.getElementById('tituloModalMantenimiento').textContent = 'Editar Orden de Trabajo';
    modalMantenimiento.show();
}

async function guardarOrden() {
    const id = document.getElementById('id_mantenimiento').value;

    // Construimos el objeto
    const data = {
        idMotor: parseInt(document.getElementById('id_motor').value),
        numeroOt: document.getElementById('numero_ot').value,
        fechaReporte: document.getElementById('fecha_reporte').value || null,
        tecnicoLider: document.getElementById('tecnico_lider').value,
        tipoMantenimiento: document.getElementById('tipo_mantenimiento').value,
        tipoActividad: document.getElementById('tipo_actividad').value,
        sistema: document.getElementById('sistema').value,
        fechaPlanificada: document.getElementById('fecha_planificada').value || null,
        horasMantenimiento: parseFloat(document.getElementById('horas_mantenimiento').value) || null,
        estadoOt: document.getElementById('estado_ot').value,
        fechaInicialReal: document.getElementById('fecha_inicial_real').value || null,
        fechaFinalReal: document.getElementById('fecha_final_real').value || null,
        horasReales: parseFloat(document.getElementById('horas_reales').value) || null,
        horometro: parseFloat(document.getElementById('horometro').value) || null,
        requiereParada: document.getElementById('requiere_parada').value === 'true',
        hrMto24: parseFloat(document.getElementById('hr_mto_24').value) || null,
        tareaMantenimiento: document.getElementById('tarea_mantenimiento').value,
        operaciones: document.getElementById('operaciones').value,
        materiales: document.getElementById('materiales').value,
        personal: document.getElementById('personal').value,
        backlogObservaciones: document.getElementById('backlog_observaciones').value
    };

    try {
        if (id) {
            await api.actualizarMantenimiento(id, data); // Necesitas agregar esto en api.js
        } else {
            await api.crearMantenimiento(data); // Necesitas agregar esto en api.js
        }
        modalMantenimiento.hide();
        await listarMantenimientos();
    } catch (e) {
        alert("Error al guardar la OT: " + e.message);
    }
}

async function eliminarOrden(id) {
    if (confirm('¿Eliminar esta Orden de Trabajo?')) {
        await api.eliminarMantenimiento(id); // Necesitas agregar esto en api.js
        await listarMantenimientos();
    }
}

function verFicha(idMotor) {
    window.location.href = `motor.html?id=${idMotor}`;
}