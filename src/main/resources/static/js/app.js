// ==========================================
// js/app.js - API y Lógica del Dashboard
// ==========================================

const API_URL = '/api';

// ==========================================
// 1. MANEJO DEL TOKEN Y CABECERAS
// ==========================================

/**
 * Genera las cabeceras HTTP para las peticiones fetch.
 * Si hay un token guardado, lo añade en el header Authorization.
 */
const getHeaders = () => {
    const token = localStorage.getItem('token');
    return {
        'Content-Type': 'application/json',
        ...(token && { 'Authorization': `Bearer ${token}` })
    };
};

// ==========================================
// 2. DEFINICIÓN DE LA API (Métodos principales)
// ==========================================

const api = {
    // Áreas
    getAreas: () => fetch(`${API_URL}/areas`, { headers: getHeaders() }).then(r => r.json()),
    getArea: (id) => fetch(`${API_URL}/areas/${id}`, { headers: getHeaders() }).then(r => r.json()),

    // Motores
    getMotores: () => fetch(`${API_URL}/motores`, { headers: getHeaders() }).then(r => r.json()),
    getMotor: (id) => fetch(`${API_URL}/motores/${id}`, { headers: getHeaders() }).then(r => r.json()),
    getMotoresPorArea: (idArea) => fetch(`${API_URL}/motores/area/${idArea}`, { headers: getHeaders() }).then(r => r.json()),

    // Megados
    getMegadosPorMotor: (idMotor) => fetch(`${API_URL}/megados/motor/${idMotor}`, { headers: getHeaders() }).then(r => r.json()),

    // Vibraciones
    getVibracionesPorMotor: (idMotor) => fetch(`${API_URL}/vibraciones/motor/${idMotor}`, { headers: getHeaders() }).then(r => r.json()),

    // Auth
    login: (username, password) => fetch(`${API_URL}/auth/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
    }).then(r => { if (!r.ok) throw new Error('Credenciales incorrectas'); return r.json(); })
};

// ==========================================
// 3. FUNCIONES GLOBALES DEL NAVBAR
// ==========================================

/**
 * Muestra el nombre y rol del usuario en la esquina superior derecha.
 */
function cargarDatosUsuario() {
    const nombre = localStorage.getItem('nombreCompleto') || 'Usuario';
    const rol = localStorage.getItem('rol') || 'Sin rol';

    const spanNombre = document.getElementById('nombreUsuarioNav');
    const spanRol = document.getElementById('rolUsuarioNav');

    if (spanNombre) spanNombre.textContent = nombre;
    if (spanRol) spanRol.textContent = rol;
}

/**
 * Carga las áreas en el menú desplegable del navbar.
 */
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

/**
 * Cierra la sesión borrando el token y redirige al login.
 */
function cerrarSesion() {
    localStorage.clear();
    window.location.href = 'login.html';
}

// ==========================================
// 4. LÓGICA DEL DASHBOARD (index.html)
// ==========================================

let chartMegados = null;

document.addEventListener('DOMContentLoaded', async () => {
    // Si estamos en el login, no ejecutamos la lógica del dashboard
    if (window.location.pathname.includes('login.html')) return;

    // Verificar que el usuario esté logueado
    if (!localStorage.getItem('token')) {
        window.location.href = 'login.html';
        return;
    }

    try {
        // A. Cargar navbar
        cargarDatosUsuario();
        cargarMenuAreas();

        // B. Mostrar fecha actual
        const fechaEl = document.getElementById('fechaActual');
        if (fechaEl) {
            fechaEl.textContent = new Date().toLocaleDateString('es-PE', {
                year: 'numeric', month: 'long', day: 'numeric'
            });
        }

        // C. Personalizar mensaje de bienvenida según el rol
        const nombre = localStorage.getItem('nombreCompleto') || 'Usuario';
        const rol = localStorage.getItem('rol') || 'SIN_ROL';

        const saludoEl = document.getElementById('saludoBienvenida');
        const mensajeEl = document.getElementById('mensajeBienvenida');
        const botonesEl = document.getElementById('botonesAccion');

        if (saludoEl && mensajeEl && botonesEl) {
            saludoEl.innerHTML = `<i class="bi bi-person-circle me-2"></i>Bienvenido ${nombre}`;

            // Configuración por rol
            const config = {
                ADMINISTRADOR: {
                    mensaje: 'Como <strong>Administrador</strong>, tienes control total del sistema.',
                    botones: `
                        <a href="motores.html" class="btn btn-outline-light me-2"><i class="bi bi-gear-fill me-1"></i> Motores</a>
                        <a href="areas.html" class="btn btn-outline-light me-2"><i class="bi bi-building-fill me-1"></i> Áreas</a>
                        <a href="usuarios.html" class="btn btn-outline-light"><i class="bi bi-person-gear me-1"></i> Usuarios</a>`
                },
                SUPERVISOR: {
                    mensaje: 'Como <strong>Supervisor</strong>, puedes gestionar motores y registrar mantenimientos.',
                    botones: `
                        <a href="motores.html" class="btn btn-outline-light me-2"><i class="bi bi-gear-fill me-1"></i> Motores</a>
                        <a href="megados.html" class="btn btn-outline-light"><i class="bi bi-clipboard-data-fill me-1"></i> Megados</a>`
                },
                PLANER: {
                    mensaje: 'Como <strong>Planer</strong>, tienes acceso de solo lectura a la información.',
                    botones: `
                        <a href="motores.html" class="btn btn-outline-light me-2"><i class="bi bi-eye-fill me-1"></i> Ver Motores</a>
                        <a href="megados.html" class="btn btn-outline-light"><i class="bi bi-graph-up me-1"></i> Ver Reportes</a>`
                },
                TECNICO: {
                    mensaje: 'Como <strong>Técnico</strong>, puedes registrar megados y vibraciones.',
                    botones: `
                        <a href="motores.html" class="btn btn-outline-light me-2"><i class="bi bi-gear-fill me-1"></i> Ver Motores</a>
                        <a href="megados.html" class="btn btn-outline-light"><i class="bi bi-plus-circle me-1"></i> Registrar Medición</a>`
                }
            };

            const c = config[rol] || config['TECNICO'];
            mensajeEl.innerHTML = c.mensaje;
            botonesEl.innerHTML = c.botones;
        }

        // D. Cargar estadísticas (si estamos en el index)
        const totalMotoresEl = document.getElementById('totalMotores');
        if (totalMotoresEl) {
            const motores = await api.getMotores();
            const areas = await api.getAreas();

            // Validar que las respuestas sean arreglos válidos
            if (Array.isArray(motores) && Array.isArray(areas)) {
                document.getElementById('totalMotores').textContent = motores.length;
                document.getElementById('totalAreas').textContent = areas.length;
                document.getElementById('totalOperativos').textContent = motores.filter(m => m.estadoOperativo === 'Operativo').length;
                document.getElementById('totalMantenimiento').textContent = motores.filter(m => m.estadoOperativo === 'Mantenimiento').length;
                document.getElementById('totalVFD').textContent = motores.filter(m => m.tieneVfd).length;

                // Gráfico
                const ctx = document.getElementById('graficoMegados')?.getContext('2d');
                if (ctx) {
                    if (chartMegados) chartMegados.destroy();
                    chartMegados = new Chart(ctx, {
                        type: 'doughnut',
                        data: {
                            labels: ['Con Megados', 'Sin Megados'],
                            datasets: [{
                                data: [0, motores.length],
                                backgroundColor: ['#198754', '#dc3545'],
                                borderWidth: 0
                            }]
                        },
                        options: { cutout: '70%', plugins: { legend: { display: false } } }
                    });
                }
            }
        }

    } catch (error) {
        console.error("Error en el dashboard:", error);
        const saludoEl = document.getElementById('saludoBienvenida');
        const mensajeEl = document.getElementById('mensajeBienvenida');
        if (saludoEl) saludoEl.innerHTML = `<i class="bi bi-exclamation-triangle-fill text-warning me-2"></i>Error de conexión`;
        if (mensajeEl) mensajeEl.innerHTML = `Verifica tu sesión o la base de datos. <br><small>${error.message}</small>`;
    }
});