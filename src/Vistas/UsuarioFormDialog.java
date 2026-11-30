package Vistas;

import Modelo.ClientesPOO;
import java.awt.Component;
import java.awt.Color;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

public class UsuarioFormDialog extends javax.swing.JDialog {

    public UsuarioFormDialog(java.awt.Frame padre, boolean modal) {
        super(padre, modal);
        initComponents();
        EstiloCombos.aplicar(this);
        cmbCliente.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista,
                    Object valor,
                    int indice,
                    boolean seleccionado,
                    boolean tieneFoco) {
                super.getListCellRendererComponent(
                        lista, valor, indice, seleccionado, tieneFoco);
                setOpaque(true);
                setBackground(seleccionado
                        ? new Color(42, 42, 49) : new Color(19, 19, 23));
                setForeground(new Color(230, 230, 230));
                if (valor instanceof ClientesPOO cliente) {
                    String nombre = cliente.getNombre() + " "
                            + cliente.getApellido();
                    String identidad = cliente.getIdentidad();
                    setText(identidad == null || identidad.isBlank()
                            ? nombre : nombre + " - " + identidad);
                } else {
                    setText("Seleccione un cliente");
                }
                return this;
            }
        });
        mostrarSelectorCliente(false);
        setLocationRelativeTo(padre);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblContrasena = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JPasswordField();
        lblRol = new javax.swing.JLabel();
        cmbRol = new javax.swing.JComboBox();
        lblEstado = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox();
        lblCliente = new javax.swing.JLabel();
        cmbCliente = new javax.swing.JComboBox<>();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Crear Usuario");
        setMaximumSize(new java.awt.Dimension(500, 520));
        setMinimumSize(new java.awt.Dimension(500, 460));
        setModal(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Crear Usuario");
        jPanel1.add(lblTitulo);
        lblTitulo.setBounds(30, 25, 400, 30);

        lblSubtitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo.setText("Completa los datos de acceso del usuario");
        jPanel1.add(lblSubtitulo);
        lblSubtitulo.setBounds(30, 58, 400, 18);

        lblUsuario.setForeground(new java.awt.Color(170, 170, 176));
        lblUsuario.setText("Usuario");
        jPanel1.add(lblUsuario);
        lblUsuario.setBounds(30, 100, 430, 18);

        txtUsuario.setBackground(new java.awt.Color(19, 19, 23));
        txtUsuario.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtUsuario.setForeground(new java.awt.Color(255, 255, 255));
        txtUsuario.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtUsuario.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtUsuario);
        txtUsuario.setBounds(30, 120, 430, 38);

        lblContrasena.setForeground(new java.awt.Color(170, 170, 176));
        lblContrasena.setText("Contraseña");
        jPanel1.add(lblContrasena);
        lblContrasena.setBounds(30, 175, 430, 18);

        txtContrasena.setBackground(new java.awt.Color(19, 19, 23));
        txtContrasena.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtContrasena.setForeground(new java.awt.Color(255, 255, 255));
        txtContrasena.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtContrasena.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtContrasena);
        txtContrasena.setBounds(30, 195, 430, 38);

        lblRol.setForeground(new java.awt.Color(170, 170, 176));
        lblRol.setText("Rol");
        jPanel1.add(lblRol);
        lblRol.setBounds(30, 250, 205, 18);

        cmbRol.setBackground(new java.awt.Color(19, 19, 23));
        cmbRol.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbRol.setForeground(new java.awt.Color(255, 255, 255));
        cmbRol.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Administrador", "Entrenador", "Cliente" }));
        jPanel1.add(cmbRol);
        cmbRol.setBounds(40, 270, 205, 38);

        lblEstado.setForeground(new java.awt.Color(170, 170, 176));
        lblEstado.setText("Estado");
        jPanel1.add(lblEstado);
        lblEstado.setBounds(255, 250, 205, 18);

        cmbEstado.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstado.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEstado.setForeground(new java.awt.Color(255, 255, 255));
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activo", "Inactivo" }));
        jPanel1.add(cmbEstado);
        cmbEstado.setBounds(255, 270, 205, 38);

        lblCliente.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente.setText("Cliente asociado (solo para el rol Cliente)");
        jPanel1.add(lblCliente);
        lblCliente.setBounds(30, 320, 430, 18);

        cmbCliente.setBackground(new java.awt.Color(19, 19, 23));
        cmbCliente.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbCliente.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(cmbCliente);
        cmbCliente.setBounds(30, 340, 430, 38);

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
        btnCancelar.setBounds(190, 430, 130, 42);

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
        btnGuardar.setBounds(330, 430, 130, 42);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 520, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void mostrarSelectorCliente(boolean mostrar) {
        lblCliente.setVisible(mostrar);
        cmbCliente.setVisible(mostrar);
        int posicionBotones = mostrar ? 430 : 370;
        btnCancelar.setBounds(190, posicionBotones, 130, 42);
        btnGuardar.setBounds(330, posicionBotones, 130, 42);
        setSize(500, mostrar ? 520 : 460);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCancelar;
    public javax.swing.JButton btnGuardar;
    public javax.swing.JComboBox cmbEstado;
    public javax.swing.JComboBox<ClientesPOO> cmbCliente;
    public javax.swing.JComboBox cmbRol;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblContrasena;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblRol;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuario;
    public javax.swing.JPasswordField txtContrasena;
    public javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
