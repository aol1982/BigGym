package Vistas;

public class RutinaFormDialog extends javax.swing.JDialog {

    public RutinaFormDialog(java.awt.Frame padre, boolean modal) {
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
        lblEntrenador = new javax.swing.JLabel();
        cmbEntrenador = new javax.swing.JComboBox();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblObjetivo = new javax.swing.JLabel();
        txtObjetivo = new javax.swing.JTextField();
        lblDiasEntrenamiento = new javax.swing.JLabel();
        txtDiasEntrenamiento = new javax.swing.JTextField();
        lblFechaCreacion = new javax.swing.JLabel();
        txtFechaCreacion = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox();
        lblObservaciones = new javax.swing.JLabel();
        scrollObservaciones = new javax.swing.JScrollPane();
        txtObservaciones = new javax.swing.JTextArea();
        lblEjercicios = new javax.swing.JLabel();
        btnAgregarEjercicio = new javax.swing.JButton();
        btnQuitarEjercicio = new javax.swing.JButton();
        scrollEjercicios = new javax.swing.JScrollPane();
        tblEjercicios = new javax.swing.JTable();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nueva Rutina");
        setMaximumSize(new java.awt.Dimension(700, 860));
        setMinimumSize(new java.awt.Dimension(700, 860));
        setModal(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Nueva Rutina");
        jPanel1.add(lblTitulo);
        lblTitulo.setBounds(30, 25, 400, 30);

        lblSubtitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo.setText("Arma la rutina del cliente");
        jPanel1.add(lblSubtitulo);
        lblSubtitulo.setBounds(30, 58, 400, 18);

        lblCliente.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente.setText("Cliente");
        jPanel1.add(lblCliente);
        lblCliente.setBounds(30, 100, 300, 18);

        cmbCliente.setBackground(new java.awt.Color(19, 19, 23));
        cmbCliente.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(cmbCliente);
        cmbCliente.setBounds(30, 120, 300, 38);

        lblEntrenador.setForeground(new java.awt.Color(170, 170, 176));
        lblEntrenador.setText("Entrenador");
        jPanel1.add(lblEntrenador);
        lblEntrenador.setBounds(360, 100, 300, 18);

        cmbEntrenador.setBackground(new java.awt.Color(19, 19, 23));
        cmbEntrenador.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEntrenador.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(cmbEntrenador);
        cmbEntrenador.setBounds(360, 120, 300, 38);

        lblNombre.setForeground(new java.awt.Color(170, 170, 176));
        lblNombre.setText("Nombre de la rutina");
        jPanel1.add(lblNombre);
        lblNombre.setBounds(30, 175, 300, 18);

        txtNombre.setBackground(new java.awt.Color(19, 19, 23));
        txtNombre.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNombre.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtNombre.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtNombre);
        txtNombre.setBounds(30, 195, 300, 38);

        lblObjetivo.setForeground(new java.awt.Color(170, 170, 176));
        lblObjetivo.setText("Objetivo");
        jPanel1.add(lblObjetivo);
        lblObjetivo.setBounds(360, 175, 300, 18);

        txtObjetivo.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtObjetivo);
        txtObjetivo.setBounds(360, 195, 300, 38);

        lblDiasEntrenamiento.setForeground(new java.awt.Color(170, 170, 176));
        lblDiasEntrenamiento.setText("Días de entrenamiento");
        jPanel1.add(lblDiasEntrenamiento);
        lblDiasEntrenamiento.setBounds(30, 250, 300, 18);

        txtDiasEntrenamiento.setBackground(new java.awt.Color(19, 19, 23));
        txtDiasEntrenamiento.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDiasEntrenamiento.setForeground(new java.awt.Color(255, 255, 255));
        txtDiasEntrenamiento.setToolTipText("Ej. Lunes, Miércoles, Viernes");
        txtDiasEntrenamiento.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtDiasEntrenamiento.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtDiasEntrenamiento);
        txtDiasEntrenamiento.setBounds(30, 270, 300, 38);

        lblFechaCreacion.setForeground(new java.awt.Color(170, 170, 176));
        lblFechaCreacion.setText("Fecha de creación (dd/mm/aaaa)");
        jPanel1.add(lblFechaCreacion);
        lblFechaCreacion.setBounds(360, 250, 300, 18);

        txtFechaCreacion.setBackground(new java.awt.Color(19, 19, 23));
        txtFechaCreacion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtFechaCreacion.setForeground(new java.awt.Color(255, 255, 255));
        txtFechaCreacion.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtFechaCreacion.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtFechaCreacion);
        txtFechaCreacion.setBounds(360, 270, 300, 38);

        lblEstado.setForeground(new java.awt.Color(170, 170, 176));
        lblEstado.setText("Estado");
        jPanel1.add(lblEstado);
        lblEstado.setBounds(30, 325, 300, 18);

        cmbEstado.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstado.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activa", "Finalizada" }));
        jPanel1.add(cmbEstado);
        cmbEstado.setBounds(30, 345, 300, 38);

        lblObservaciones.setForeground(new java.awt.Color(170, 170, 176));
        lblObservaciones.setText("Observaciones del entrenador");
        jPanel1.add(lblObservaciones);
        lblObservaciones.setBounds(360, 325, 300, 18);

        scrollObservaciones.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        txtObservaciones.setBackground(new java.awt.Color(19, 19, 23));
        txtObservaciones.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObservaciones.setForeground(new java.awt.Color(255, 255, 255));
        txtObservaciones.setLineWrap(true);
        txtObservaciones.setRows(2);
        txtObservaciones.setWrapStyleWord(true);
        scrollObservaciones.setViewportView(txtObservaciones);

        jPanel1.add(scrollObservaciones);
        scrollObservaciones.setBounds(360, 345, 300, 38);

        lblEjercicios.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblEjercicios.setForeground(new java.awt.Color(255, 255, 255));
        lblEjercicios.setText("Ejercicios de la rutina");
        jPanel1.add(lblEjercicios);
        lblEjercicios.setBounds(30, 410, 300, 24);

        btnAgregarEjercicio.setBackground(new java.awt.Color(228, 179, 84));
        btnAgregarEjercicio.setOpaque(true);
        btnAgregarEjercicio.setContentAreaFilled(true);
        btnAgregarEjercicio.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAgregarEjercicio.setForeground(new java.awt.Color(19, 19, 23));
        btnAgregarEjercicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-plus-gray-24.png"))); // NOI18N
        btnAgregarEjercicio.setText("Agregar ejercicio");
        btnAgregarEjercicio.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnAgregarEjercicio.setFocusPainted(false);
        btnAgregarEjercicio.setIconTextGap(8);
        jPanel1.add(btnAgregarEjercicio);
        btnAgregarEjercicio.setBounds(390, 405, 150, 34);

        btnQuitarEjercicio.setBackground(new java.awt.Color(228, 179, 84));
        btnQuitarEjercicio.setOpaque(true);
        btnQuitarEjercicio.setContentAreaFilled(true);
        btnQuitarEjercicio.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnQuitarEjercicio.setForeground(new java.awt.Color(19, 19, 23));
        btnQuitarEjercicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-minus-red-24.png"))); // NOI18N
        btnQuitarEjercicio.setText("Quitar");
        btnQuitarEjercicio.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(224, 108, 108), 1, true));
        btnQuitarEjercicio.setFocusPainted(false);
        btnQuitarEjercicio.setIconTextGap(8);
        jPanel1.add(btnQuitarEjercicio);
        btnQuitarEjercicio.setBounds(550, 405, 110, 34);

        scrollEjercicios.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        tblEjercicios.setBackground(new java.awt.Color(19, 19, 23));
        tblEjercicios.setForeground(new java.awt.Color(230, 230, 230));
        tblEjercicios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Ejercicio", "Día", "Series", "Repeticiones", "Peso (kg)", "Descanso (seg)"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tblEjercicios.setGridColor(new java.awt.Color(42, 42, 49));
        tblEjercicios.setRowHeight(30);
        tblEjercicios.setSelectionBackground(new java.awt.Color(42, 34, 15));
        tblEjercicios.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblEjercicios.setShowGrid(false);
        scrollEjercicios.setViewportView(tblEjercicios);

        jPanel1.add(scrollEjercicios);
        scrollEjercicios.setBounds(30, 450, 630, 230);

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
        btnCancelar.setBounds(390, 720, 130, 42);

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
        btnGuardar.setBounds(530, 720, 130, 42);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 860, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnAgregarEjercicio;
    public javax.swing.JButton btnCancelar;
    public javax.swing.JButton btnGuardar;
    public javax.swing.JButton btnQuitarEjercicio;
    public javax.swing.JComboBox cmbCliente;
    public javax.swing.JComboBox cmbEntrenador;
    public javax.swing.JComboBox cmbEstado;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblDiasEntrenamiento;
    private javax.swing.JLabel lblEjercicios;
    private javax.swing.JLabel lblEntrenador;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFechaCreacion;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblObjetivo;
    private javax.swing.JLabel lblObservaciones;
    public javax.swing.JLabel lblSubtitulo;
    public javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane scrollEjercicios;
    private javax.swing.JScrollPane scrollObservaciones;
    public javax.swing.JTable tblEjercicios;
    public javax.swing.JTextField txtDiasEntrenamiento;
    public javax.swing.JTextField txtFechaCreacion;
    public javax.swing.JTextField txtNombre;
    public javax.swing.JTextField txtObjetivo;
    public javax.swing.JTextArea txtObservaciones;
    // End of variables declaration//GEN-END:variables
}
