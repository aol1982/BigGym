package Vistas;

/**
 *
 * @author Cristina Bonilla
 */
public class CajaPanel extends javax.swing.JPanel {

    public CajaPanel() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlEstado = new javax.swing.JPanel();
        lblEstadoCaja = new javax.swing.JLabel();
        lblFondoInicialTitulo = new javax.swing.JLabel();
        lblFondoInicial = new javax.swing.JLabel();
        lblIngresosTitulo = new javax.swing.JLabel();
        lblIngresosDia = new javax.swing.JLabel();
        lblEgresosTitulo = new javax.swing.JLabel();
        lblEgresosDia = new javax.swing.JLabel();
        lblTotalTitulo = new javax.swing.JLabel();
        lblTotalCaja = new javax.swing.JLabel();
        btnAbrirCaja = new javax.swing.JButton();
        btnCerrarCaja = new javax.swing.JButton();
        btnRegistrarIngreso = new javax.swing.JButton();
        btnRegistrarEgreso = new javax.swing.JButton();
        lblMovimientos = new javax.swing.JLabel();
        scrollTabla = new javax.swing.JScrollPane();
        tblMovimientos = new javax.swing.JTable();

        setBackground(new java.awt.Color(12, 12, 14));
        setPreferredSize(new java.awt.Dimension(1290, 800));
        setLayout(null);

        pnlEstado.setBackground(new java.awt.Color(19, 19, 23));
        pnlEstado.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        pnlEstado.setLayout(null);

        lblEstadoCaja.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblEstadoCaja.setForeground(new java.awt.Color(228, 179, 84));
        lblEstadoCaja.setText("Caja cerrada");
        pnlEstado.add(lblEstadoCaja);
        lblEstadoCaja.setBounds(25, 20, 300, 26);

        lblFondoInicialTitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblFondoInicialTitulo.setText("Fondo inicial");
        pnlEstado.add(lblFondoInicialTitulo);
        lblFondoInicialTitulo.setBounds(25, 60, 260, 18);

        lblFondoInicial.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblFondoInicial.setForeground(new java.awt.Color(255, 255, 255));
        lblFondoInicial.setText("L. 0.00");
        pnlEstado.add(lblFondoInicial);
        lblFondoInicial.setBounds(25, 82, 260, 36);

        lblIngresosTitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblIngresosTitulo.setText("Ingresos del día");
        pnlEstado.add(lblIngresosTitulo);
        lblIngresosTitulo.setBounds(320, 60, 260, 18);

        lblIngresosDia.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblIngresosDia.setForeground(new java.awt.Color(120, 200, 150));
        lblIngresosDia.setText("L. 0.00");
        pnlEstado.add(lblIngresosDia);
        lblIngresosDia.setBounds(280, 82, 150, 36);

        lblEgresosTitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblEgresosTitulo.setText("Egresos del día");
        pnlEstado.add(lblEgresosTitulo);
        lblEgresosTitulo.setBounds(440, 60, 260, 18);

        lblEgresosDia.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblEgresosDia.setForeground(new java.awt.Color(224, 108, 108));
        lblEgresosDia.setText("L. 0.00");
        pnlEstado.add(lblEgresosDia);
        lblEgresosDia.setBounds(440, 80, 140, 36);

        lblTotalTitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblTotalTitulo.setText("Total en caja");
        pnlEstado.add(lblTotalTitulo);
        lblTotalTitulo.setBounds(740, 60, 260, 18);

        lblTotalCaja.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblTotalCaja.setForeground(new java.awt.Color(228, 179, 84));
        lblTotalCaja.setText("L. 0.00");
        pnlEstado.add(lblTotalCaja);
        lblTotalCaja.setBounds(740, 80, 260, 36);

        btnAbrirCaja.setBackground(new java.awt.Color(228, 179, 84));
        btnAbrirCaja.setOpaque(true);
        btnAbrirCaja.setContentAreaFilled(true);
        btnAbrirCaja.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAbrirCaja.setForeground(new java.awt.Color(19, 19, 23));
        btnAbrirCaja.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-lock-open-dark-24.png"))); // NOI18N
        btnAbrirCaja.setText("Abrir Caja");
        btnAbrirCaja.setBorderPainted(false);
        btnAbrirCaja.setFocusPainted(false);
        btnAbrirCaja.setIconTextGap(8);
        pnlEstado.add(btnAbrirCaja);
        btnAbrirCaja.setBounds(25, 140, 160, 42);

        btnCerrarCaja.setBackground(new java.awt.Color(228, 179, 84));
        btnCerrarCaja.setOpaque(true);
        btnCerrarCaja.setContentAreaFilled(true);
        btnCerrarCaja.setForeground(new java.awt.Color(19, 19, 23));
        btnCerrarCaja.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCerrarCaja.setText("Cerrar Caja");
        btnCerrarCaja.setIconTextGap(8);
        btnCerrarCaja.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-lock-closed-red-24.png"))); // NOI18N
        btnCerrarCaja.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(224, 108, 108), 1, true));
        btnCerrarCaja.setFocusPainted(false);
        pnlEstado.add(btnCerrarCaja);
        btnCerrarCaja.setBounds(195, 140, 160, 42);

        btnRegistrarIngreso.setBackground(new java.awt.Color(228, 179, 84));
        btnRegistrarIngreso.setOpaque(true);
        btnRegistrarIngreso.setContentAreaFilled(true);
        btnRegistrarIngreso.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnRegistrarIngreso.setForeground(new java.awt.Color(19, 19, 23));
        btnRegistrarIngreso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-arrow-up-gray-24.png"))); // NOI18N
        btnRegistrarIngreso.setText("Registrar Ingreso");
        btnRegistrarIngreso.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnRegistrarIngreso.setFocusPainted(false);
        pnlEstado.add(btnRegistrarIngreso);
        btnRegistrarIngreso.setBounds(740, 130, 200, 42);

        btnRegistrarEgreso.setBackground(new java.awt.Color(228, 179, 84));
        btnRegistrarEgreso.setOpaque(true);
        btnRegistrarEgreso.setContentAreaFilled(true);
        btnRegistrarEgreso.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnRegistrarEgreso.setForeground(new java.awt.Color(19, 19, 23));
        btnRegistrarEgreso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-arrow-down-gray-24.png"))); // NOI18N
        btnRegistrarEgreso.setText("Registrar Egreso");
        btnRegistrarEgreso.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnRegistrarEgreso.setFocusPainted(false);
        pnlEstado.add(btnRegistrarEgreso);
        btnRegistrarEgreso.setBounds(740, 170, 200, 42);

        add(pnlEstado);
        pnlEstado.setBounds(30, 10, 970, 240);

        lblMovimientos.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblMovimientos.setForeground(new java.awt.Color(255, 255, 255));
        lblMovimientos.setText("Movimientos recientes");
        add(lblMovimientos);
        lblMovimientos.setBounds(30, 250, 400, 26);

        scrollTabla.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        tblMovimientos.setBackground(new java.awt.Color(19, 19, 23));
        tblMovimientos.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblMovimientos.setForeground(new java.awt.Color(230, 230, 230));
        tblMovimientos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fecha y hora", "Tipo", "Descripción", "Monto", "Usuario"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblMovimientos.setGridColor(new java.awt.Color(42, 42, 49));
        tblMovimientos.setRowHeight(34);
        tblMovimientos.setSelectionBackground(new java.awt.Color(42, 34, 15));
        tblMovimientos.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblMovimientos.setShowGrid(false);
        scrollTabla.setViewportView(tblMovimientos);

        add(scrollTabla);
        scrollTabla.setBounds(30, 280, 970, 485);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnAbrirCaja;
    public javax.swing.JButton btnCerrarCaja;
    public javax.swing.JButton btnRegistrarEgreso;
    public javax.swing.JButton btnRegistrarIngreso;
    public javax.swing.JLabel lblEgresosDia;
    private javax.swing.JLabel lblEgresosTitulo;
    public javax.swing.JLabel lblEstadoCaja;
    public javax.swing.JLabel lblFondoInicial;
    private javax.swing.JLabel lblFondoInicialTitulo;
    public javax.swing.JLabel lblIngresosDia;
    private javax.swing.JLabel lblIngresosTitulo;
    private javax.swing.JLabel lblMovimientos;
    public javax.swing.JLabel lblTotalCaja;
    private javax.swing.JLabel lblTotalTitulo;
    private javax.swing.JPanel pnlEstado;
    private javax.swing.JScrollPane scrollTabla;
    public javax.swing.JTable tblMovimientos;
    // End of variables declaration//GEN-END:variables
}
