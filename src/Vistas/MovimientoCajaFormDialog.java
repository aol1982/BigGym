package Vistas;

public class MovimientoCajaFormDialog extends javax.swing.JDialog {

    public MovimientoCajaFormDialog(java.awt.Frame padre, boolean modal) {
        super(padre, modal);
        initComponents();
        EstiloCombos.aplicar(this);
        setLocationRelativeTo(padre);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblTipo = new javax.swing.JLabel();
        cmbTipo = new javax.swing.JComboBox();
        lblDescripcion = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextField();
        lblMonto = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registrar Movimiento");
        setMaximumSize(new java.awt.Dimension(460, 400));
        setMinimumSize(new java.awt.Dimension(460, 400));
        setModal(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Registrar Movimiento");
        jPanel1.add(lblTitulo);
        lblTitulo.setBounds(30, 25, 400, 30);

        lblSubtitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo.setText("Ingreso o egreso manual de caja");
        jPanel1.add(lblSubtitulo);
        lblSubtitulo.setBounds(30, 58, 400, 18);

        lblTipo.setForeground(new java.awt.Color(170, 170, 176));
        lblTipo.setText("Tipo de movimiento");
        jPanel1.add(lblTipo);
        lblTipo.setBounds(30, 100, 390, 18);

        cmbTipo.setBackground(new java.awt.Color(19, 19, 23));
        cmbTipo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbTipo.setForeground(new java.awt.Color(255, 255, 255));
        cmbTipo.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Ingreso", "Egreso" }));
        jPanel1.add(cmbTipo);
        cmbTipo.setBounds(30, 120, 390, 38);

        lblDescripcion.setForeground(new java.awt.Color(170, 170, 176));
        lblDescripcion.setText("Descripción");
        jPanel1.add(lblDescripcion);
        lblDescripcion.setBounds(30, 175, 390, 18);

        txtDescripcion.setBackground(new java.awt.Color(19, 19, 23));
        txtDescripcion.setForeground(new java.awt.Color(255, 255, 255));
        txtDescripcion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDescripcion.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtDescripcion.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtDescripcion);
        txtDescripcion.setBounds(30, 195, 390, 38);

        lblMonto.setForeground(new java.awt.Color(170, 170, 176));
        lblMonto.setText("Monto (L.)");
        jPanel1.add(lblMonto);
        lblMonto.setBounds(30, 250, 390, 18);

        txtMonto.setBackground(new java.awt.Color(19, 19, 23));
        txtMonto.setForeground(new java.awt.Color(255, 255, 255));
        txtMonto.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMonto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtMonto.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtMonto);
        txtMonto.setBounds(30, 270, 390, 38);

        btnCancelar.setBackground(new java.awt.Color(228, 179, 84));
        btnCancelar.setOpaque(true);
        btnCancelar.setContentAreaFilled(true);
        btnCancelar.setForeground(new java.awt.Color(19, 19, 23));
        btnCancelar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.setIconTextGap(8);
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-x-gray-24.png"))); // NOI18N
        btnCancelar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnCancelar.setFocusPainted(false);
        jPanel1.add(btnCancelar);
        btnCancelar.setBounds(150, 330, 130, 42);

        btnGuardar.setBackground(new java.awt.Color(228, 179, 84));
        btnGuardar.setOpaque(true);
        btnGuardar.setContentAreaFilled(true);
        btnGuardar.setForeground(new java.awt.Color(19, 19, 23));
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.setIconTextGap(8);
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-check-dark-24.png"))); // NOI18N
        btnGuardar.setBorderPainted(false);
        btnGuardar.setFocusPainted(false);
        jPanel1.add(btnGuardar);
        btnGuardar.setBounds(290, 330, 130, 42);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCancelar;
    public javax.swing.JButton btnGuardar;
    public javax.swing.JComboBox cmbTipo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblMonto;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblTitulo;
    public javax.swing.JTextField txtDescripcion;
    public javax.swing.JTextField txtMonto;
    // End of variables declaration//GEN-END:variables
}
