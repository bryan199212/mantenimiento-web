document.addEventListener('DOMContentLoaded', async () => {
    try {
        const motores = await api.getMotores();
        const tbody = document.getElementById('tablaMegados');
        tbody.innerHTML = '';

        let conMegados = 0;
        let totalRegistros = 0;

        for (const m of motores) {
            const megados = await api.getMegadosPorMotor(m.idMotor);

            if (megados.length > 0) conMegados++;
            totalRegistros += megados.length;

            const badge = megados.length > 0
                ? `<span class="badge bg-success">${megados.length} registros</span>`
                : `<span class="badge bg-danger">Sin megados</span>`;

            tbody.innerHTML += `
                <tr>
                    <td><strong>${m.codigoEquipo}</strong></td>
                    <td>${m.equipo}</td>
                    <td>${m.nombreArea}</td>
                    <td>${badge}</td>
                    <td class="text-center">
                        <button class="btn btn-sm btn-info text-white" onclick="window.location.href='motor.html?id=${m.idMotor}'">Ver Ficha</button>
                    </td>
                </tr>
            `;
        }

        // KPIs
        document.getElementById('kpiTotalMotores').textContent = motores.length;
        document.getElementById('kpiConMegados').textContent = conMegados;
        document.getElementById('kpiSinMegados').textContent = motores.length - conMegados;
        document.getElementById('kpiTotalRegistros').textContent = totalRegistros;

    } catch (error) {
        console.error(error);
    }
});