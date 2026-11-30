package Vistas;

public class UsuariosPanel extends javax.swing.JPanel {

    public UsuariosPanel() {
    initComponents();
    EstiloCombos.aplicar(this);

    tblUsuarios.setVisible(true);
    tblUsuarios.setEnabled(true);
    tblUsuarios.setOpaque(true);
    tblUsuarios.setRowHeight(34);
    tblUsuarios.setBackground(java.awt.Color.WHITE);
    tblUsuarios.setForeground(java.awt.Color.BLACK);
    tblUsuarios.setSelectionBackground(
            new java.awt.Color(228, 179, 84)
    );
    tblUsuarios.setSelectionForeground(
            java.awt.Color.BLACK
    );
    tblUsuarios.setShowHorizontalLines(true);
    tblUsuarios.setShowVerticalLines(true);
    tblUsuarios.setGridColor(java.awt.Color.GRAY);
    tblUsuarios.setFillsViewportHeight(true);

    scrollTabla.setViewportView(tblUsuarios);
    scrollTabla.getViewport().setBackground(
            java.awt.Color.WHITE
    );
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBarra = new javax.swing.JPanel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        cmbRol = new javax.swing.JComboBox();
        btnEliminar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        scrollTabla = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();

        setBackground(new java.awt.Color(12, 12, 14));
        setPreferredSize(new java.awt.Dimension(1290, 800));
        setLayout(null);

        pnlBarra.setOpaque(false);
        pnlBarra.setLayout(null);

        txtBuscar.setBackground(new java.awt.Color(19, 19, 23));
        txtBuscar.setForeground(new java.awt.Color(255, 255, 255));
        txtBuscar.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBuscar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        pnlBarra.add(txtBuscar);
        txtBuscar.setBounds(0, 0, 260, 38);

        btnBuscar.setBackground(new java.awt.Color(228, 179, 84));
        btnBuscar.setOpaque(true);
        btnBuscar.setContentAreaFilled(true);
        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(19, 19, 23));
        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-search-gray-24.png"))); // NOI18N
        btnBuscar.setText("Buscar");
        btnBuscar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnBuscar.setFocusPainted(false);
        btnBuscar.setIconTextGap(8);
        pnlBarra.add(btnBuscar);
        btnBuscar.setBounds(270, 0, 90, 38);

        cmbRol.setBackground(new java.awt.Color(19, 19, 23));
        cmbRol.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbRol.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Todos los roles", "Administrador", "Entrenador", "Cliente" }));
        pnlBarra.add(cmbRol);
        cmbRol.setBounds(375, 0, 200, 38);

        btnEliminar.setBackground(new java.awt.Color(228, 179, 84));
        btnEliminar.setOpaque(true);
        btnEliminar.setContentAreaFilled(true);
        btnEliminar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(19, 19, 23));
        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-trash-red-24.png"))); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(224, 108, 108), 1, true));
        btnEliminar.setFocusPainted(false);
        pnlBarra.add(btnEliminar);
        btnEliminar.setBounds(640, 0, 110, 38);

        btnEditar.setBackground(new java.awt.Color(228, 179, 84));
        btnEditar.setOpaque(true);
        btnEditar.setContentAreaFilled(true);
        btnEditar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(19, 19, 23));
        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-edit-gray-24.png"))); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnEditar.setFocusPainted(false);
        pnlBarra.add(btnEditar);
        btnEditar.setBounds(760, 0, 110, 38);

        btnNuevo.setBackground(new java.awt.Color(228, 179, 84));
        btnNuevo.setOpaque(true);
        btnNuevo.setContentAreaFilled(true);
        btnNuevo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNuevo.setForeground(new java.awt.Color(19, 19, 23));
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-plus-dark-24.png"))); // NOI18N
        btnNuevo.setText("Crear Usuario");
        btnNuevo.setBorderPainted(false);
        btnNuevo.setFocusPainted(false);
        pnlBarra.add(btnNuevo);
        btnNuevo.setBounds(880, 0, 155, 38);

        add(pnlBarra);
        pnlBarra.setBounds(30, 20, 1230, 38);

        scrollTabla.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        tblUsuarios.setBackground(new java.awt.Color(19, 19, 23));
        tblUsuarios.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblUsuarios.setForeground(new java.awt.Color(230, 230, 230));
        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id_Usuario", "Usuario", "Rol", "Estado"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblUsuarios.setGridColor(new java.awt.Color(42, 42, 49));
        tblUsuarios.setRowHeight(34);
        tblUsuarios.setSelectionBackground(new java.awt.Color(42, 34, 15));
        tblUsuarios.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblUsuarios.setShowGrid(false);
        scrollTabla.setViewportView(tblUsuarios);

        add(scrollTabla);
        scrollTabla.setBounds(30, 100, 1040, 420);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnBuscar;
    public javax.swing.JButton btnEditar;
    public javax.swing.JButton btnEliminar;
    public javax.swing.JButton btnNuevo;
    public javax.swing.JComboBox cmbRol;
    private javax.swing.JPanel pnlBarra;
    private javax.swing.JScrollPane scrollTabla;
    public javax.swing.JTable tblUsuarios;
    public javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
