package Vistas;

public class ProveedorFormDialog extends javax.swing.JDialog {

    public ProveedorFormDialog(java.awt.Frame padre, boolean modal) {
        super(padre, modal);
        initComponents();
        EstiloCombos.aplicar(this);
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtRTN = new javax.swing.JTextField();
        lblIdentidad = new javax.swing.JLabel();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        txtCorreo = new javax.swing.JTextField();
        lblDireccion = new javax.swing.JLabel();
        scrollDireccion = new javax.swing.JScrollPane();
        txtDireccion = new javax.swing.JTextArea();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        cmbEstado = new javax.swing.JComboBox();
        lblEstado = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nuevo Proveedor");
        setMinimumSize(new java.awt.Dimension(640, 780));
        setModal(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Nuevo Proveedor");
        jPanel1.add(lblTitulo);
        lblTitulo.setBounds(30, 25, 400, 30);

        lblSubtitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo.setText("Completa la información del proveedor");
        jPanel1.add(lblSubtitulo);
        lblSubtitulo.setBounds(30, 58, 400, 18);

        lblCodigo.setForeground(new java.awt.Color(170, 170, 176));
        lblCodigo.setText("Código");
        jPanel1.add(lblCodigo);
        lblCodigo.setBounds(30, 100, 270, 18);

        txtCodigo.setEditable(false);
        txtCodigo.setBackground(new java.awt.Color(19, 19, 23));
        txtCodigo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCodigo.setForeground(new java.awt.Color(255, 255, 255));
        txtCodigo.setText("0");
        txtCodigo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(txtCodigo);
        txtCodigo.setBounds(30, 120, 270, 38);

        lblNombre.setForeground(new java.awt.Color(170, 170, 176));
        lblNombre.setText("Nombre");
        jPanel1.add(lblNombre);
        lblNombre.setBounds(330, 100, 270, 18);

        txtNombre.setBackground(new java.awt.Color(19, 19, 23));
        txtNombre.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNombre.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(txtNombre);
        txtNombre.setBounds(330, 120, 270, 38);

        lblApellido.setForeground(new java.awt.Color(170, 170, 176));
        lblApellido.setText("RTN");
        jPanel1.add(lblApellido);
        lblApellido.setBounds(30, 175, 270, 18);

        txtRTN.setBackground(new java.awt.Color(19, 19, 23));
        txtRTN.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtRTN.setForeground(new java.awt.Color(255, 255, 255));
        txtRTN.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(txtRTN);
        txtRTN.setBounds(30, 195, 270, 38);

        lblIdentidad.setForeground(new java.awt.Color(170, 170, 176));
        lblIdentidad.setText("Teléfono");
        jPanel1.add(lblIdentidad);
        lblIdentidad.setBounds(330, 175, 270, 18);

        lblTelefono.setForeground(new java.awt.Color(170, 170, 176));
        lblTelefono.setText("Correo electrónico");
        jPanel1.add(lblTelefono);
        lblTelefono.setBounds(30, 250, 270, 18);

        txtTelefono.setBackground(new java.awt.Color(19, 19, 23));
        txtTelefono.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTelefono.setForeground(new java.awt.Color(255, 255, 255));
        txtTelefono.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(txtTelefono);
        txtTelefono.setBounds(330, 200, 270, 38);

        txtCorreo.setBackground(new java.awt.Color(19, 19, 23));
        txtCorreo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCorreo.setForeground(new java.awt.Color(255, 255, 255));
        txtCorreo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(txtCorreo);
        txtCorreo.setBounds(30, 270, 270, 38);

        lblDireccion.setForeground(new java.awt.Color(170, 170, 176));
        lblDireccion.setText("Dirección");
        jPanel1.add(lblDireccion);
        lblDireccion.setBounds(30, 330, 570, 18);

        scrollDireccion.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        txtDireccion.setBackground(new java.awt.Color(19, 19, 23));
        txtDireccion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDireccion.setForeground(new java.awt.Color(255, 255, 255));
        txtDireccion.setLineWrap(true);
        txtDireccion.setRows(2);
        txtDireccion.setWrapStyleWord(true);
        scrollDireccion.setViewportView(txtDireccion);

        jPanel1.add(scrollDireccion);
        scrollDireccion.setBounds(30, 350, 570, 60);

        btnCancelar.setBackground(new java.awt.Color(228, 179, 84));
        btnCancelar.setOpaque(true);
        btnCancelar.setContentAreaFilled(true);
        btnCancelar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCancelar.setForeground(new java.awt.Color(19, 19, 23));
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-x-gray-24.png"))); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnCancelar.setFocusPainted(false);
        btnCancelar.setIconTextGap(8);
        jPanel1.add(btnCancelar);
        btnCancelar.setBounds(330, 670, 130, 42);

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
        btnGuardar.setBounds(470, 670, 140, 42);

        cmbEstado.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstado.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEstado.setForeground(new java.awt.Color(255, 255, 255));
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activo", "Inactivo" }));
        jPanel1.add(cmbEstado);
        cmbEstado.setBounds(30, 470, 270, 38);

        lblEstado.setForeground(new java.awt.Color(170, 170, 176));
        lblEstado.setText("Estado");
        jPanel1.add(lblEstado);
        lblEstado.setBounds(30, 450, 270, 18);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 780, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCancelar;
    public javax.swing.JButton btnGuardar;
    public javax.swing.JComboBox cmbEstado;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblIdentidad;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane scrollDireccion;
    public javax.swing.JTextField txtCodigo;
    public javax.swing.JTextField txtCorreo;
    public javax.swing.JTextArea txtDireccion;
    public javax.swing.JTextField txtNombre;
    public javax.swing.JTextField txtRTN;
    public javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
