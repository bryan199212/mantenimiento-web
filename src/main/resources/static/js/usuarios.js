let listaUsuarios = [];
let listaRoles = [];
let modalUsuario;

document.addEventListener('DOMContentLoaded', async () => {
    if (localStorage.getItem('rol') !== 'ADMINISTRADOR') {
        alert("Acceso denegado. Solo administradores.");
        window.location.href = 'index.html';
        return;
    }

    modalUsuario = new bootstrap.Modal(document.getElementById('modalUsuario'));
    await cargarRoles();
    await listarUsuarios();
});

async function cargarRoles() {
    listaRoles = await api.getRoles();
    const select = document.getElementById('id_rol');
    select.innerHTML = '<option value="">Seleccione...</option>';
    listaRoles.forEach(r => select.innerHTML += `<option value="${r.idRol}">${r.nombre}</option>`);
}

async function listarUsuarios() {
    listaUsuarios = await api.getUsuarios();
    const tbody = document.getElementById('tablaUsuarios');
    tbody.innerHTML = '';

    // KPIs
    document.getElementById('kpiTotalUsuarios').textContent = listaUsuarios.length;
    document.getElementById('kpiActivos').textContent = listaUsuarios.filter(u => u.activo).length;
    document.getElementById('kpiInactivos').textContent = listaUsuarios.filter(u => !u.activo).length;
    document.getElementById('kpiAdmins').textContent = listaUsuarios.filter(u => u.nombreRol === 'ADMINISTRADOR').length;

    listaUsuarios.forEach(u => {
        const estado = u.activo ? '<span class="badge bg-success">Activo</span>' : '<span class="badge bg-secondary">Inactivo</span>';
        tbody.innerHTML += `
            <tr>
                <td><strong>${u.nombreCompleto}</strong></td>
                <td>${u.username}</td>
                <td><span class="badge bg-primary">${u.nombreRol}</span></td>
                <td>${estado}</td>
                <td class="text-center">
                    <button class="btn btn-sm btn-primary" onclick="editarUsuario(${u.idUsuario})"><i class="bi bi-pencil"></i></button>
                    <button class="btn btn-sm ${u.activo ? 'btn-warning text-dark' : 'btn-success'}" onclick="toggleEstado(${u.idUsuario}, ${u.activo})"><i class="bi bi-toggle-on"></i></button>
                    <button class="btn btn-sm btn-danger" onclick="eliminarUsuario(${u.idUsuario})"><i class="bi bi-trash"></i></button>
                </td>
            </tr>
        `;
    });
}

function nuevoUsuario() {
    document.getElementById('formUsuario').reset();
    document.getElementById('id_usuario').value = '';
    document.getElementById('tituloModalUsuario').textContent = 'Nuevo Usuario';
    modalUsuario.show();
}

function editarUsuario(id) {
    const u = listaUsuarios.find(x => x.idUsuario === id);
    document.getElementById('id_usuario').value = u.idUsuario;
    document.getElementById('nombre_completo').value = u.nombreCompleto;
    document.getElementById('username').value = u.username;
    document.getElementById('password').value = '';
    document.getElementById('id_rol').value = u.idRol;
    document.getElementById('activo').checked = u.activo;
    document.getElementById('tituloModalUsuario').textContent = 'Editar Usuario';
    modalUsuario.show();
}

async function guardarUsuario() {
    const id = document.getElementById('id_usuario').value;
    const data = {
        nombreCompleto: document.getElementById('nombre_completo').value,
        username: document.getElementById('username').value,
        password: document.getElementById('password').value || null,
        idRol: parseInt(document.getElementById('id_rol').value),
        activo: document.getElementById('activo').checked
    };

    try {
        if (id) await api.actualizarUsuario(id, data);
        else await api.crearUsuario(data);
        modalUsuario.hide();
        await listarUsuarios();
    } catch (e) { alert("Error: " + e.message); }
}

async function toggleEstado(id, activoActual) {
    await api.cambiarEstadoUsuario(id, !activoActual);
    await listarUsuarios();
}

async function eliminarUsuario(id) {
    if (confirm('¿Eliminar usuario?')) {
        await api.eliminarUsuario(id);
        await listarUsuarios();
    }
}