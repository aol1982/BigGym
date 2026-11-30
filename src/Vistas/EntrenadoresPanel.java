package Vistas;

public class EntrenadoresPanel extends javax.swing.JPanel {

    public EntrenadoresPanel() {
        initComponents();
        EstiloCombos.aplicar(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBarra = new javax.swing.JPanel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        cmbEstado = new javax.swing.JComboBox();
        btnEliminar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        scrollTabla = new javax.swing.JScrollPane();
        tblEntrenadores = new javax.swing.JTable();

        setBackground(new java.awt.Color(12, 12, 14));
        setPreferredSize(new java.awt.Dimension(1290, 800));
        setLayout(null);

        pnlBarra.setOpaque(false);
        pnlBarra.setLayout(null);

        txtBuscar.setBackground(new java.awt.Color(19, 19, 23));
        txtBuscar.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBuscar.setForeground(new java.awt.Color(255, 255, 255));
        txtBuscar.setToolTipText("Buscar por nombre, identidad o teléfono");
        txtBuscar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        pnlBarra.add(txtBuscar);
        txtBuscar.setBounds(0, 0, 230, 38);

        btnBuscar.setBackground(new java.awt.Color(228, 179, 84));
        btnBuscar.setOpaque(true);
        btnBuscar.setContentAreaFilled(true);
        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(19, 19, 23));
        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-search-gray-24.png"))); // NOI18N
        btnBuscar.setText("Buscar");
        btnBuscar.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnBuscar.setFocusPainted(false);
        pnlBarra.add(btnBuscar);
        btnBuscar.setBounds(250, 0, 90, 38);

        cmbEstado.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstado.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Todos los estados", "Activo", "Inactivo" }));
        pnlBarra.add(cmbEstado);
        cmbEstado.setBounds(350, 0, 200, 38);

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
        btnEliminar.setBounds(570, 0, 110, 38);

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
        btnEditar.setBounds(690, 0, 110, 38);

        btnNuevo.setBackground(new java.awt.Color(228, 179, 84));
        btnNuevo.setOpaque(true);
        btnNuevo.setContentAreaFilled(true);
        btnNuevo.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNuevo.setForeground(new java.awt.Color(19, 19, 23));
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-plus-dark-24.png"))); // NOI18N
        btnNuevo.setText("Nuevo Entrenador");
        btnNuevo.setBorderPainted(false);
        btnNuevo.setFocusPainted(false);
        pnlBarra.add(btnNuevo);
        btnNuevo.setBounds(810, 0, 180, 38);

        add(pnlBarra);
        pnlBarra.setBounds(30, 20, 1230, 38);

        scrollTabla.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        tblEntrenadores.setBackground(new java.awt.Color(19, 19, 23));
        tblEntrenadores.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblEntrenadores.setForeground(new java.awt.Color(230, 230, 230));
        tblEntrenadores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre completo", "Identidad", "Teléfono", "Correo", "Especialidad", "Fecha contratación", "Estado"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblEntrenadores.setGridColor(new java.awt.Color(42, 42, 49));
        tblEntrenadores.setRowHeight(34);
        tblEntrenadores.setSelectionBackground(new java.awt.Color(42, 34, 15));
        tblEntrenadores.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblEntrenadores.setShowGrid(false);
        scrollTabla.setViewportView(tblEntrenadores);

        add(scrollTabla);
        scrollTabla.setBounds(30, 120, 990, 420);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnBuscar;
    public javax.swing.JButton btnEditar;
    public javax.swing.JButton btnEliminar;
    public javax.swing.JButton btnNuevo;
    public javax.swing.JComboBox cmbEstado;
    private javax.swing.JPanel pnlBarra;
    private javax.swing.JScrollPane scrollTabla;
    public javax.swing.JTable tblEntrenadores;
    public javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
