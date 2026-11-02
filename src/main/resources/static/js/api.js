// ==========================================
// js/api.js - Centralización de llamadas al Backend
// ==========================================

const API_URL = '/api';

// 1. Cabeceras con Token JWT
const getHeaders = () => {
    const token = localStorage.getItem('token');
    return {
        'Content-Type': 'application/json',
        ...(token && { 'Authorization': `Bearer ${token}` })
    };
};

// 2. Objeto API (Todos los endpoints)
const api = {
    // ---------- ÁREAS ----------
    getAreas: () => fetch(`${API_URL}/areas`, { headers: getHeaders() }).then(r => r.json()),
    getArea: (id) => fetch(`${API_URL}/areas/${id}`, { headers: getHeaders() }).then(r => r.json()),
    crearArea: (data) => fetch(`${API_URL}/areas`, { method: 'POST', headers: getHeaders(), body: JSON.stringify(data) }).then(r => r.json()),
    actualizarArea: (id, data) => fetch(`${API_URL}/areas/${id}`, { method: 'PUT', headers: getHeaders(), body: JSON.stringify(data) }).then(r => r.json()),
    eliminarArea: (id) => fetch(`${API_URL}/areas/${id}`, { method: 'DELETE', headers: getHeaders() }),

    // ---------- MOTORES ----------
    getMotores: () => fetch(`${API_URL}/motores`, { headers: getHeaders() }).then(r => r.json()),
    getMotor: (id) => fetch(`${API_URL}/motores/${id}`, { headers: getHeaders() }).then(r => r.json()),
    getMotoresPorArea: (idArea) => fetch(`${API_URL}/motores/area/${idArea}`, { headers: getHeaders() }).then(r => r.json()),
    getMotorPorCodigo: (codigo) => fetch(`${API_URL}/motores/codigo/${codigo}`, { headers: getHeaders() }).then(r => r.json()),
    crearMotor: (data) => fetch(`${API_URL}/motores`, { method: 'POST', headers: getHeaders(), body: JSON.stringify(data) }).then(r => r.json()),
    actualizarMotor: (id, data) => fetch(`${API_URL}/motores/${id}`, { method: 'PUT', headers: getHeaders(), body: JSON.stringify(data) }).then(r => r.json()),
    eliminarMotor: (id) => fetch(`${API_URL}/motores/${id}`, { method: 'DELETE', headers: getHeaders() }),

    // ---------- MEGADOS ----------
    getMegadosPorMotor: (idMotor) => fetch(`${API_URL}/megados/motor/${idMotor}`, { headers: getHeaders() }).then(r => r.json()),
    crearMegado: (data) => fetch(`${API_URL}/megados`, { method: 'POST', headers: getHeaders(), body: JSON.stringify(data) }).then(r => r.json()),
    actualizarMegado: (id, data) => fetch(`${API_URL}/megados/${id}`, { method: 'PUT', headers: getHeaders(), body: JSON.stringify(data) }).then(r => r.json()),
    eliminarMegado: (id) => fetch(`${API_URL}/megados/${id}`, { method: 'DELETE', headers: getHeaders() }),

    // ---------- VIBRACIONES ----------
    getVibracionesPorMotor: (idMotor) => fetch(`${API_URL}/vibraciones/motor/${idMotor}`, { headers: getHeaders() }).then(r => r.json()),
    crearVibracion: (data) => fetch(`${API_URL}/vibraciones`, { method: 'POST', headers: getHeaders(), body: JSON.stringify(data) }).then(r => r.json()),
    actualizarVibracion: (id, data) => fetch(`${API_URL}/vibraciones/${id}`, { method: 'PUT', headers: getHeaders(), body: JSON.stringify(data) }).then(r => r.json()),
    eliminarVibracion: (id) => fetch(`${API_URL}/vibraciones/${id}`, { method: 'DELETE', headers: getHeaders() }),

    // ---------- MANTENIMIENTOS ----------
    getMantenimientos: () =>
        fetch(`${API_URL}/mantenimientos`, { headers: getHeaders() }).then(r => r.json()),

    getMantenimientosPorMotor: (idMotor) =>
        fetch(`${API_URL}/mantenimientos/motor/${idMotor}`, { headers: getHeaders() }).then(r => r.json()),

    crearMantenimiento: (data) =>
        fetch(`${API_URL}/mantenimientos`, {
            method: 'POST', headers: getHeaders(), body: JSON.stringify(data)
        }).then(r => { if (!r.ok) throw new Error('Error al crear OT'); return r.json(); }),

    actualizarMantenimiento: (id, data) =>
        fetch(`${API_URL}/mantenimientos/${id}`, {
            method: 'PUT', headers: getHeaders(), body: JSON.stringify(data)
        }).then(r => { if (!r.ok) throw new Error('Error al actualizar OT'); return r.json(); }),

    eliminarMantenimiento: (id) =>
        fetch(`${API_URL}/mantenimientos/${id}`, {
            method: 'DELETE', headers: getHeaders()
        }).then(r => { if (!r.ok) throw new Error('Error al eliminar OT'); return r; }),

    // ---------- USUARIOS ----------
    getUsuarios: () => fetch(`${API_URL}/usuarios`, { headers: getHeaders() }).then(r => r.json()),
    getUsuario: (id) => fetch(`${API_URL}/usuarios/${id}`, { headers: getHeaders() }).then(r => r.json()),
    getRoles: () => fetch(`${API_URL}/usuarios/roles`, { headers: getHeaders() }).then(r => r.json()),
    crearUsuario: (data) => fetch(`${API_URL}/usuarios`, { method: 'POST', headers: getHeaders(), body: JSON.stringify(data) }).then(r => r.json()),
    actualizarUsuario: (id, data) => fetch(`${API_URL}/usuarios/${id}`, { method: 'PUT', headers: getHeaders(), body: JSON.stringify(data) }).then(r => r.json()),
    eliminarUsuario: (id) => fetch(`${API_URL}/usuarios/${id}`, { method: 'DELETE', headers: getHeaders() }),

    // ---------- LOGIN ----------
    login: (username, password) => fetch(`${API_URL}/auth/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
    }).then(r => { if (!r.ok) throw new Error('Credenciales incorrectas'); return r.json(); })
};

// ==========================================
// 3. Funciones Globales (Navbar)
// ==========================================

function cargarDatosUsuario() {
    const nombre = localStorage.getItem('nombreCompleto') || 'Usuario';
    const rol = localStorage.getItem('rol') || 'Sin rol';
    const spanNombre = document.getElementById('nombreUsuarioNav');
    const spanRol = document.getElementById('rolUsuarioNav');
    if (spanNombre) spanNombre.textContent = nombre;
    if (spanRol) spanRol.textContent = rol;
}

async function cargarMenuAreas() {
    try {
        const areas = await api.getAreas();
        const menu = document.getElementById('menuAreas');
        if (!menu) return;
        menu.innerHTML = '';
        areas.forEach(a => {
            menu.innerHTML += `<li><a class="dropdown-item" href="area.html?id=${a.idArea}">${a.nombreArea}</a></li>`;
        });
    } catch (e) {
        console.error('Error cargando menú de áreas:', e);
    }
}

function cerrarSesion() {
    localStorage.clear();
    window.location.href = 'login.html';
}

// Ocultar botones según el rol
function aplicarPermisos() {
    const rol = localStorage.getItem('rol');
    if (rol === 'TECNICO' || rol === 'PLANER') {
        document.querySelectorAll('.btn-success, .btn-danger').forEach(b => b.style.display = 'none');
    }
    if (rol === 'SUPERVISOR') {
        document.querySelectorAll('.btn-danger').forEach(b => b.style.display = 'none');
    }
    const menuUsuarios = document.getElementById('menuUsuarios');
    if (menuUsuarios && rol !== 'ADMINISTRADOR') {
        menuUsuarios.style.display = 'none';
    }
}

// Inicializar utilidades globales en todas las páginas (excepto login)
document.addEventListener('DOMContentLoaded', () => {
    if (!window.location.pathname.includes('login.html')) {
        if (!localStorage.getItem('token')) {
            window.location.href = 'login.html';
            return;
        }
        cargarDatosUsuario();
        cargarMenuAreas();
        aplicarPermisos();
    }
});