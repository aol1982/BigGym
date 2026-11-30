package Vistas;

import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ClienteFormDialog extends javax.swing.JDialog {

    public ClienteFormDialog() {
        initComponents();
        EstiloCombos.aplicar(this);
        setLocationRelativeTo(null);
    }
    
    public String seleccionarFoto () {
        JFileChooser archivo = new JFileChooser();
        String ruta = System.getProperty("user.dir") + "/src/imgs/Fotos";
        archivo.setCurrentDirectory(new File(ruta));
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("imagenes", "jpg", "gif", "png", "jpeg");
        archivo.addChoosableFileFilter(filtro);
        int estado = archivo.showOpenDialog(this);
        if (estado == JFileChooser.APPROVE_OPTION) {
            return  archivo.getSelectedFile().getAbsolutePath();
        }
        return null;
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
        lblFechaIngreso = new javax.swing.JLabel();
        txtFechaIngreso = new javax.swing.JTextField();
        lblObjetivo = new javax.swing.JLabel();
        cmbObjetivo = new javax.swing.JComboBox();
        lblDireccion = new javax.swing.JLabel();
        scrollDireccion = new javax.swing.JScrollPane();
        txtDireccion = new javax.swing.JTextArea();
        lblFotografia = new javax.swing.JLabel();
        pnlFoto = new javax.swing.JPanel();
        lblFotoPreview = new javax.swing.JLabel();
        btnSeleccionarFoto = new javax.swing.JButton();
        btnQuitarFoto = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nuevo Cliente");
        setMaximumSize(new java.awt.Dimension(640, 780));
        setMinimumSize(new java.awt.Dimension(640, 780));
        setModal(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Nuevo Cliente");
        jPanel1.add(lblTitulo);
        lblTitulo.setBounds(30, 25, 400, 30);

        lblSubtitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo.setText("Completa la información del cliente");
        jPanel1.add(lblSubtitulo);
        lblSubtitulo.setBounds(30, 58, 400, 18);

        lblCodigo.setForeground(new java.awt.Color(170, 170, 176));
        lblCodigo.setText("Usuario_Id");
        jPanel1.add(lblCodigo);
        lblCodigo.setBounds(30, 100, 270, 18);

        txtCodigo.setBackground(new java.awt.Color(19, 19, 23));
        txtCodigo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtCodigo.setForeground(new java.awt.Color(255, 255, 255));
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
        lblApellido.setText("Apellido");
        jPanel1.add(lblApellido);
        lblApellido.setBounds(30, 175, 270, 18);

        txtApellido.setBackground(new java.awt.Color(19, 19, 23));
        txtApellido.setForeground(new java.awt.Color(255, 255, 255));
        txtApellido.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtApellido.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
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
        jPanel1.add(txtCorreo);
        txtCorreo.setBounds(330, 270, 270, 38);

        lblFechaIngreso.setForeground(new java.awt.Color(170, 170, 176));
        lblFechaIngreso.setText("Fecha de ingreso (dd/mm/aaaa)");
        jPanel1.add(lblFechaIngreso);
        lblFechaIngreso.setBounds(30, 325, 270, 18);

        txtFechaIngreso.setBackground(new java.awt.Color(19, 19, 23));
        txtFechaIngreso.setForeground(new java.awt.Color(255, 255, 255));
        txtFechaIngreso.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtFechaIngreso.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(txtFechaIngreso);
        txtFechaIngreso.setBounds(30, 345, 270, 38);

        lblObjetivo.setForeground(new java.awt.Color(170, 170, 176));
        lblObjetivo.setText("Objetivo");
        jPanel1.add(lblObjetivo);
        lblObjetivo.setBounds(330, 325, 270, 18);

        cmbObjetivo.setBackground(new java.awt.Color(19, 19, 23));
        cmbObjetivo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbObjetivo.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Bajar de peso", "Mantener peso", "Subir de peso", "Ganancia muscular" }));
        jPanel1.add(cmbObjetivo);
        cmbObjetivo.setBounds(330, 345, 270, 38);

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
        scrollDireccion.setBounds(30, 420, 570, 60);

        lblFotografia.setForeground(new java.awt.Color(170, 170, 176));
        lblFotografia.setText("Fotografía");
        jPanel1.add(lblFotografia);
        lblFotografia.setBounds(30, 495, 270, 18);

        pnlFoto.setBackground(new java.awt.Color(19, 19, 23));
        pnlFoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        pnlFoto.setLayout(null);

        lblFotoPreview.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFotoPreview.setForeground(new java.awt.Color(120, 120, 128));
        lblFotoPreview.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblFotoPreview.setText("Sin foto");
        pnlFoto.add(lblFotoPreview);
        lblFotoPreview.setBounds(0, 0, 110, 110);

        jPanel1.add(pnlFoto);
        pnlFoto.setBounds(30, 515, 110, 110);

        btnSeleccionarFoto.setBackground(new java.awt.Color(228, 179, 84));
        btnSeleccionarFoto.setOpaque(true);
        btnSeleccionarFoto.setContentAreaFilled(true);
        btnSeleccionarFoto.setForeground(new java.awt.Color(19, 19, 23));
        btnSeleccionarFoto.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSeleccionarFoto.setText("Seleccionar foto");
        btnSeleccionarFoto.setIconTextGap(8);
        btnSeleccionarFoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-camera-gray-24.png"))); // NOI18N
        btnSeleccionarFoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnSeleccionarFoto.setFocusPainted(false);
        jPanel1.add(btnSeleccionarFoto);
        btnSeleccionarFoto.setBounds(160, 515, 200, 42);

        btnQuitarFoto.setBackground(new java.awt.Color(228, 179, 84));
        btnQuitarFoto.setOpaque(true);
        btnQuitarFoto.setContentAreaFilled(true);
        btnQuitarFoto.setForeground(new java.awt.Color(19, 19, 23));
        btnQuitarFoto.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnQuitarFoto.setText("Quitar foto");
        btnQuitarFoto.setIconTextGap(8);
        btnQuitarFoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-trash-red-24.png"))); // NOI18N
        btnQuitarFoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnQuitarFoto.setFocusPainted(false);
        jPanel1.add(btnQuitarFoto);
        btnQuitarFoto.setBounds(160, 565, 200, 42);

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
                new ClienteFormDialog().setVisible(true);
            }
        });
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCancelar;
    public javax.swing.JButton btnGuardar;
    public javax.swing.JButton btnQuitarFoto;
    public javax.swing.JButton btnSeleccionarFoto;
    public javax.swing.JComboBox cmbObjetivo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblFechaIngreso;
    public javax.swing.JLabel lblFotoPreview;
    private javax.swing.JLabel lblFotografia;
    private javax.swing.JLabel lblIdentidad;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblObjetivo;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlFoto;
    private javax.swing.JScrollPane scrollDireccion;
    public javax.swing.JTextField txtApellido;
    public javax.swing.JTextField txtCodigo;
    public javax.swing.JTextField txtCorreo;
    public javax.swing.JTextArea txtDireccion;
    public javax.swing.JTextField txtFechaIngreso;
    public javax.swing.JTextField txtIdentidad;
    public javax.swing.JTextField txtNombre;
    public javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
