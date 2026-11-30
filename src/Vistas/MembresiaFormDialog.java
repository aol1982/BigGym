package Vistas;

public class MembresiaFormDialog extends javax.swing.JDialog {

    public MembresiaFormDialog(java.awt.Frame padre, boolean modal) {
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
        lblCliente = new javax.swing.JLabel();
        cmbCliente = new javax.swing.JComboBox();
        lblPlan = new javax.swing.JLabel();
        cmbPlan = new javax.swing.JComboBox();
        lblPrecioPagado = new javax.swing.JLabel();
        txtPrecioPagado = new javax.swing.JTextField();
        lblFechaInicio = new javax.swing.JLabel();
        txtFechaInicio = new javax.swing.JTextField();
        lblFechaVencimiento = new javax.swing.JLabel();
        txtFechaVencimiento = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nueva Membresía");
        setMaximumSize(new java.awt.Dimension(500, 540));
        setMinimumSize(new java.awt.Dimension(500, 540));
        setModal(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Nueva Membresía");
        jPanel1.add(lblTitulo);
        lblTitulo.setBounds(30, 25, 400, 30);

        lblSubtitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo.setText("Asigna o renueva el plan del cliente");
        jPanel1.add(lblSubtitulo);
        lblSubtitulo.setBounds(30, 58, 400, 18);

        lblCliente.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente.setText("Cliente");
        jPanel1.add(lblCliente);
        lblCliente.setBounds(30, 100, 430, 18);

        cmbCliente.setBackground(new java.awt.Color(19, 19, 23));
        cmbCliente.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(cmbCliente);
        cmbCliente.setBounds(30, 120, 430, 38);

        lblPlan.setForeground(new java.awt.Color(170, 170, 176));
        lblPlan.setText("Plan");
        jPanel1.add(lblPlan);
        lblPlan.setBounds(30, 175, 205, 18);

        cmbPlan.setBackground(new java.awt.Color(19, 19, 23));
        cmbPlan.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbPlan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Mensual", "Trimestral", "Semestral", "Anual" }));
        jPanel1.add(cmbPlan);
        cmbPlan.setBounds(30, 195, 205, 38);

        lblPrecioPagado.setForeground(new java.awt.Color(170, 170, 176));
        lblPrecioPagado.setText("Precio pagado (L.)");
        jPanel1.add(lblPrecioPagado);
        lblPrecioPagado.setBounds(255, 175, 205, 18);

        txtPrecioPagado.setBackground(new java.awt.Color(19, 19, 23));
        txtPrecioPagado.setForeground(new java.awt.Color(255, 255, 255));
        txtPrecioPagado.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPrecioPagado.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtPrecioPagado.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtPrecioPagado);
        txtPrecioPagado.setBounds(255, 195, 205, 38);

        lblFechaInicio.setForeground(new java.awt.Color(170, 170, 176));
        lblFechaInicio.setText("Fecha inicio (dd/mm/aaaa)");
        jPanel1.add(lblFechaInicio);
        lblFechaInicio.setBounds(30, 250, 205, 18);

        txtFechaInicio.setBackground(new java.awt.Color(19, 19, 23));
        txtFechaInicio.setForeground(new java.awt.Color(255, 255, 255));
        txtFechaInicio.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtFechaInicio.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtFechaInicio.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtFechaInicio);
        txtFechaInicio.setBounds(30, 270, 205, 38);

        lblFechaVencimiento.setForeground(new java.awt.Color(170, 170, 176));
        lblFechaVencimiento.setText("Fecha vencimiento (dd/mm/aaaa)");
        jPanel1.add(lblFechaVencimiento);
        lblFechaVencimiento.setBounds(255, 250, 205, 18);

        txtFechaVencimiento.setBackground(new java.awt.Color(19, 19, 23));
        txtFechaVencimiento.setForeground(new java.awt.Color(255, 255, 255));
        txtFechaVencimiento.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtFechaVencimiento.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtFechaVencimiento.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtFechaVencimiento);
        txtFechaVencimiento.setBounds(255, 270, 205, 38);

        lblEstado.setForeground(new java.awt.Color(170, 170, 176));
        lblEstado.setText("Estado");
        jPanel1.add(lblEstado);
        lblEstado.setBounds(30, 325, 205, 18);

        cmbEstado.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstado.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activa", "Vencida", "Cancelada" }));
        jPanel1.add(cmbEstado);
        cmbEstado.setBounds(30, 345, 205, 38);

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
        btnCancelar.setBounds(190, 440, 130, 42);

        btnGuardar.setBackground(new java.awt.Color(228, 179, 84));
        btnGuardar.setOpaque(true);
        btnGuardar.setContentAreaFilled(true);
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(19, 19, 23));
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-check-dark-24.png"))); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.setBorderPainted(false);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setIconTextGap(8);
        jPanel1.add(btnGuardar);
        btnGuardar.setBounds(330, 440, 130, 42);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCancelar;
    public javax.swing.JButton btnGuardar;
    public javax.swing.JComboBox cmbCliente;
    public javax.swing.JComboBox cmbEstado;
    public javax.swing.JComboBox cmbPlan;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFechaInicio;
    private javax.swing.JLabel lblFechaVencimiento;
    private javax.swing.JLabel lblPlan;
    private javax.swing.JLabel lblPrecioPagado;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    public javax.swing.JTextField txtFechaInicio;
    public javax.swing.JTextField txtFechaVencimiento;
    public javax.swing.JTextField txtPrecioPagado;
    // End of variables declaration//GEN-END:variables
}
