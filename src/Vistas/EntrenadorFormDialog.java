package Vistas;

public class EntrenadorFormDialog extends javax.swing.JDialog {

    public EntrenadorFormDialog(java.awt.Frame padre, boolean modal) {
        super(padre, modal);
        initComponents();
        EstiloCombos.aplicar(this);
        setLocationRelativeTo(null);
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
        txtApellido = new javax.swing.JTextField();
        lblIdentidad = new javax.swing.JLabel();
        txtIdentidad = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblFechaContratacion = new javax.swing.JLabel();
        txtFechaContratacion = new javax.swing.JTextField();
        lblEspecialidad = new javax.swing.JLabel();
        cmbEspecialidad = new javax.swing.JComboBox();
        lblDireccion = new javax.swing.JLabel();
        scrollDireccion = new javax.swing.JScrollPane();
        txtDireccion = new javax.swing.JTextArea();
        lblEstado = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nuevo Entrenador");
        setMaximumSize(new java.awt.Dimension(640, 700));
        setMinimumSize(new java.awt.Dimension(640, 700));
        setModal(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Nuevo Entrenador");
        jPanel1.add(lblTitulo);
        lblTitulo.setBounds(30, 25, 400, 30);

        lblSubtitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo.setText("Completa la información del entrenador");
        jPanel1.add(lblSubtitulo);
        lblSubtitulo.setBounds(30, 58, 400, 18);

        lblCodigo.setForeground(new java.awt.Color(170, 170, 176));
        lblCodigo.setText("Código");
        jPanel1.add(lblCodigo);
        lblCodigo.setBounds(30, 100, 270, 18);

        txtCodigo.setBackground(new java.awt.Color(19, 19, 23));
        txtCodigo.setForeground(new java.awt.Color(255, 255, 255));
        txtCodigo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCodigo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtCodigo.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtCodigo);
        txtCodigo.setBounds(30, 120, 270, 38);

        lblNombre.setForeground(new java.awt.Color(170, 170, 176));
        lblNombre.setText("Nombre");
        jPanel1.add(lblNombre);
        lblNombre.setBounds(330, 100, 270, 18);

        txtNombre.setBackground(new java.awt.Color(19, 19, 23));
        txtNombre.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNombre.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtNombre.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtNombre);
        txtNombre.setBounds(330, 120, 270, 38);

        lblApellido.setForeground(new java.awt.Color(170, 170, 176));
        lblApellido.setText("Apellido");
        jPanel1.add(lblApellido);
        lblApellido.setBounds(30, 175, 270, 18);

        txtApellido.setBackground(new java.awt.Color(19, 19, 23));
        txtApellido.setForeground(new java.awt.Color(255, 255, 255));
        txtApellido.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtApellido.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtApellido.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtApellido);
        txtApellido.setBounds(30, 195, 270, 38);

        lblIdentidad.setForeground(new java.awt.Color(170, 170, 176));
        lblIdentidad.setText("Identidad");
        jPanel1.add(lblIdentidad);
        lblIdentidad.setBounds(330, 175, 270, 18);

        txtIdentidad.setBackground(new java.awt.Color(19, 19, 23));
        txtIdentidad.setForeground(new java.awt.Color(255, 255, 255));
        txtIdentidad.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtIdentidad.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtIdentidad.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtIdentidad);
        txtIdentidad.setBounds(330, 195, 270, 38);

        lblTelefono.setForeground(new java.awt.Color(170, 170, 176));
        lblTelefono.setText("Teléfono");
        jPanel1.add(lblTelefono);
        lblTelefono.setBounds(30, 250, 270, 18);

        txtTelefono.setBackground(new java.awt.Color(19, 19, 23));
        txtTelefono.setForeground(new java.awt.Color(255, 255, 255));
        txtTelefono.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTelefono.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtTelefono.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtTelefono);
        txtTelefono.setBounds(30, 270, 270, 38);

        lblCorreo.setForeground(new java.awt.Color(170, 170, 176));
        lblCorreo.setText("Correo electrónico");
        jPanel1.add(lblCorreo);
        lblCorreo.setBounds(330, 250, 270, 18);

        txtCorreo.setBackground(new java.awt.Color(19, 19, 23));
        txtCorreo.setForeground(new java.awt.Color(255, 255, 255));
        txtCorreo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCorreo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtCorreo.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtCorreo);
        txtCorreo.setBounds(330, 270, 270, 38);

        lblFechaContratacion.setForeground(new java.awt.Color(170, 170, 176));
        lblFechaContratacion.setText("Fecha de contratación (dd/mm/aaaa)");
        jPanel1.add(lblFechaContratacion);
        lblFechaContratacion.setBounds(30, 325, 270, 18);

        txtFechaContratacion.setBackground(new java.awt.Color(19, 19, 23));
        txtFechaContratacion.setForeground(new java.awt.Color(255, 255, 255));
        txtFechaContratacion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtFechaContratacion.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtFechaContratacion.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtFechaContratacion);
        txtFechaContratacion.setBounds(30, 345, 270, 38);

        lblEspecialidad.setForeground(new java.awt.Color(170, 170, 176));
        lblEspecialidad.setText("Especialidad");
        jPanel1.add(lblEspecialidad);
        lblEspecialidad.setBounds(330, 325, 270, 18);

        cmbEspecialidad.setBackground(new java.awt.Color(19, 19, 23));
        cmbEspecialidad.setEditable(true);
        cmbEspecialidad.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEspecialidad.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Musculación", "Funcional", "Pérdida de grasa", "Hipertrofia", "Fuerza", "Powerlifting", "Cardio", "CrossFit", "Yoga" }));
        jPanel1.add(cmbEspecialidad);
        cmbEspecialidad.setBounds(330, 345, 270, 38);

        lblDireccion.setForeground(new java.awt.Color(170, 170, 176));
        lblDireccion.setText("Dirección");
        jPanel1.add(lblDireccion);
        lblDireccion.setBounds(30, 400, 570, 18);

        scrollDireccion.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        txtDireccion.setBackground(new java.awt.Color(19, 19, 23));
        txtDireccion.setForeground(new java.awt.Color(255, 255, 255));
        txtDireccion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDireccion.setLineWrap(true);
        txtDireccion.setRows(2);
        txtDireccion.setWrapStyleWord(true);
        scrollDireccion.setViewportView(txtDireccion);

        jPanel1.add(scrollDireccion);
        scrollDireccion.setBounds(30, 420, 570, 65);

        lblEstado.setForeground(new java.awt.Color(170, 170, 176));
        lblEstado.setText("Estado");
        jPanel1.add(lblEstado);
        lblEstado.setBounds(30, 500, 270, 18);

        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activo", "Inactivo" }));
        cmbEstado.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstado.setForeground(new java.awt.Color(255, 255, 255));
        cmbEstado.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jPanel1.add(cmbEstado);
        cmbEstado.setBounds(30, 520, 270, 38);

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
        btnCancelar.setBounds(330, 600, 130, 42);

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
        btnGuardar.setBounds(470, 600, 140, 42);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }
    
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCancelar;
    public javax.swing.JButton btnGuardar;
    public javax.swing.JComboBox cmbEspecialidad;
    public javax.swing.JComboBox cmbEstado;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblEspecialidad;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFechaContratacion;
    private javax.swing.JLabel lblIdentidad;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane scrollDireccion;
    public javax.swing.JTextField txtApellido;
    public javax.swing.JTextField txtCodigo;
    public javax.swing.JTextField txtCorreo;
    public javax.swing.JTextArea txtDireccion;
    public javax.swing.JTextField txtFechaContratacion;
    public javax.swing.JTextField txtIdentidad;
    public javax.swing.JTextField txtNombre;
    public javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
