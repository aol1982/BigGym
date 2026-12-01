package Vistas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Insets;
import java.util.Calendar;
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

/**
 * Módulo de Reportes (JasperReports) con el estilo negro y dorado de BigGym.
 */
public class ReportesPanel extends JPanel {

    // Paleta del sistema
    public static final Color NEGRO = new Color(12, 12, 14);
    public static final Color PANEL = new Color(19, 19, 23);
    public static final Color TARJETA = new Color(28, 28, 34);
    public static final Color BORDE = new Color(42, 42, 49);
    public static final Color DORADO = new Color(228, 179, 84);
    public static final Color TEXTO = new Color(242, 242, 242);
    public static final Color GRIS = new Color(170, 170, 176);

    public JButton btnRptVentas;
    public JButton btnRptMembresias;
    public JButton btnRptInventario;
    public JButton btnRptClientes;
    public JButton btnRptCaja;

    public JSpinner spnDesde;
    public JSpinner spnHasta;
    public JComboBox<String> cmbEstado;
    public JLabel lblDesde;
    public JLabel lblHasta;
    public JLabel lblEstado;
    public JLabel lblDescripcion;

    public JButton btnGenerar;
    public JButton btnExportarPdf;

    public JLabel lblTituloVisor;
    public JPanel pnlVisor;
    private JPanel pnlContenidoVisor;

    public ReportesPanel() {
        initComponents();
    }

    private void initComponents() {
        setBackground(NEGRO);
        setPreferredSize(new java.awt.Dimension(1290, 800));
        setLayout(null);

        JLabel lblTitulo = new JLabel("Reportes");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(DORADO);
        lblTitulo.setIcon(icono("icon-chart-gold-24.png"));
        lblTitulo.setIconTextGap(10);
        add(lblTitulo);
        lblTitulo.setBounds(30, 18, 400, 34);

        JLabel lblSub = new JLabel("Genera, visualiza y exporta a PDF los reportes del gimnasio");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(GRIS);
        add(lblSub);
        lblSub.setBounds(30, 54, 600, 20);

        // ---------- Panel de opciones ----------
        JPanel pnlOpciones = new JPanel(null);
        pnlOpciones.setBackground(PANEL);
        pnlOpciones.setBorder(new LineBorder(BORDE, 1, true));
        add(pnlOpciones);
        pnlOpciones.setBounds(30, 90, 300, 690);

        pnlOpciones.add(seccion("TIPO DE REPORTE", 20, 16));

        btnRptVentas = botonReporte("Ventas", "icon-cart-white-24.png");
        btnRptMembresias = botonReporte("Membresías", "icon-card-white-24.png");
        btnRptInventario = botonReporte("Inventario", "icon-box-white-24.png");
        btnRptClientes = botonReporte("Clientes", "icon-person-white-24.png");
        btnRptCaja = botonReporte("Movimientos de caja", "icon-dollar-white-24.png");

        JButton[] botones = {btnRptVentas, btnRptMembresias, btnRptInventario, btnRptClientes, btnRptCaja};
        for (int i = 0; i < botones.length; i++) {
            pnlOpciones.add(botones[i]);
            botones[i].setBounds(20, 42 + i * 46, 260, 40);
        }

        JPanel separador = new JPanel();
        separador.setBackground(BORDE);
        pnlOpciones.add(separador);
        separador.setBounds(20, 284, 260, 1);

        pnlOpciones.add(seccion("FILTROS", 20, 298));

        lblDesde = etiqueta("Desde", 20, 324);
        pnlOpciones.add(lblDesde);
        spnDesde = selectorFecha(primerDiaDelMes());
        pnlOpciones.add(spnDesde);
        spnDesde.setBounds(20, 346, 260, 34);

        lblHasta = etiqueta("Hasta", 20, 388);
        pnlOpciones.add(lblHasta);
        spnHasta = selectorFecha(new Date());
        pnlOpciones.add(spnHasta);
        spnHasta.setBounds(20, 410, 260, 34);

        lblEstado = etiqueta("Estado de la membresía", 20, 452);
        pnlOpciones.add(lblEstado);
        cmbEstado = new JComboBox<>(new DefaultComboBoxModel<>(
                new String[]{"Todos los estados", "Activa", "Vencida", "Cancelada"}));
        cmbEstado.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        pnlOpciones.add(cmbEstado);
        cmbEstado.setBounds(20, 474, 260, 34);

        lblDescripcion = new JLabel();
        lblDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDescripcion.setForeground(GRIS);
        lblDescripcion.setVerticalAlignment(SwingConstants.TOP);
        pnlOpciones.add(lblDescripcion);
        lblDescripcion.setBounds(20, 520, 260, 54);

        btnGenerar = new JButton("Generar reporte");
        estiloBoton(btnGenerar, DORADO, NEGRO, "icon-chart-dark-24.png");
        btnGenerar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        pnlOpciones.add(btnGenerar);
        btnGenerar.setBounds(20, 584, 260, 42);

        btnExportarPdf = new JButton("Exportar a PDF");
        estiloBoton(btnExportarPdf, PANEL, DORADO, "icon-download-gold-24.png");
        btnExportarPdf.setBorder(new LineBorder(DORADO, 1, true));
        btnExportarPdf.setBorderPainted(true);
        btnExportarPdf.setFont(new Font("Segoe UI", Font.BOLD, 14));
        pnlOpciones.add(btnExportarPdf);
        btnExportarPdf.setBounds(20, 634, 260, 42);

        // ---------- Visor ----------
        pnlVisor = new JPanel(new BorderLayout());
        pnlVisor.setBackground(PANEL);
        pnlVisor.setBorder(new LineBorder(BORDE, 1, true));
        add(pnlVisor);
        pnlVisor.setBounds(350, 90, 910, 690);

        lblTituloVisor = new JLabel("Vista previa");
        lblTituloVisor.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblTituloVisor.setForeground(DORADO);
        lblTituloVisor.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDE),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)));
        pnlVisor.add(lblTituloVisor, BorderLayout.NORTH);

        pnlContenidoVisor = new JPanel(new BorderLayout());
        pnlContenidoVisor.setBackground(PANEL);
        pnlVisor.add(pnlContenidoVisor, BorderLayout.CENTER);

        mostrarMensaje("Selecciona un reporte y presiona \"Generar reporte\"");
        EstiloCombos.aplicar(this);
    }

    // ---------- API usada por el controlador ----------

    public void marcarSeleccion(JButton seleccionado) {
        for (JButton b : new JButton[]{btnRptVentas, btnRptMembresias, btnRptInventario, btnRptClientes, btnRptCaja}) {
            boolean activo = b == seleccionado;
            b.setBackground(activo ? DORADO : TARJETA);
            b.setForeground(activo ? NEGRO : TEXTO);
            b.setFont(new Font("Segoe UI", activo ? Font.BOLD : Font.PLAIN, 14));
            String nombre = (String) b.getClientProperty("icono");
            b.setIcon(icono(activo ? nombre.replace("-white-", "-dark-") : nombre));
        }
    }

    /** Muestra solo los filtros que usa el reporte seleccionado. */
    public void configurarFiltros(boolean fechas, boolean estado, String descripcion) {
        lblDesde.setVisible(fechas);
        spnDesde.setVisible(fechas);
        lblHasta.setVisible(fechas);
        spnHasta.setVisible(fechas);

        lblEstado.setVisible(estado);
        cmbEstado.setVisible(estado);
        int y = fechas ? 452 : 324;
        lblEstado.setBounds(20, y, 260, 18);
        cmbEstado.setBounds(20, y + 22, 260, 34);

        String sinFiltros = (!fechas && !estado)
                ? "<span style='color:#E4B354'>Este reporte no requiere filtros.</span><br><br>" : "";
        lblDescripcion.setText("<html>" + sinFiltros + descripcion + "</html>");
        lblDescripcion.setBounds(20, (!fechas && !estado) ? 324 : (fechas ? 456 : 392), 260, 80);
    }

    public void mostrarMensaje(String mensaje) {
        JLabel lbl = new JLabel("<html><div style='text-align:center'>" + mensaje + "</div></html>",
                icono("icon-chart-gold-24.png"), SwingConstants.CENTER);
        lbl.setHorizontalTextPosition(SwingConstants.CENTER);
        lbl.setVerticalTextPosition(SwingConstants.BOTTOM);
        lbl.setIconTextGap(12);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lbl.setForeground(GRIS);
        mostrarContenido(lbl);
    }

    public void mostrarContenido(Component contenido) {
        pnlContenidoVisor.removeAll();
        pnlContenidoVisor.add(contenido, BorderLayout.CENTER);
        pnlContenidoVisor.revalidate();
        pnlContenidoVisor.repaint();
    }

    // ---------- Utilidades de estilo ----------

    private JButton botonReporte(String texto, String nombreIcono) {
        JButton b = new JButton(texto);
        b.putClientProperty("icono", nombreIcono);
        estiloBoton(b, TARJETA, TEXTO, nombreIcono);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setMargin(new Insets(2, 16, 2, 2));
        b.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return b;
    }

    private void estiloBoton(JButton b, Color fondo, Color texto, String nombreIcono) {
        b.setBackground(fondo);
        b.setForeground(texto);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setIconTextGap(10);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setIcon(icono(nombreIcono));
    }

    private JLabel seccion(String texto, int x, int y) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("Segoe UI", Font.BOLD, 11));
        l.setForeground(DORADO);
        l.setBounds(x, y, 260, 18);
        return l;
    }

    private JLabel etiqueta(String texto, int x, int y) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l.setForeground(GRIS);
        l.setBounds(x, y, 260, 18);
        return l;
    }

    private JSpinner selectorFecha(Date valor) {
        JSpinner s = new JSpinner(new SpinnerDateModel(valor, null, null, Calendar.DAY_OF_MONTH));
        s.setEditor(new JSpinner.DateEditor(s, "dd/MM/yyyy"));
        s.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        s.setBorder(new LineBorder(BORDE, 1, true));
        JComponent editor = s.getEditor();
        if (editor instanceof JSpinner.DefaultEditor de) {
            de.getTextField().setBackground(TARJETA);
            de.getTextField().setForeground(TEXTO);
            de.getTextField().setCaretColor(DORADO);
            de.getTextField().setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        }
        return s;
    }

    private static Date primerDiaDelMes() {
        Calendar c = Calendar.getInstance();
        c.set(Calendar.DAY_OF_MONTH, 1);
        return c.getTime();
    }

    private ImageIcon icono(String nombre) {
        java.net.URL url = getClass().getResource("/imgs/icons/" + nombre);
        return url == null ? null : new ImageIcon(url);
    }
}
