package controladores;

import Modelo.GeneradorReportes;
import Modelo.GeneradorReportes.TipoReporte;
import Vistas.ReportesPanel;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.filechooser.FileNameExtensionFilter;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.swing.JRViewer;

public class ControladorReportes implements ActionListener {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final ReportesPanel vista;
    private final GeneradorReportes generador;
    private final Map<JButton, TipoReporte> botones = new HashMap<>();

    private TipoReporte seleccionado = TipoReporte.VENTAS;
    private JasperPrint ultimoReporte;
    private boolean generando;

    public ControladorReportes(ReportesPanel vista, GeneradorReportes generador) {
        this.vista = vista;
        this.generador = generador;

        botones.put(vista.btnRptVentas, TipoReporte.VENTAS);
        botones.put(vista.btnRptMembresias, TipoReporte.MEMBRESIAS);
        botones.put(vista.btnRptInventario, TipoReporte.INVENTARIO);
        botones.put(vista.btnRptClientes, TipoReporte.CLIENTES);
        botones.put(vista.btnRptCaja, TipoReporte.CAJA);

        for (JButton b : botones.keySet()) {
            b.addActionListener(this);
        }
        vista.btnGenerar.addActionListener(this);
        vista.btnExportarPdf.addActionListener(this);

        seleccionar(vista.btnRptVentas);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();

        if (botones.containsKey(origen)) {
            seleccionar((JButton) origen);
        } else if (origen == vista.btnGenerar) {
            generar();
        } else if (origen == vista.btnExportarPdf) {
            exportarPdf();
        }
    }

    private void seleccionar(JButton boton) {
        seleccionado = botones.get(boton);
        vista.marcarSeleccion(boton);

        vista.configurarFiltros(
                seleccionado.usaFechas(),
                seleccionado.usaEstado(),
                seleccionado.getDescripcion());
    }

    private void generar() {
        if (generando) {
            return;
        }

        Map<String, Object> parametros = new HashMap<>();
        String subtitulo;

        if (seleccionado.usaFechas()) {
            LocalDate desde = aLocalDate((Date) vista.spnDesde.getValue());
            LocalDate hasta = aLocalDate((Date) vista.spnHasta.getValue());

            if (desde.isAfter(hasta)) {
                JOptionPane.showMessageDialog(vista,
                        "La fecha \"Desde\" no puede ser mayor que la fecha \"Hasta\".",
                        "Reportes", JOptionPane.WARNING_MESSAGE);
                return;
            }

            parametros.put("FECHA_INICIO", Timestamp.valueOf(desde.atStartOfDay()));
            // Límite superior exclusivo: incluye todo el día "hasta"
            parametros.put("FECHA_FIN", Timestamp.valueOf(hasta.plusDays(1).atStartOfDay()));
            subtitulo = "Del " + desde.format(FORMATO) + " al " + hasta.format(FORMATO);

        } else if (seleccionado.usaEstado()) {
            String estado = (String) vista.cmbEstado.getSelectedItem();
            boolean todos = estado == null || vista.cmbEstado.getSelectedIndex() == 0;
            parametros.put("ESTADO", todos ? null : estado);
            subtitulo = todos ? "Todos los estados" : "Estado: " + estado;

        } else if (seleccionado == TipoReporte.INVENTARIO) {
            subtitulo = "Productos activos";
        } else {
            subtitulo = "Clientes activos";
        }

        parametros.put("SUBTITULO", subtitulo);

        final TipoReporte tipo = seleccionado;
        ocupado(true);
        vista.lblTituloVisor.setText("Reporte de " + tipo.getTitulo());
        vista.mostrarMensaje("Generando reporte de " + tipo.getTitulo().toLowerCase() + "...");

        new SwingWorker<JasperPrint, Void>() {
            @Override
            protected JasperPrint doInBackground() throws Exception {
                return generador.generar(tipo, parametros);
            }

            @Override
            protected void done() {
                ocupado(false);
                try {
                    ultimoReporte = get();
                    JRViewer visor = new JRViewer(ultimoReporte, GeneradorReportes.LOCALE);
                    vista.mostrarContenido(visor);
                    // Ajustar al ancho cuando el visor ya tiene tamaño
                    SwingUtilities.invokeLater(visor::setFitWidthZoomRatio);
                } catch (InterruptedException | ExecutionException ex) {
                    ultimoReporte = null;
                    Throwable causa = ex.getCause() != null ? ex.getCause() : ex;
                    causa.printStackTrace();
                    vista.mostrarMensaje("No se pudo generar el reporte.");
                    JOptionPane.showMessageDialog(vista,
                            "NO SE PUDO GENERAR EL REPORTE\n" + causa.getMessage(),
                            "Reportes", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void exportarPdf() {
        if (ultimoReporte == null) {
            JOptionPane.showMessageDialog(vista,
                    "Primero genera un reporte para poder exportarlo.",
                    "Reportes", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Guardar reporte en PDF");
        selector.setFileFilter(new FileNameExtensionFilter("Documento PDF (*.pdf)", "pdf"));
        selector.setSelectedFile(new File(ultimoReporte.getName().replace("rpt", "Reporte_") + "_" + LocalDate.now() + ".pdf"));

        if (selector.showSaveDialog(vista) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File destino = selector.getSelectedFile();
        if (!destino.getName().toLowerCase().endsWith(".pdf")) {
            destino = new File(destino.getParentFile(), destino.getName() + ".pdf");
        }

        if (destino.exists() && JOptionPane.showConfirmDialog(vista,
                "El archivo ya existe. ¿Deseas reemplazarlo?", "Reportes",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            generador.exportarPdf(ultimoReporte, destino);

            int abrir = JOptionPane.showConfirmDialog(vista,
                    "Reporte exportado correctamente:\n" + destino.getAbsolutePath()
                    + "\n\n¿Deseas abrirlo ahora?",
                    "Reportes", JOptionPane.YES_NO_OPTION);

            if (abrir == JOptionPane.YES_OPTION && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(destino);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista,
                    "NO SE PUDO EXPORTAR EL REPORTE\n" + ex.getMessage(),
                    "Reportes", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ocupado(boolean valor) {
        generando = valor;
        vista.btnGenerar.setEnabled(!valor);
        vista.btnGenerar.setText(valor ? "Generando..." : "Generar reporte");
        vista.setCursor(valor ? Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR) : null);
    }

    private static LocalDate aLocalDate(Date fecha) {
        return fecha.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }
}
