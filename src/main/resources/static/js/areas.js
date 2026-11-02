let listaAreas = [];
let modalArea;

document.addEventListener('DOMContentLoaded', async () => {
    modalArea = new bootstrap.Modal(document.getElementById('modalArea'));
    await listarAreas();
});

async function listarAreas() {
    listaAreas = await api.getAreas();
    const motores = await api.getMotores(); // Para contar los motores por área

    const tbody = document.getElementById('tablaAreas');
    tbody.innerHTML = '';

    // KPIs
    document.getElementById('kpiTotalAreas').textContent = listaAreas.length;
    document.getElementById('kpiTotalMotores').textContent = motores.length;
    const promedio = listaAreas.length > 0 ? (motores.length / listaAreas.length).toFixed(1) : 0;
    document.getElementById('kpiPromedio').textContent = promedio;

    listaAreas.forEach(a => {
        const cantMotores = motores.filter(m => m.idArea === a.idArea).length;
        tbody.innerHTML += `
            <tr>
                <td><strong>${a.nombreArea}</strong></td>
                <td class="text-center"><span class="badge bg-info text-dark">${cantMotores} motores</span></td>
                <td class="text-center">
                    <button class="btn btn-sm btn-primary" onclick="editarArea(${a.idArea})"><i class="bi bi-pencil"></i></button>
                    <button class="btn btn-sm btn-danger" onclick="eliminarArea(${a.idArea})"><i class="bi bi-trash"></i></button>
                </td>
            </tr>
        `;
    });
}

function nuevaArea() {
    document.getElementById('formArea').reset();
    document.getElementById('id_area').value = '';
    document.getElementById('tituloModalArea').textContent = 'Nueva Área';
    modalArea.show();
}

function editarArea(id) {
    const a = listaAreas.find(x => x.idArea === id);
    document.getElementById('id_area').value = a.idArea;
    document.getElementById('nombre_area').value = a.nombreArea;
    document.getElementById('tituloModalArea').textContent = 'Editar Área';
    modalArea.show();
}

async function guardarArea() {
    const id = document.getElementById('id_area').value;
    const data = { nombreArea: document.getElementById('nombre_area').value };
    try {
        if (id) await api.actualizarArea(id, data);
        else await api.crearArea(data);
        modalArea.hide();
        await listarAreas();
    } catch (e) { alert("Error: " + e.message); }
}

async function eliminarArea(id) {
    if (confirm('¿Eliminar área?')) {
        await api.eliminarArea(id);
        await listarAreas();
    }
}