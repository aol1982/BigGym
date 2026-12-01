package Modelo;

import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;

/**
 * Carga, llena y exporta los reportes JasperReports de BigGym.
 * Los diseños están en src/reportes (.jrxml) y su versión compilada (.jasper).
 */
public class GeneradorReportes {

    public static final Locale LOCALE = Locale.forLanguageTag("es-HN");

    public enum TipoReporte {
        VENTAS("Ventas", "rptVentas", true, false,
                "Ventas realizadas en el rango de fechas, con impuesto y total vendido."),
        MEMBRESIAS("Membresías", "rptMembresias", false, true,
                "Membresías de los clientes filtradas por estado, con el total cobrado."),
        INVENTARIO("Inventario", "rptInventario", false, false,
                "Existencias de productos activos, valor del inventario y alertas de stock bajo."),
        CLIENTES("Clientes", "rptClientes", false, false,
                "Clientes activos con sus datos de contacto y membresía vigente."),
        CAJA("Caja", "rptCaja", true, false,
                "Ingresos y egresos de caja en el rango de fechas, con el balance final.");

        private final String titulo;
        private final String archivo;
        private final boolean usaFechas;
        private final boolean usaEstado;
        private final String descripcion;

        TipoReporte(String titulo, String archivo, boolean usaFechas,
                boolean usaEstado, String descripcion) {
            this.titulo = titulo;
            this.archivo = archivo;
            this.usaFechas = usaFechas;
            this.usaEstado = usaEstado;
            this.descripcion = descripcion;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getArchivo() {
            return archivo;
        }

        public boolean usaFechas() {
            return usaFechas;
        }

        public boolean usaEstado() {
            return usaEstado;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    private final Map<TipoReporte, JasperReport> cache = new HashMap<>();

    public JasperPrint generar(TipoReporte tipo, Map<String, Object> parametros)
            throws JRException, SQLException {

        JasperReport reporte = cargar(tipo);

        Map<String, Object> p = new HashMap<>(parametros);
        p.put("LOGO", logo());
        p.put(JRParameter.REPORT_LOCALE, LOCALE);

        try (Connection cn = Conexion.getConexion()) {
            return JasperFillManager.fillReport(reporte, p, cn);
        }
    }

    public void exportarPdf(JasperPrint print, File destino) throws JRException {
        JasperExportManager.exportReportToPdfFile(print, destino.getAbsolutePath());
    }

    private synchronized JasperReport cargar(TipoReporte tipo) throws JRException {
        JasperReport reporte = cache.get(tipo);
        if (reporte != null) {
            return reporte;
        }

        String base = "/reportes/" + tipo.getArchivo();

        // 1) Versión precompilada (.jasper)
        try (InputStream in = GeneradorReportes.class.getResourceAsStream(base + ".jasper")) {
            if (in != null) {
                reporte = (JasperReport) JRLoader.loadObject(in);
            }
        } catch (Exception e) {
            System.err.println("No se pudo cargar " + base + ".jasper, se compilará el .jrxml: " + e);
        }

        // 2) Respaldo: compilar el diseño .jrxml en tiempo de ejecución
        if (reporte == null) {
            try (InputStream in = GeneradorReportes.class.getResourceAsStream(base + ".jrxml")) {
                if (in == null) {
                    throw new JRException("No se encontró el diseño del reporte: " + base + ".jrxml");
                }
                reporte = JasperCompileManager.compileReport(in);
            } catch (java.io.IOException e) {
                throw new JRException(e);
            }
        }

        cache.put(tipo, reporte);
        return reporte;
    }

    private URL logo() {
        return GeneradorReportes.class.getResource("/imgs/1Logo 200px.png");
    }
}
