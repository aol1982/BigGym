package Vistas;

public class AbrirCajaFormDialog extends javax.swing.JDialog {

    public AbrirCajaFormDialog(java.awt.Frame padre, boolean modal) {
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
        lblFondoInicial = new javax.swing.JLabel();
        txtFondoInicial = new javax.swing.JTextField();
        lblObservaciones = new javax.swing.JLabel();
        txtObservaciones = new javax.swing.JTextField();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Abrir Caja");
        setMaximumSize(new java.awt.Dimension(460, 340));
        setMinimumSize(new java.awt.Dimension(460, 340));
        setModal(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Abrir Caja");
        jPanel1.add(lblTitulo);
        lblTitulo.setBounds(30, 25, 400, 30);

        lblSubtitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo.setText("Registra el fondo con el que inicia el turno");
        jPanel1.add(lblSubtitulo);
        lblSubtitulo.setBounds(30, 58, 400, 18);

        lblFondoInicial.setForeground(new java.awt.Color(170, 170, 176));
        lblFondoInicial.setText("Fondo inicial (L.)");
        jPanel1.add(lblFondoInicial);
        lblFondoInicial.setBounds(30, 100, 390, 18);

        txtFondoInicial.setBackground(new java.awt.Color(19, 19, 23));
        txtFondoInicial.setForeground(new java.awt.Color(255, 255, 255));
        txtFondoInicial.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtFondoInicial.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtFondoInicial.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtFondoInicial);
        txtFondoInicial.setBounds(30, 120, 390, 38);

        lblObservaciones.setForeground(new java.awt.Color(170, 170, 176));
        lblObservaciones.setText("Observaciones (opcional)");
        jPanel1.add(lblObservaciones);
        lblObservaciones.setBounds(30, 175, 390, 18);

        txtObservaciones.setBackground(new java.awt.Color(19, 19, 23));
        txtObservaciones.setForeground(new java.awt.Color(255, 255, 255));
        txtObservaciones.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObservaciones.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObservaciones.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtObservaciones);
        txtObservaciones.setBounds(30, 195, 390, 38);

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
        btnCancelar.setBounds(150, 270, 130, 42);

        btnGuardar.setBackground(new java.awt.Color(228, 179, 84));
        btnGuardar.setOpaque(true);
        btnGuardar.setContentAreaFilled(true);
        btnGuardar.setForeground(new java.awt.Color(19, 19, 23));
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardar.setText("Abrir Caja");
        btnGuardar.setIconTextGap(8);
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-lock-open-dark-24.png"))); // NOI18N
        btnGuardar.setBorderPainted(false);
        btnGuardar.setFocusPainted(false);
        jPanel1.add(btnGuardar);
        btnGuardar.setBounds(290, 270, 130, 42);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCancelar;
    public javax.swing.JButton btnGuardar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblFondoInicial;
    private javax.swing.JLabel lblObservaciones;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    public javax.swing.JTextField txtFondoInicial;
    public javax.swing.JTextField txtObservaciones;
    // End of variables declaration//GEN-END:variables
}
