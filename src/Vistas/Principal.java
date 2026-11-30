package Vistas;

public class Principal extends javax.swing.JFrame {

    public Principal() {
        initComponents();
        
        this.setLocationRelativeTo(null);
        this.setTitle("Gimnasio BigGym");
        
        lblBienvenida.setText("Bienvenido a BigGym");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        lblLogoSidebar = new javax.swing.JLabel();
        lblMarca = new javax.swing.JLabel();
        pnlDivisor = new javax.swing.JPanel();
        btnClientes = new javax.swing.JButton();
        btnEntrenadores = new javax.swing.JButton();
        btnMembresias = new javax.swing.JButton();
        btnRutinas = new javax.swing.JButton();
        btnInventario = new javax.swing.JButton();
        btnVentas = new javax.swing.JButton();
        btnCaja = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        lblSeccionActual = new javax.swing.JLabel();
        lblUsuarioActual = new javax.swing.JLabel();
        lblRolActual = new javax.swing.JLabel();
        panelContenedor = new javax.swing.JPanel();
        lblFondoBienvenida = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblBienvenida = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1500, 900));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(19, 19, 23));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(42, 42, 49)));
        jPanel2.setLayout(null);

        lblLogoSidebar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/Logo 28px.png"))); // NOI18N
        jPanel2.add(lblLogoSidebar);
        lblLogoSidebar.setBounds(20, 4, 28, 28);

        lblMarca.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(255, 255, 255));
        lblMarca.setText("BigGym");
        jPanel2.add(lblMarca);
        lblMarca.setBounds(20, 30, 170, 30);

        pnlDivisor.setBackground(new java.awt.Color(42, 42, 49));
        pnlDivisor.setLayout(null);
        jPanel2.add(pnlDivisor);
        pnlDivisor.setBounds(20, 96, 170, 1);

        btnClientes.setBackground(new java.awt.Color(228, 179, 84));
        btnClientes.setOpaque(true);
        btnClientes.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnClientes.setForeground(new java.awt.Color(19, 19, 23));
        btnClientes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-person-gray-24.png"))); // NOI18N
        btnClientes.setText("Clientes");
        btnClientes.setToolTipText("");
        btnClientes.setBorderPainted(false);
        btnClientes.setContentAreaFilled(true);
        btnClientes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnClientes.setIconTextGap(8);
        btnClientes.setMargin(new java.awt.Insets(2, 16, 2, 2));
        jPanel2.add(btnClientes);
        btnClientes.setBounds(15, 120, 180, 42);

        btnEntrenadores.setBackground(new java.awt.Color(228, 179, 84));
        btnEntrenadores.setOpaque(true);
        btnEntrenadores.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnEntrenadores.setForeground(new java.awt.Color(19, 19, 23));
        btnEntrenadores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-dumbbell-gray-24.png"))); // NOI18N
        btnEntrenadores.setText("Entrenadores");
        btnEntrenadores.setBorderPainted(false);
        btnEntrenadores.setContentAreaFilled(true);
        btnEntrenadores.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnEntrenadores.setIconTextGap(8);
        btnEntrenadores.setMargin(new java.awt.Insets(2, 16, 2, 2));
        jPanel2.add(btnEntrenadores);
        btnEntrenadores.setBounds(15, 165, 180, 42);

        btnMembresias.setBackground(new java.awt.Color(228, 179, 84));
        btnMembresias.setOpaque(true);
        btnMembresias.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnMembresias.setForeground(new java.awt.Color(19, 19, 23));
        btnMembresias.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-card-gray-24.png"))); // NOI18N
        btnMembresias.setText("Membresías");
        btnMembresias.setBorderPainted(false);
        btnMembresias.setContentAreaFilled(true);
        btnMembresias.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMembresias.setIconTextGap(8);
        btnMembresias.setMargin(new java.awt.Insets(2, 16, 2, 2));
        jPanel2.add(btnMembresias);
        btnMembresias.setBounds(15, 210, 180, 42);

        btnRutinas.setBackground(new java.awt.Color(228, 179, 84));
        btnRutinas.setOpaque(true);
        btnRutinas.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnRutinas.setForeground(new java.awt.Color(19, 19, 23));
        btnRutinas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-clipboard-gray-24.png"))); // NOI18N
        btnRutinas.setText("Rutinas");
        btnRutinas.setBorderPainted(false);
        btnRutinas.setContentAreaFilled(true);
        btnRutinas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnRutinas.setIconTextGap(8);
        btnRutinas.setMargin(new java.awt.Insets(2, 16, 2, 2));
        jPanel2.add(btnRutinas);
        btnRutinas.setBounds(15, 255, 180, 42);

        btnInventario.setBackground(new java.awt.Color(228, 179, 84));
        btnInventario.setOpaque(true);
        btnInventario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnInventario.setForeground(new java.awt.Color(19, 19, 23));
        btnInventario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-box-gray-24.png"))); // NOI18N
        btnInventario.setText("Inventario");
        btnInventario.setBorderPainted(false);
        btnInventario.setContentAreaFilled(true);
        btnInventario.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnInventario.setIconTextGap(8);
        btnInventario.setMargin(new java.awt.Insets(2, 16, 2, 2));
        jPanel2.add(btnInventario);
        btnInventario.setBounds(15, 300, 180, 42);

        btnVentas.setBackground(new java.awt.Color(228, 179, 84));
        btnVentas.setOpaque(true);
        btnVentas.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnVentas.setForeground(new java.awt.Color(19, 19, 23));
        btnVentas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-cart-gray-24.png"))); // NOI18N
        btnVentas.setText("Punto de Venta");
        btnVentas.setBorderPainted(false);
        btnVentas.setContentAreaFilled(true);
        btnVentas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnVentas.setIconTextGap(8);
        btnVentas.setMargin(new java.awt.Insets(2, 16, 2, 2));
        jPanel2.add(btnVentas);
        btnVentas.setBounds(15, 345, 180, 42);

        btnCaja.setBackground(new java.awt.Color(228, 179, 84));
        btnCaja.setOpaque(true);
        btnCaja.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCaja.setForeground(new java.awt.Color(19, 19, 23));
        btnCaja.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-register-gray-24.png"))); // NOI18N
        btnCaja.setText("Caja");
        btnCaja.setBorderPainted(false);
        btnCaja.setContentAreaFilled(true);
        btnCaja.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCaja.setIconTextGap(8);
        btnCaja.setMargin(new java.awt.Insets(2, 16, 2, 2));
        jPanel2.add(btnCaja);
        btnCaja.setBounds(15, 390, 180, 42);

        btnReportes.setBackground(new java.awt.Color(228, 179, 84));
        btnReportes.setOpaque(true);
        btnReportes.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnReportes.setForeground(new java.awt.Color(19, 19, 23));
        btnReportes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-chart-gray-24.png"))); // NOI18N
        btnReportes.setText("Reportes");
        btnReportes.setBorderPainted(false);
        btnReportes.setContentAreaFilled(true);
        btnReportes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnReportes.setIconTextGap(8);
        btnReportes.setMargin(new java.awt.Insets(2, 16, 2, 2));
        jPanel2.add(btnReportes);
        btnReportes.setBounds(15, 435, 180, 42);

        btnUsuarios.setBackground(new java.awt.Color(228, 179, 84));
        btnUsuarios.setOpaque(true);
        btnUsuarios.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnUsuarios.setForeground(new java.awt.Color(19, 19, 23));
        btnUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-gear-gray-24.png"))); // NOI18N
        btnUsuarios.setText("Usuarios");
        btnUsuarios.setBorderPainted(false);
        btnUsuarios.setContentAreaFilled(true);
        btnUsuarios.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnUsuarios.setIconTextGap(8);
        btnUsuarios.setMargin(new java.awt.Insets(2, 16, 2, 2));
        jPanel2.add(btnUsuarios);
        btnUsuarios.setBounds(15, 480, 180, 42);

        btnCerrarSesion.setBackground(new java.awt.Color(228, 179, 84));
        btnCerrarSesion.setOpaque(true);
        btnCerrarSesion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCerrarSesion.setForeground(new java.awt.Color(19, 19, 23));
        btnCerrarSesion.setText("Cerrar sesión");
        btnCerrarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-logout-red-24.png"))); // NOI18N
        btnCerrarSesion.setIconTextGap(8);
        btnCerrarSesion.setBorderPainted(false);
        btnCerrarSesion.setContentAreaFilled(true);
        btnCerrarSesion.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCerrarSesion.setMargin(new java.awt.Insets(2, 16, 2, 2));
        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarSesionActionPerformed(evt);
            }
        });
        jPanel2.add(btnCerrarSesion);
        btnCerrarSesion.setBounds(15, 840, 180, 40);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 210, 900);

        jPanel3.setBackground(new java.awt.Color(19, 19, 23));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(42, 42, 49)));
        jPanel3.setLayout(null);

        lblSeccionActual.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblSeccionActual.setForeground(new java.awt.Color(255, 255, 255));
        lblSeccionActual.setText("Inicio");
        jPanel3.add(lblSeccionActual);
        lblSeccionActual.setBounds(20, 20, 400, 30);

        lblUsuarioActual.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblUsuarioActual.setForeground(new java.awt.Color(255, 255, 255));
        lblUsuarioActual.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblUsuarioActual.setText("Usuario");
        jPanel3.add(lblUsuarioActual);
        lblUsuarioActual.setBounds(830, 30, 310, 20);

        lblRolActual.setForeground(new java.awt.Color(228, 179, 84));
        lblRolActual.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblRolActual.setText("Rol");
        jPanel3.add(lblRolActual);
        lblRolActual.setBounds(830, 50, 310, 20);

        jPanel1.add(jPanel3);
        jPanel3.setBounds(210, 0, 1290, 70);

        panelContenedor.setBackground(new java.awt.Color(12, 12, 14));
        panelContenedor.setLayout(null);

        lblFondoBienvenida.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/fondo-bienvenida.png"))); // NOI18N
        panelContenedor.add(lblFondoBienvenida);
        lblFondoBienvenida.setBounds(0, -30, 1290, 830);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/Logo 300px.png"))); // NOI18N
        panelContenedor.add(jLabel1);
        jLabel1.setBounds(495, 220, 300, 300);

        lblBienvenida.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblBienvenida.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenida.setText("Bienvenido a NEXHARA");
        lblBienvenida.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        panelContenedor.add(lblBienvenida);
        lblBienvenida.setBounds(395, 540, 500, 30);

        jPanel1.add(panelContenedor);
        panelContenedor.setBounds(210, 100, 1290, 800);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1500, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void setUsuarioActual(String usuario, String rol) {
        lblUsuarioActual.setText(usuario);
        lblRolActual.setText(rol);
    }

    private void mostrarPanel(javax.swing.JPanel panel, String titulo) {
        panelContenedor.removeAll();
        if (panel == null) {
            panel = crearPanelEnConstruccion(titulo);
        }
        panel.setBounds(0, 0, 1290, 800);
        panelContenedor.add(panel);
        lblSeccionActual.setText(titulo);
        panelContenedor.revalidate();
        panelContenedor.repaint();
    }

    private javax.swing.JPanel crearPanelEnConstruccion(String titulo) {
        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setBackground(new java.awt.Color(12, 12, 14));
        panel.setLayout(null);
        javax.swing.JLabel mensaje = new javax.swing.JLabel("Módulo de " + titulo + " en construcción");
        mensaje.setFont(new java.awt.Font("Segoe UI", 0, 16));
        mensaje.setForeground(new java.awt.Color(120, 120, 128));
        mensaje.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mensaje.setBounds(345, 380, 600, 30);
        panel.add(mensaje);
        return panel;
    }

    

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {
        mostrarPanel(new UsuariosPanel(), "Usuarios");
    }

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {
        biggym.BigGym.mostrarLogin();
        this.dispose();
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Principal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCaja;
    private javax.swing.JButton btnCerrarSesion;
    public javax.swing.JButton btnClientes;
    public javax.swing.JButton btnEntrenadores;
    public javax.swing.JButton btnInventario;
    public javax.swing.JButton btnMembresias;
    public javax.swing.JButton btnReportes;
    public javax.swing.JButton btnRutinas;
    public javax.swing.JButton btnUsuarios;
    public javax.swing.JButton btnVentas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lblBienvenida;
    public javax.swing.JLabel lblFondoBienvenida;
    private javax.swing.JLabel lblLogoSidebar;
    private javax.swing.JLabel lblMarca;
    public javax.swing.JLabel lblRolActual;
    private javax.swing.JLabel lblSeccionActual;
    public javax.swing.JLabel lblUsuarioActual;
    public javax.swing.JPanel panelContenedor;
    private javax.swing.JPanel pnlDivisor;
    // End of variables declaration//GEN-END:variables
}
