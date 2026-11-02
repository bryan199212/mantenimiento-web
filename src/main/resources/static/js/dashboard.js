// ==========================================
// js/dashboard.js - Lógica exclusiva del Dashboard
// ==========================================

let chartMegados = null;

document.addEventListener('DOMContentLoaded', async () => {
    // Si no estamos en el index, no ejecutar nada
    if (!document.getElementById('saludoBienvenida')) return;

    try {
        // 1. Fecha actual
        document.getElementById('fechaActual').textContent =
            new Date().toLocaleDateString('es-PE', { year: 'numeric', month: 'long', day: 'numeric' });

        // 2. Bienvenida y botones según rol
        personalizarBienvenida();

        // 3. Cargar datos de las tarjetas y el gráfico
        await cargarEstadisticas();

    } catch (error) {
        console.error("Error en el dashboard:", error);
        document.getElementById('saludoBienvenida').innerHTML = `<i class="bi bi-exclamation-triangle-fill text-warning"></i> Error de conexión`;
        document.getElementById('mensajeBienvenida').innerHTML = `Detalle: ${error.message}`;
    }
});

function personalizarBienvenida() {
    const nombre = localStorage.getItem('nombreCompleto') || 'Usuario';
    const rol = localStorage.getItem('rol') || 'SIN_ROL';

    const saludoEl = document.getElementById('saludoBienvenida');
    const mensajeEl = document.getElementById('mensajeBienvenida');
    const botonesEl = document.getElementById('botonesAccion');

    const config = {
        ADMINISTRADOR: {
            saludo: `Bienvenido ${nombre}`,
            mensaje: 'Como <strong>Administrador</strong>, tienes control total del sistema.',
            botones: `
                <a href="motores.html" class="btn btn-outline-light me-2 mb-2 mb-lg-0"><i class="bi bi-gear-fill me-1"></i> Motores</a>
                <a href="areas.html" class="btn btn-outline-light me-2 mb-2 mb-lg-0"><i class="bi bi-building-fill me-1"></i> Áreas</a>
                <a href="usuarios.html" class="btn btn-outline-light"><i class="bi bi-person-gear me-1"></i> Usuarios</a>`
        },
        SUPERVISOR: {
            saludo: `Bienvenido ${nombre}`,
            mensaje: 'Como <strong>Supervisor</strong>, puedes gestionar motores, áreas, megados y vibraciones.',
            botones: `
                <a href="motores.html" class="btn btn-outline-light me-2 mb-2 mb-lg-0"><i class="bi bi-gear-fill me-1"></i> Motores</a>
                <a href="megados.html" class="btn btn-outline-light"><i class="bi bi-clipboard-data-fill me-1"></i> Megados</a>`
        },
        PLANER: {
            saludo: `Bienvenida ${nombre}`,
            mensaje: 'Como <strong>Planer</strong>, tienes acceso de solo lectura.',
            botones: `
                <a href="motores.html" class="btn btn-outline-light me-2 mb-2 mb-lg-0"><i class="bi bi-eye-fill me-1"></i> Ver Motores</a>
                <a href="megados.html" class="btn btn-outline-light"><i class="bi bi-graph-up me-1"></i> Ver Reportes</a>`
        },
        TECNICO: {
            saludo: `Bienvenido ${nombre}`,
            mensaje: 'Como <strong>Técnico</strong>, puedes registrar megados y vibraciones.',
            botones: `
                <a href="motores.html" class="btn btn-outline-light me-2 mb-2 mb-lg-0"><i class="bi bi-gear-fill me-1"></i> Ver Motores</a>
                <a href="megados.html" class="btn btn-outline-light"><i class="bi bi-plus-circle me-1"></i> Registrar Medición</a>`
        }
    };

    const c = config[rol] || config['TECNICO'];
    saludoEl.innerHTML = `<i class="bi bi-person-circle me-2"></i>${c.saludo}`;
    mensajeEl.innerHTML = c.mensaje;
    botonesEl.innerHTML = c.botones;
}

async function cargarEstadisticas() {
    const motores = await api.getMotores();
    const areas = await api.getAreas();

    if (!Array.isArray(motores) || !Array.isArray(areas)) {
        throw new Error("Respuesta inválida de la API (¿token expirado?)");
    }

    // 1. Actualizar contadores básicos
    document.getElementById('totalMotores').textContent = motores.length;
    document.getElementById('totalAreas').textContent = areas.length;
    document.getElementById('totalOperativos').textContent = motores.filter(m => m.estadoOperativo === 'Operativo').length;
    document.getElementById('totalMantenimiento').textContent = motores.filter(m => m.estadoOperativo === 'Mantenimiento').length;
    document.getElementById('totalVFD').textContent = motores.filter(m => m.tieneVfd).length;

    // 2. Calcular cuántos motores tienen megados
    let motoresConMegados = 0;

    for (const m of motores) {
        const megadosDelMotor = await api.getMegadosPorMotor(m.idMotor);
        if (megadosDelMotor && megadosDelMotor.length > 0) {
            motoresConMegados++;
        }
    }

    const motoresSinMegados = motores.length - motoresConMegados;

    // 3. Calcular porcentaje de cobertura
    const porcentaje = motores.length > 0 ? Math.round((motoresConMegados / motores.length) * 100) : 0;
    const porcentajeEl = document.getElementById('porcentajeMegados');
    if (porcentajeEl) porcentajeEl.textContent = porcentaje + '%';

    // 4. Actualizar leyenda personalizada
    const legendCon = document.getElementById('legendCon');
    const legendSin = document.getElementById('legendSin');
    if (legendCon) legendCon.textContent = motoresConMegados;
    if (legendSin) legendSin.textContent = motoresSinMegados;

    // 5. Dibujar gráfico dentro de la tarjeta
    const ctx = document.getElementById('graficoMegados')?.getContext('2d');
    if (ctx) {
        if (chartMegados) chartMegados.destroy();

        chartMegados = new Chart(ctx, {
            type: 'doughnut',
            data: {
                labels: ['Con Megados', 'Sin Megados'],
                datasets: [{
                    data: [motoresConMegados, motoresSinMegados],
                    backgroundColor: ['#198754', '#dc3545'],
                    borderWidth: 0
                }]
            },
            options: {
                cutout: '70%',
                maintainAspectRatio: false,  // Para que se adapte a la altura del contenedor
                plugins: { legend: { display: false } }
            }
        });
    }
}