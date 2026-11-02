document.addEventListener('DOMContentLoaded', async () => {
    const params = new URLSearchParams(window.location.search);
    const idArea = params.get('id');

    if (!idArea) {
        alert("No se especificó un área.");
        window.location.href = 'areas.html';
        return;
    }

    try {
        const area = await api.getArea(idArea);
        document.getElementById('tituloArea').textContent = area.nombreArea;

        const motores = await api.getMotoresPorArea(idArea);
        const tbody = document.getElementById('tablaMotoresArea');
        tbody.innerHTML = '';

        if (motores.length === 0) {
            tbody.innerHTML = '<tr><td colspan="12" class="text-center text-muted py-4">No hay motores en esta área.</td></tr>';
        } else {
            motores.forEach(m => {
                const colorEstado = m.estadoOperativo === 'Operativo' ? 'bg-success' :
                    (m.estadoOperativo === 'Mantenimiento' ? 'bg-warning text-dark' : 'bg-danger');

                const vfdBadge = m.tieneVfd
                    ? `<span class="badge bg-success">SÍ</span>`
                    : `<span class="badge bg-secondary">NO</span>`;

                tbody.innerHTML += `
                    <tr>
                        <td><strong>${m.codigoEquipo}</strong></td>
                        <td>${m.equipo}</td>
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
                            <button class="btn btn-sm btn-info text-white" onclick="window.location.href='motor.html?id=${m.idMotor}'" title="Ver Ficha">
                                <i class="bi bi-eye"></i>
                            </button>
                        </td>
                    </tr>
                `;
            });
        }

        // KPIs del Área
        document.getElementById('kpiMotoresArea').textContent = motores.length;
        document.getElementById('kpiOperativosArea').textContent = motores.filter(m => m.estadoOperativo === 'Operativo').length;
        document.getElementById('kpiVFDArea').textContent = motores.filter(m => m.tieneVfd).length;

    } catch (error) {
        console.error(error);
        document.getElementById('tituloArea').textContent = "Error al cargar el área";
    }
});