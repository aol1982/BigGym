package Vistas;

public class EjercicioRutinaDialog extends javax.swing.JDialog {

    public EjercicioRutinaDialog(java.awt.Frame padre, boolean modal) {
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
        cmbDia = new javax.swing.JComboBox();
        lblEntrenador = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextField();
        lblObjetivo = new javax.swing.JLabel();
        txtNombreEjercicio = new javax.swing.JTextField();
        cmbEstadoEjercicio = new javax.swing.JComboBox();
        btnNuevoEjercicio = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnGuardarEjercicio = new javax.swing.JButton();
        lblTitulo1 = new javax.swing.JLabel();
        lblCliente1 = new javax.swing.JLabel();
        txtGrupoMuscular = new javax.swing.JTextField();
        lblTitulo2 = new javax.swing.JLabel();
        cmbEjercicio = new javax.swing.JComboBox();
        lblCliente2 = new javax.swing.JLabel();
        txtSeries = new javax.swing.JTextField();
        lblCliente3 = new javax.swing.JLabel();
        txtRepeticiones = new javax.swing.JTextField();
        lblCliente4 = new javax.swing.JLabel();
        txtPeso = new javax.swing.JTextField();
        lblCliente5 = new javax.swing.JLabel();
        txtDescanso = new javax.swing.JTextField();
        lblCliente7 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblTitulo3 = new javax.swing.JLabel();
        lblSubtitulo1 = new javax.swing.JLabel();
        lblCliente8 = new javax.swing.JLabel();
        cmbEjercicio2 = new javax.swing.JComboBox();
        lblEntrenador1 = new javax.swing.JLabel();
        lblNombre1 = new javax.swing.JLabel();
        txtNombre1 = new javax.swing.JTextField();
        lblObjetivo1 = new javax.swing.JLabel();
        txtObjetivo7 = new javax.swing.JTextField();
        cmbEstado1 = new javax.swing.JComboBox();
        lblEjercicios1 = new javax.swing.JLabel();
        btnNuevoEjercicio1 = new javax.swing.JButton();
        btnQuitarEjercicio1 = new javax.swing.JButton();
        btnCancelar1 = new javax.swing.JButton();
        btnGuardar1 = new javax.swing.JButton();
        btnAgregarEjercicio2 = new javax.swing.JButton();
        lblTitulo4 = new javax.swing.JLabel();
        lblCliente9 = new javax.swing.JLabel();
        txtObjetivo8 = new javax.swing.JTextField();
        lblTitulo5 = new javax.swing.JLabel();
        cmbEjercicio3 = new javax.swing.JComboBox();
        lblCliente10 = new javax.swing.JLabel();
        txtObjetivo9 = new javax.swing.JTextField();
        lblCliente11 = new javax.swing.JLabel();
        txtObjetivo10 = new javax.swing.JTextField();
        lblCliente12 = new javax.swing.JLabel();
        txtObjetivo11 = new javax.swing.JTextField();
        lblCliente13 = new javax.swing.JLabel();
        txtObjetivo12 = new javax.swing.JTextField();
        lblCliente14 = new javax.swing.JLabel();
        txtObjetivo13 = new javax.swing.JTextField();
        lblCliente15 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblTitulo6 = new javax.swing.JLabel();
        lblSubtitulo2 = new javax.swing.JLabel();
        lblCliente16 = new javax.swing.JLabel();
        cmbEjercicio4 = new javax.swing.JComboBox();
        lblEntrenador2 = new javax.swing.JLabel();
        lblNombre2 = new javax.swing.JLabel();
        txtNombre2 = new javax.swing.JTextField();
        lblObjetivo2 = new javax.swing.JLabel();
        txtObjetivo14 = new javax.swing.JTextField();
        cmbEstado2 = new javax.swing.JComboBox();
        btnNuevoEjercicio2 = new javax.swing.JButton();
        btnQuitarEjercicio2 = new javax.swing.JButton();
        btnCancelar2 = new javax.swing.JButton();
        btnGuardar2 = new javax.swing.JButton();
        btnAgregarEjercicio3 = new javax.swing.JButton();
        lblTitulo7 = new javax.swing.JLabel();
        lblCliente17 = new javax.swing.JLabel();
        txtObjetivo15 = new javax.swing.JTextField();
        lblTitulo8 = new javax.swing.JLabel();
        cmbEjercicio5 = new javax.swing.JComboBox();
        lblCliente18 = new javax.swing.JLabel();
        txtObjetivo16 = new javax.swing.JTextField();
        lblCliente19 = new javax.swing.JLabel();
        txtObjetivo17 = new javax.swing.JTextField();
        lblCliente20 = new javax.swing.JLabel();
        txtObjetivo18 = new javax.swing.JTextField();
        lblCliente21 = new javax.swing.JLabel();
        txtObjetivo19 = new javax.swing.JTextField();
        lblCliente22 = new javax.swing.JLabel();
        txtObjetivo20 = new javax.swing.JTextField();
        lblCliente23 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        lblTitulo9 = new javax.swing.JLabel();
        lblSubtitulo3 = new javax.swing.JLabel();
        lblCliente24 = new javax.swing.JLabel();
        cmbEjercicio6 = new javax.swing.JComboBox();
        lblEntrenador3 = new javax.swing.JLabel();
        lblNombre3 = new javax.swing.JLabel();
        txtNombre3 = new javax.swing.JTextField();
        lblObjetivo3 = new javax.swing.JLabel();
        txtObjetivo21 = new javax.swing.JTextField();
        cmbEstado3 = new javax.swing.JComboBox();
        lblEjercicios2 = new javax.swing.JLabel();
        btnNuevoEjercicio3 = new javax.swing.JButton();
        btnQuitarEjercicio3 = new javax.swing.JButton();
        btnCancelar3 = new javax.swing.JButton();
        btnGuardar3 = new javax.swing.JButton();
        btnAgregarEjercicio4 = new javax.swing.JButton();
        lblTitulo10 = new javax.swing.JLabel();
        lblCliente25 = new javax.swing.JLabel();
        txtObjetivo22 = new javax.swing.JTextField();
        lblTitulo11 = new javax.swing.JLabel();
        cmbEjercicio7 = new javax.swing.JComboBox();
        lblCliente26 = new javax.swing.JLabel();
        txtObjetivo23 = new javax.swing.JTextField();
        lblCliente27 = new javax.swing.JLabel();
        txtObjetivo24 = new javax.swing.JTextField();
        lblCliente28 = new javax.swing.JLabel();
        txtObjetivo25 = new javax.swing.JTextField();
        lblCliente29 = new javax.swing.JLabel();
        txtObjetivo26 = new javax.swing.JTextField();
        lblCliente30 = new javax.swing.JLabel();
        txtObjetivo27 = new javax.swing.JTextField();
        lblCliente31 = new javax.swing.JLabel();
        txtObservaciones = new javax.swing.JTextField();
        lblCliente32 = new javax.swing.JLabel();
        btnGuardarRutina = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nueva Rutina");
        setMinimumSize(new java.awt.Dimension(700, 860));
        setModal(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Datos de la rutina ");
        jPanel1.add(lblTitulo);
        lblTitulo.setBounds(30, 420, 400, 30);

        lblSubtitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo.setText("Ejercicio existente ");
        jPanel1.add(lblSubtitulo);
        lblSubtitulo.setBounds(30, 58, 400, 18);

        lblCliente.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente.setText("Día");
        jPanel1.add(lblCliente);
        lblCliente.setBounds(30, 460, 300, 18);

        cmbDia.setBackground(new java.awt.Color(19, 19, 23));
        cmbDia.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbDia.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(cmbDia);
        cmbDia.setBounds(30, 490, 300, 38);

        lblEntrenador.setForeground(new java.awt.Color(170, 170, 176));
        lblEntrenador.setText("Grupo muscular ");
        jPanel1.add(lblEntrenador);
        lblEntrenador.setBounds(370, 190, 300, 18);

        lblNombre.setForeground(new java.awt.Color(170, 170, 176));
        lblNombre.setText("Descripción");
        jPanel1.add(lblNombre);
        lblNombre.setBounds(30, 290, 300, 18);

        txtDescripcion.setBackground(new java.awt.Color(19, 19, 23));
        txtDescripcion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDescripcion.setForeground(new java.awt.Color(255, 255, 255));
        txtDescripcion.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtDescripcion.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtDescripcion);
        txtDescripcion.setBounds(30, 310, 300, 38);

        lblObjetivo.setForeground(new java.awt.Color(170, 170, 176));
        lblObjetivo.setText("Estado");
        jPanel1.add(lblObjetivo);
        lblObjetivo.setBounds(370, 290, 300, 18);

        txtNombreEjercicio.setBackground(new java.awt.Color(19, 19, 23));
        txtNombreEjercicio.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNombreEjercicio.setForeground(new java.awt.Color(255, 255, 255));
        txtNombreEjercicio.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtNombreEjercicio.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtNombreEjercicio);
        txtNombreEjercicio.setBounds(30, 220, 300, 38);

        cmbEstadoEjercicio.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstadoEjercicio.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEstadoEjercicio.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activa", "Finalizada" }));
        jPanel1.add(cmbEstadoEjercicio);
        cmbEstadoEjercicio.setBounds(370, 310, 300, 38);

        btnNuevoEjercicio.setBackground(new java.awt.Color(228, 179, 84));
        btnNuevoEjercicio.setOpaque(true);
        btnNuevoEjercicio.setContentAreaFilled(true);
        btnNuevoEjercicio.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNuevoEjercicio.setForeground(new java.awt.Color(19, 19, 23));
        btnNuevoEjercicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-plus-gray-24.png"))); // NOI18N
        btnNuevoEjercicio.setText("Agregar ejercicio");
        btnNuevoEjercicio.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnNuevoEjercicio.setFocusPainted(false);
        btnNuevoEjercicio.setIconTextGap(8);
        jPanel1.add(btnNuevoEjercicio);
        btnNuevoEjercicio.setBounds(350, 110, 150, 34);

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
        btnCancelar.setBounds(240, 740, 130, 42);

        btnGuardarEjercicio.setBackground(new java.awt.Color(228, 179, 84));
        btnGuardarEjercicio.setOpaque(true);
        btnGuardarEjercicio.setContentAreaFilled(true);
        btnGuardarEjercicio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardarEjercicio.setForeground(new java.awt.Color(19, 19, 23));
        btnGuardarEjercicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-check-dark-24.png"))); // NOI18N
        btnGuardarEjercicio.setText("Guardar Ejercicio");
        btnGuardarEjercicio.setBorderPainted(false);
        btnGuardarEjercicio.setFocusPainted(false);
        btnGuardarEjercicio.setIconTextGap(8);
        jPanel1.add(btnGuardarEjercicio);
        btnGuardarEjercicio.setBounds(390, 360, 230, 42);

        lblTitulo1.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo1.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo1.setText("AGREGAR EJERCICIO A LA RUTINA");
        jPanel1.add(lblTitulo1);
        lblTitulo1.setBounds(30, 25, 400, 30);

        lblCliente1.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente1.setText("Nombre");
        jPanel1.add(lblCliente1);
        lblCliente1.setBounds(30, 200, 300, 18);

        txtGrupoMuscular.setBackground(new java.awt.Color(19, 19, 23));
        txtGrupoMuscular.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtGrupoMuscular.setForeground(new java.awt.Color(255, 255, 255));
        txtGrupoMuscular.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtGrupoMuscular.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtGrupoMuscular);
        txtGrupoMuscular.setBounds(370, 220, 300, 38);

        lblTitulo2.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo2.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo2.setText("NUEVO EJERCICIO");
        jPanel1.add(lblTitulo2);
        lblTitulo2.setBounds(20, 160, 400, 30);

        cmbEjercicio.setBackground(new java.awt.Color(19, 19, 23));
        cmbEjercicio.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEjercicio.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(cmbEjercicio);
        cmbEjercicio.setBounds(30, 110, 300, 38);

        lblCliente2.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente2.setText("Ejercicio");
        jPanel1.add(lblCliente2);
        lblCliente2.setBounds(30, 90, 300, 18);

        txtSeries.setBackground(new java.awt.Color(19, 19, 23));
        txtSeries.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSeries.setForeground(new java.awt.Color(255, 255, 255));
        txtSeries.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtSeries.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtSeries);
        txtSeries.setBounds(370, 490, 300, 38);

        lblCliente3.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente3.setText("Nombre");
        jPanel1.add(lblCliente3);
        lblCliente3.setBounds(370, 460, 300, 18);

        txtRepeticiones.setBackground(new java.awt.Color(19, 19, 23));
        txtRepeticiones.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtRepeticiones.setForeground(new java.awt.Color(255, 255, 255));
        txtRepeticiones.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtRepeticiones.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtRepeticiones);
        txtRepeticiones.setBounds(30, 580, 300, 38);

        lblCliente4.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente4.setText("Repeticiones");
        jPanel1.add(lblCliente4);
        lblCliente4.setBounds(30, 550, 300, 18);

        txtPeso.setBackground(new java.awt.Color(19, 19, 23));
        txtPeso.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPeso.setForeground(new java.awt.Color(255, 255, 255));
        txtPeso.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtPeso.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtPeso);
        txtPeso.setBounds(370, 580, 300, 38);

        lblCliente5.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente5.setText("Peso");
        jPanel1.add(lblCliente5);
        lblCliente5.setBounds(370, 550, 300, 18);

        txtDescanso.setBackground(new java.awt.Color(19, 19, 23));
        txtDescanso.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDescanso.setForeground(new java.awt.Color(255, 255, 255));
        txtDescanso.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtDescanso.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtDescanso);
        txtDescanso.setBounds(370, 670, 300, 38);

        lblCliente7.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente7.setText("Descanso ");
        jPanel1.add(lblCliente7);
        lblCliente7.setBounds(370, 640, 300, 18);

        jPanel2.setBackground(new java.awt.Color(12, 12, 14));
        jPanel2.setLayout(null);

        lblTitulo3.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo3.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo3.setText("Datos de la rutina ");
        jPanel2.add(lblTitulo3);
        lblTitulo3.setBounds(30, 370, 400, 30);

        lblSubtitulo1.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo1.setText("Ejercicio existente ");
        jPanel2.add(lblSubtitulo1);
        lblSubtitulo1.setBounds(30, 58, 400, 18);

        lblCliente8.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente8.setText("Día");
        jPanel2.add(lblCliente8);
        lblCliente8.setBounds(30, 410, 300, 18);

        cmbEjercicio2.setBackground(new java.awt.Color(19, 19, 23));
        cmbEjercicio2.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEjercicio2.setForeground(new java.awt.Color(255, 255, 255));
        cmbEjercicio2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel2.add(cmbEjercicio2);
        cmbEjercicio2.setBounds(30, 440, 300, 38);

        lblEntrenador1.setForeground(new java.awt.Color(170, 170, 176));
        lblEntrenador1.setText("Grupo muscular ");
        jPanel2.add(lblEntrenador1);
        lblEntrenador1.setBounds(370, 200, 300, 18);

        lblNombre1.setForeground(new java.awt.Color(170, 170, 176));
        lblNombre1.setText("Descripción");
        jPanel2.add(lblNombre1);
        lblNombre1.setBounds(40, 300, 300, 18);

        txtNombre1.setBackground(new java.awt.Color(19, 19, 23));
        txtNombre1.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNombre1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtNombre1.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel2.add(txtNombre1);
        txtNombre1.setBounds(40, 320, 300, 38);

        lblObjetivo1.setForeground(new java.awt.Color(170, 170, 176));
        lblObjetivo1.setText("Estado");
        jPanel2.add(lblObjetivo1);
        lblObjetivo1.setBounds(370, 300, 300, 18);

        txtObjetivo7.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo7.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo7.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo7.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo7.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel2.add(txtObjetivo7);
        txtObjetivo7.setBounds(30, 230, 300, 38);

        cmbEstado1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activa", "Finalizada" }));
        cmbEstado1.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstado1.setForeground(new java.awt.Color(255, 255, 255));
        cmbEstado1.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jPanel2.add(cmbEstado1);
        cmbEstado1.setBounds(370, 320, 300, 38);

        lblEjercicios1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblEjercicios1.setForeground(new java.awt.Color(255, 255, 255));
        lblEjercicios1.setText("Ejercicios de la rutina");
        jPanel2.add(lblEjercicios1);
        lblEjercicios1.setBounds(40, 710, 300, 24);

        btnNuevoEjercicio1.setBackground(new java.awt.Color(228, 179, 84));
        btnNuevoEjercicio1.setOpaque(true);
        btnNuevoEjercicio1.setContentAreaFilled(true);
        btnNuevoEjercicio1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNuevoEjercicio1.setForeground(new java.awt.Color(19, 19, 23));
        btnNuevoEjercicio1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-plus-gray-24.png"))); // NOI18N
        btnNuevoEjercicio1.setText("Agregar ejercicio");
        btnNuevoEjercicio1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnNuevoEjercicio1.setFocusPainted(false);
        btnNuevoEjercicio1.setIconTextGap(8);
        jPanel2.add(btnNuevoEjercicio1);
        btnNuevoEjercicio1.setBounds(350, 130, 150, 34);

        btnQuitarEjercicio1.setBackground(new java.awt.Color(228, 179, 84));
        btnQuitarEjercicio1.setOpaque(true);
        btnQuitarEjercicio1.setContentAreaFilled(true);
        btnQuitarEjercicio1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnQuitarEjercicio1.setForeground(new java.awt.Color(19, 19, 23));
        btnQuitarEjercicio1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-minus-red-24.png"))); // NOI18N
        btnQuitarEjercicio1.setText("Quitar");
        btnQuitarEjercicio1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(224, 108, 108), 1, true));
        btnQuitarEjercicio1.setFocusPainted(false);
        btnQuitarEjercicio1.setIconTextGap(8);
        jPanel2.add(btnQuitarEjercicio1);
        btnQuitarEjercicio1.setBounds(550, 720, 110, 34);

        btnCancelar1.setBackground(new java.awt.Color(228, 179, 84));
        btnCancelar1.setOpaque(true);
        btnCancelar1.setContentAreaFilled(true);
        btnCancelar1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCancelar1.setForeground(new java.awt.Color(19, 19, 23));
        btnCancelar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-x-gray-24.png"))); // NOI18N
        btnCancelar1.setText("Cancelar");
        btnCancelar1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnCancelar1.setFocusPainted(false);
        btnCancelar1.setIconTextGap(8);
        jPanel2.add(btnCancelar1);
        btnCancelar1.setBounds(390, 780, 130, 42);

        btnGuardar1.setBackground(new java.awt.Color(228, 179, 84));
        btnGuardar1.setOpaque(true);
        btnGuardar1.setContentAreaFilled(true);
        btnGuardar1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardar1.setForeground(new java.awt.Color(19, 19, 23));
        btnGuardar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-check-dark-24.png"))); // NOI18N
        btnGuardar1.setText("Guardar");
        btnGuardar1.setBorderPainted(false);
        btnGuardar1.setFocusPainted(false);
        btnGuardar1.setIconTextGap(8);
        jPanel2.add(btnGuardar1);
        btnGuardar1.setBounds(530, 780, 130, 42);

        btnAgregarEjercicio2.setBackground(new java.awt.Color(228, 179, 84));
        btnAgregarEjercicio2.setOpaque(true);
        btnAgregarEjercicio2.setContentAreaFilled(true);
        btnAgregarEjercicio2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAgregarEjercicio2.setForeground(new java.awt.Color(19, 19, 23));
        btnAgregarEjercicio2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-plus-gray-24.png"))); // NOI18N
        btnAgregarEjercicio2.setText("Agregar ejercicio");
        btnAgregarEjercicio2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnAgregarEjercicio2.setFocusPainted(false);
        btnAgregarEjercicio2.setIconTextGap(8);
        jPanel2.add(btnAgregarEjercicio2);
        btnAgregarEjercicio2.setBounds(390, 720, 150, 34);

        lblTitulo4.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo4.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo4.setText("AGREGAR EJERCICIO A LA RUTINA");
        jPanel2.add(lblTitulo4);
        lblTitulo4.setBounds(30, 25, 400, 30);

        lblCliente9.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente9.setText("Nombre");
        jPanel2.add(lblCliente9);
        lblCliente9.setBounds(30, 210, 300, 18);

        txtObjetivo8.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo8.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo8.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo8.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo8.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel2.add(txtObjetivo8);
        txtObjetivo8.setBounds(370, 230, 300, 38);

        lblTitulo5.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo5.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo5.setText("NUEVO EJERCICIO");
        jPanel2.add(lblTitulo5);
        lblTitulo5.setBounds(20, 170, 400, 30);

        cmbEjercicio3.setBackground(new java.awt.Color(19, 19, 23));
        cmbEjercicio3.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEjercicio3.setForeground(new java.awt.Color(255, 255, 255));
        cmbEjercicio3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel2.add(cmbEjercicio3);
        cmbEjercicio3.setBounds(30, 120, 300, 38);

        lblCliente10.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente10.setText("Ejercicio");
        jPanel2.add(lblCliente10);
        lblCliente10.setBounds(30, 100, 300, 18);

        txtObjetivo9.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo9.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo9.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo9.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo9.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel2.add(txtObjetivo9);
        txtObjetivo9.setBounds(370, 440, 300, 38);

        lblCliente11.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente11.setText("Nombre");
        jPanel2.add(lblCliente11);
        lblCliente11.setBounds(370, 410, 300, 18);

        txtObjetivo10.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo10.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo10.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo10.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo10.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel2.add(txtObjetivo10);
        txtObjetivo10.setBounds(30, 530, 300, 38);

        lblCliente12.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente12.setText("Repeticiones");
        jPanel2.add(lblCliente12);
        lblCliente12.setBounds(30, 500, 300, 18);

        txtObjetivo11.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo11.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo11.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo11.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo11.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel2.add(txtObjetivo11);
        txtObjetivo11.setBounds(370, 530, 300, 38);

        lblCliente13.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente13.setText("Peso");
        jPanel2.add(lblCliente13);
        lblCliente13.setBounds(370, 500, 300, 18);

        txtObjetivo12.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo12.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo12.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo12.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo12.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel2.add(txtObjetivo12);
        txtObjetivo12.setBounds(30, 630, 300, 38);

        lblCliente14.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente14.setText("Peso ");
        jPanel2.add(lblCliente14);
        lblCliente14.setBounds(30, 600, 300, 18);

        txtObjetivo13.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo13.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo13.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo13.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo13.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel2.add(txtObjetivo13);
        txtObjetivo13.setBounds(370, 630, 300, 38);

        lblCliente15.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente15.setText("Descanso ");
        jPanel2.add(lblCliente15);
        lblCliente15.setBounds(370, 600, 300, 18);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 0, 0);

        jPanel3.setBackground(new java.awt.Color(12, 12, 14));
        jPanel3.setLayout(null);

        lblTitulo6.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo6.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo6.setText("Datos de la rutina ");
        jPanel3.add(lblTitulo6);
        lblTitulo6.setBounds(30, 370, 400, 30);

        lblSubtitulo2.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo2.setText("Ejercicio existente ");
        jPanel3.add(lblSubtitulo2);
        lblSubtitulo2.setBounds(30, 58, 400, 18);

        lblCliente16.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente16.setText("Día");
        jPanel3.add(lblCliente16);
        lblCliente16.setBounds(30, 410, 300, 18);

        cmbEjercicio4.setBackground(new java.awt.Color(19, 19, 23));
        cmbEjercicio4.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEjercicio4.setForeground(new java.awt.Color(255, 255, 255));
        cmbEjercicio4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel3.add(cmbEjercicio4);
        cmbEjercicio4.setBounds(30, 440, 300, 38);

        lblEntrenador2.setForeground(new java.awt.Color(170, 170, 176));
        lblEntrenador2.setText("Grupo muscular ");
        jPanel3.add(lblEntrenador2);
        lblEntrenador2.setBounds(370, 200, 300, 18);

        lblNombre2.setForeground(new java.awt.Color(170, 170, 176));
        lblNombre2.setText("Descripción");
        jPanel3.add(lblNombre2);
        lblNombre2.setBounds(40, 300, 300, 18);

        txtNombre2.setBackground(new java.awt.Color(19, 19, 23));
        txtNombre2.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre2.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNombre2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtNombre2.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel3.add(txtNombre2);
        txtNombre2.setBounds(40, 320, 300, 38);

        lblObjetivo2.setForeground(new java.awt.Color(170, 170, 176));
        lblObjetivo2.setText("Estado");
        jPanel3.add(lblObjetivo2);
        lblObjetivo2.setBounds(370, 300, 300, 18);

        txtObjetivo14.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo14.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo14.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo14.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo14.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel3.add(txtObjetivo14);
        txtObjetivo14.setBounds(30, 230, 300, 38);

        cmbEstado2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activa", "Finalizada" }));
        cmbEstado2.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstado2.setForeground(new java.awt.Color(255, 255, 255));
        cmbEstado2.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jPanel3.add(cmbEstado2);
        cmbEstado2.setBounds(370, 320, 300, 38);

        btnNuevoEjercicio2.setBackground(new java.awt.Color(228, 179, 84));
        btnNuevoEjercicio2.setOpaque(true);
        btnNuevoEjercicio2.setContentAreaFilled(true);
        btnNuevoEjercicio2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNuevoEjercicio2.setForeground(new java.awt.Color(19, 19, 23));
        btnNuevoEjercicio2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-plus-gray-24.png"))); // NOI18N
        btnNuevoEjercicio2.setText("Agregar ejercicio");
        btnNuevoEjercicio2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnNuevoEjercicio2.setFocusPainted(false);
        btnNuevoEjercicio2.setIconTextGap(8);
        jPanel3.add(btnNuevoEjercicio2);
        btnNuevoEjercicio2.setBounds(350, 130, 150, 34);

        btnQuitarEjercicio2.setBackground(new java.awt.Color(228, 179, 84));
        btnQuitarEjercicio2.setOpaque(true);
        btnQuitarEjercicio2.setContentAreaFilled(true);
        btnQuitarEjercicio2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnQuitarEjercicio2.setForeground(new java.awt.Color(19, 19, 23));
        btnQuitarEjercicio2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-minus-red-24.png"))); // NOI18N
        btnQuitarEjercicio2.setText("Quitar");
        btnQuitarEjercicio2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(224, 108, 108), 1, true));
        btnQuitarEjercicio2.setFocusPainted(false);
        btnQuitarEjercicio2.setIconTextGap(8);
        jPanel3.add(btnQuitarEjercicio2);
        btnQuitarEjercicio2.setBounds(550, 720, 110, 34);

        btnCancelar2.setBackground(new java.awt.Color(228, 179, 84));
        btnCancelar2.setOpaque(true);
        btnCancelar2.setContentAreaFilled(true);
        btnCancelar2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCancelar2.setForeground(new java.awt.Color(19, 19, 23));
        btnCancelar2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-x-gray-24.png"))); // NOI18N
        btnCancelar2.setText("Cancelar");
        btnCancelar2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnCancelar2.setFocusPainted(false);
        btnCancelar2.setIconTextGap(8);
        jPanel3.add(btnCancelar2);
        btnCancelar2.setBounds(390, 780, 130, 42);

        btnGuardar2.setBackground(new java.awt.Color(228, 179, 84));
        btnGuardar2.setOpaque(true);
        btnGuardar2.setContentAreaFilled(true);
        btnGuardar2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardar2.setForeground(new java.awt.Color(19, 19, 23));
        btnGuardar2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-check-dark-24.png"))); // NOI18N
        btnGuardar2.setText("Guardar");
        btnGuardar2.setBorderPainted(false);
        btnGuardar2.setFocusPainted(false);
        btnGuardar2.setIconTextGap(8);
        jPanel3.add(btnGuardar2);
        btnGuardar2.setBounds(530, 780, 130, 42);

        btnAgregarEjercicio3.setBackground(new java.awt.Color(228, 179, 84));
        btnAgregarEjercicio3.setOpaque(true);
        btnAgregarEjercicio3.setContentAreaFilled(true);
        btnAgregarEjercicio3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAgregarEjercicio3.setForeground(new java.awt.Color(19, 19, 23));
        btnAgregarEjercicio3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-plus-gray-24.png"))); // NOI18N
        btnAgregarEjercicio3.setText("Agregar ejercicio");
        btnAgregarEjercicio3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnAgregarEjercicio3.setFocusPainted(false);
        btnAgregarEjercicio3.setIconTextGap(8);
        jPanel3.add(btnAgregarEjercicio3);
        btnAgregarEjercicio3.setBounds(390, 720, 150, 34);

        lblTitulo7.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo7.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo7.setText("AGREGAR EJERCICIO A LA RUTINA");
        jPanel3.add(lblTitulo7);
        lblTitulo7.setBounds(30, 25, 400, 30);

        lblCliente17.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente17.setText("Nombre");
        jPanel3.add(lblCliente17);
        lblCliente17.setBounds(30, 210, 300, 18);

        txtObjetivo15.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo15.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo15.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo15.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo15.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel3.add(txtObjetivo15);
        txtObjetivo15.setBounds(370, 230, 300, 38);

        lblTitulo8.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo8.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo8.setText("NUEVO EJERCICIO");
        jPanel3.add(lblTitulo8);
        lblTitulo8.setBounds(20, 170, 400, 30);

        cmbEjercicio5.setBackground(new java.awt.Color(19, 19, 23));
        cmbEjercicio5.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEjercicio5.setForeground(new java.awt.Color(255, 255, 255));
        cmbEjercicio5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel3.add(cmbEjercicio5);
        cmbEjercicio5.setBounds(30, 120, 300, 38);

        lblCliente18.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente18.setText("Ejercicio");
        jPanel3.add(lblCliente18);
        lblCliente18.setBounds(30, 100, 300, 18);

        txtObjetivo16.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo16.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo16.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo16.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo16.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel3.add(txtObjetivo16);
        txtObjetivo16.setBounds(370, 440, 300, 38);

        lblCliente19.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente19.setText("Nombre");
        jPanel3.add(lblCliente19);
        lblCliente19.setBounds(370, 410, 300, 18);

        txtObjetivo17.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo17.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo17.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo17.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo17.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel3.add(txtObjetivo17);
        txtObjetivo17.setBounds(30, 530, 300, 38);

        lblCliente20.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente20.setText("Repeticiones");
        jPanel3.add(lblCliente20);
        lblCliente20.setBounds(30, 500, 300, 18);

        txtObjetivo18.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo18.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo18.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo18.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo18.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel3.add(txtObjetivo18);
        txtObjetivo18.setBounds(370, 530, 300, 38);

        lblCliente21.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente21.setText("Peso");
        jPanel3.add(lblCliente21);
        lblCliente21.setBounds(370, 500, 300, 18);

        txtObjetivo19.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo19.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo19.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo19.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo19.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel3.add(txtObjetivo19);
        txtObjetivo19.setBounds(30, 630, 300, 38);

        lblCliente22.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente22.setText("Peso ");
        jPanel3.add(lblCliente22);
        lblCliente22.setBounds(30, 600, 300, 18);

        txtObjetivo20.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo20.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo20.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo20.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo20.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel3.add(txtObjetivo20);
        txtObjetivo20.setBounds(370, 630, 300, 38);

        lblCliente23.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente23.setText("Descanso ");
        jPanel3.add(lblCliente23);
        lblCliente23.setBounds(370, 600, 300, 18);

        jPanel4.setBackground(new java.awt.Color(12, 12, 14));
        jPanel4.setLayout(null);

        lblTitulo9.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo9.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo9.setText("Datos de la rutina ");
        jPanel4.add(lblTitulo9);
        lblTitulo9.setBounds(30, 370, 400, 30);

        lblSubtitulo3.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo3.setText("Ejercicio existente ");
        jPanel4.add(lblSubtitulo3);
        lblSubtitulo3.setBounds(30, 58, 400, 18);

        lblCliente24.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente24.setText("Día");
        jPanel4.add(lblCliente24);
        lblCliente24.setBounds(30, 410, 300, 18);

        cmbEjercicio6.setBackground(new java.awt.Color(19, 19, 23));
        cmbEjercicio6.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEjercicio6.setForeground(new java.awt.Color(255, 255, 255));
        cmbEjercicio6.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel4.add(cmbEjercicio6);
        cmbEjercicio6.setBounds(30, 440, 300, 38);

        lblEntrenador3.setForeground(new java.awt.Color(170, 170, 176));
        lblEntrenador3.setText("Grupo muscular ");
        jPanel4.add(lblEntrenador3);
        lblEntrenador3.setBounds(370, 200, 300, 18);

        lblNombre3.setForeground(new java.awt.Color(170, 170, 176));
        lblNombre3.setText("Descripción");
        jPanel4.add(lblNombre3);
        lblNombre3.setBounds(40, 300, 300, 18);

        txtNombre3.setBackground(new java.awt.Color(19, 19, 23));
        txtNombre3.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre3.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNombre3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtNombre3.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel4.add(txtNombre3);
        txtNombre3.setBounds(40, 320, 300, 38);

        lblObjetivo3.setForeground(new java.awt.Color(170, 170, 176));
        lblObjetivo3.setText("Estado");
        jPanel4.add(lblObjetivo3);
        lblObjetivo3.setBounds(370, 300, 300, 18);

        txtObjetivo21.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo21.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo21.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo21.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo21.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel4.add(txtObjetivo21);
        txtObjetivo21.setBounds(30, 230, 300, 38);

        cmbEstado3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activa", "Finalizada" }));
        cmbEstado3.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstado3.setForeground(new java.awt.Color(255, 255, 255));
        cmbEstado3.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jPanel4.add(cmbEstado3);
        cmbEstado3.setBounds(370, 320, 300, 38);

        lblEjercicios2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblEjercicios2.setForeground(new java.awt.Color(255, 255, 255));
        lblEjercicios2.setText("Ejercicios de la rutina");
        jPanel4.add(lblEjercicios2);
        lblEjercicios2.setBounds(40, 710, 300, 24);

        btnNuevoEjercicio3.setBackground(new java.awt.Color(228, 179, 84));
        btnNuevoEjercicio3.setOpaque(true);
        btnNuevoEjercicio3.setContentAreaFilled(true);
        btnNuevoEjercicio3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNuevoEjercicio3.setForeground(new java.awt.Color(19, 19, 23));
        btnNuevoEjercicio3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-plus-gray-24.png"))); // NOI18N
        btnNuevoEjercicio3.setText("Agregar ejercicio");
        btnNuevoEjercicio3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnNuevoEjercicio3.setFocusPainted(false);
        btnNuevoEjercicio3.setIconTextGap(8);
        jPanel4.add(btnNuevoEjercicio3);
        btnNuevoEjercicio3.setBounds(350, 130, 150, 34);

        btnQuitarEjercicio3.setBackground(new java.awt.Color(228, 179, 84));
        btnQuitarEjercicio3.setOpaque(true);
        btnQuitarEjercicio3.setContentAreaFilled(true);
        btnQuitarEjercicio3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnQuitarEjercicio3.setForeground(new java.awt.Color(19, 19, 23));
        btnQuitarEjercicio3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-minus-red-24.png"))); // NOI18N
        btnQuitarEjercicio3.setText("Quitar");
        btnQuitarEjercicio3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(224, 108, 108), 1, true));
        btnQuitarEjercicio3.setFocusPainted(false);
        btnQuitarEjercicio3.setIconTextGap(8);
        jPanel4.add(btnQuitarEjercicio3);
        btnQuitarEjercicio3.setBounds(550, 720, 110, 34);

        btnCancelar3.setBackground(new java.awt.Color(228, 179, 84));
        btnCancelar3.setOpaque(true);
        btnCancelar3.setContentAreaFilled(true);
        btnCancelar3.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCancelar3.setForeground(new java.awt.Color(19, 19, 23));
        btnCancelar3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-x-gray-24.png"))); // NOI18N
        btnCancelar3.setText("Cancelar");
        btnCancelar3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnCancelar3.setFocusPainted(false);
        btnCancelar3.setIconTextGap(8);
        jPanel4.add(btnCancelar3);
        btnCancelar3.setBounds(390, 780, 130, 42);

        btnGuardar3.setBackground(new java.awt.Color(228, 179, 84));
        btnGuardar3.setOpaque(true);
        btnGuardar3.setContentAreaFilled(true);
        btnGuardar3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardar3.setForeground(new java.awt.Color(19, 19, 23));
        btnGuardar3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-check-dark-24.png"))); // NOI18N
        btnGuardar3.setText("Guardar");
        btnGuardar3.setBorderPainted(false);
        btnGuardar3.setFocusPainted(false);
        btnGuardar3.setIconTextGap(8);
        jPanel4.add(btnGuardar3);
        btnGuardar3.setBounds(530, 780, 130, 42);

        btnAgregarEjercicio4.setBackground(new java.awt.Color(228, 179, 84));
        btnAgregarEjercicio4.setOpaque(true);
        btnAgregarEjercicio4.setContentAreaFilled(true);
        btnAgregarEjercicio4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAgregarEjercicio4.setForeground(new java.awt.Color(19, 19, 23));
        btnAgregarEjercicio4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-plus-gray-24.png"))); // NOI18N
        btnAgregarEjercicio4.setText("Agregar ejercicio");
        btnAgregarEjercicio4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnAgregarEjercicio4.setFocusPainted(false);
        btnAgregarEjercicio4.setIconTextGap(8);
        jPanel4.add(btnAgregarEjercicio4);
        btnAgregarEjercicio4.setBounds(390, 720, 150, 34);

        lblTitulo10.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo10.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo10.setText("AGREGAR EJERCICIO A LA RUTINA");
        jPanel4.add(lblTitulo10);
        lblTitulo10.setBounds(30, 25, 400, 30);

        lblCliente25.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente25.setText("Nombre");
        jPanel4.add(lblCliente25);
        lblCliente25.setBounds(30, 210, 300, 18);

        txtObjetivo22.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo22.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo22.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo22.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo22.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel4.add(txtObjetivo22);
        txtObjetivo22.setBounds(370, 230, 300, 38);

        lblTitulo11.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo11.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo11.setText("NUEVO EJERCICIO");
        jPanel4.add(lblTitulo11);
        lblTitulo11.setBounds(20, 170, 400, 30);

        cmbEjercicio7.setBackground(new java.awt.Color(19, 19, 23));
        cmbEjercicio7.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEjercicio7.setForeground(new java.awt.Color(255, 255, 255));
        cmbEjercicio7.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel4.add(cmbEjercicio7);
        cmbEjercicio7.setBounds(30, 120, 300, 38);

        lblCliente26.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente26.setText("Ejercicio");
        jPanel4.add(lblCliente26);
        lblCliente26.setBounds(30, 100, 300, 18);

        txtObjetivo23.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo23.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo23.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo23.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo23.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel4.add(txtObjetivo23);
        txtObjetivo23.setBounds(370, 440, 300, 38);

        lblCliente27.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente27.setText("Nombre");
        jPanel4.add(lblCliente27);
        lblCliente27.setBounds(370, 410, 300, 18);

        txtObjetivo24.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo24.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo24.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo24.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo24.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel4.add(txtObjetivo24);
        txtObjetivo24.setBounds(30, 530, 300, 38);

        lblCliente28.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente28.setText("Repeticiones");
        jPanel4.add(lblCliente28);
        lblCliente28.setBounds(30, 500, 300, 18);

        txtObjetivo25.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo25.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo25.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo25.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo25.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel4.add(txtObjetivo25);
        txtObjetivo25.setBounds(370, 530, 300, 38);

        lblCliente29.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente29.setText("Peso");
        jPanel4.add(lblCliente29);
        lblCliente29.setBounds(370, 500, 300, 18);

        txtObjetivo26.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo26.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo26.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo26.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo26.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel4.add(txtObjetivo26);
        txtObjetivo26.setBounds(30, 630, 300, 38);

        lblCliente30.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente30.setText("Peso ");
        jPanel4.add(lblCliente30);
        lblCliente30.setBounds(30, 600, 300, 18);

        txtObjetivo27.setBackground(new java.awt.Color(19, 19, 23));
        txtObjetivo27.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo27.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObjetivo27.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObjetivo27.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel4.add(txtObjetivo27);
        txtObjetivo27.setBounds(370, 630, 300, 38);

        lblCliente31.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente31.setText("Descanso ");
        jPanel4.add(lblCliente31);
        lblCliente31.setBounds(370, 600, 300, 18);

        jPanel3.add(jPanel4);
        jPanel4.setBounds(0, 0, 0, 0);

        jPanel1.add(jPanel3);
        jPanel3.setBounds(0, 0, 0, 0);

        txtObservaciones.setBackground(new java.awt.Color(19, 19, 23));
        txtObservaciones.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtObservaciones.setForeground(new java.awt.Color(255, 255, 255));
        txtObservaciones.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtObservaciones.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtObservaciones);
        txtObservaciones.setBounds(40, 670, 300, 38);

        lblCliente32.setForeground(new java.awt.Color(170, 170, 176));
        lblCliente32.setText("Observaciones");
        jPanel1.add(lblCliente32);
        lblCliente32.setBounds(40, 640, 300, 18);

        btnGuardarRutina.setBackground(new java.awt.Color(228, 179, 84));
        btnGuardarRutina.setOpaque(true);
        btnGuardarRutina.setContentAreaFilled(true);
        btnGuardarRutina.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardarRutina.setForeground(new java.awt.Color(19, 19, 23));
        btnGuardarRutina.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-check-dark-24.png"))); // NOI18N
        btnGuardarRutina.setText("Agregar a rutina");
        btnGuardarRutina.setBorderPainted(false);
        btnGuardarRutina.setFocusPainted(false);
        btnGuardarRutina.setIconTextGap(8);
        jPanel1.add(btnGuardarRutina);
        btnGuardarRutina.setBounds(420, 740, 230, 42);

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
    public javax.swing.JButton btnAgregarEjercicio2;
    public javax.swing.JButton btnAgregarEjercicio3;
    public javax.swing.JButton btnAgregarEjercicio4;
    public javax.swing.JButton btnCancelar;
    public javax.swing.JButton btnCancelar1;
    public javax.swing.JButton btnCancelar2;
    public javax.swing.JButton btnCancelar3;
    public javax.swing.JButton btnGuardar1;
    public javax.swing.JButton btnGuardar2;
    public javax.swing.JButton btnGuardar3;
    public javax.swing.JButton btnGuardarEjercicio;
    public javax.swing.JButton btnGuardarRutina;
    public javax.swing.JButton btnNuevoEjercicio;
    public javax.swing.JButton btnNuevoEjercicio1;
    public javax.swing.JButton btnNuevoEjercicio2;
    public javax.swing.JButton btnNuevoEjercicio3;
    public javax.swing.JButton btnQuitarEjercicio1;
    public javax.swing.JButton btnQuitarEjercicio2;
    public javax.swing.JButton btnQuitarEjercicio3;
    public javax.swing.JComboBox cmbDia;
    public javax.swing.JComboBox cmbEjercicio;
    public javax.swing.JComboBox cmbEjercicio2;
    public javax.swing.JComboBox cmbEjercicio3;
    public javax.swing.JComboBox cmbEjercicio4;
    public javax.swing.JComboBox cmbEjercicio5;
    public javax.swing.JComboBox cmbEjercicio6;
    public javax.swing.JComboBox cmbEjercicio7;
    public javax.swing.JComboBox cmbEstado1;
    public javax.swing.JComboBox cmbEstado2;
    public javax.swing.JComboBox cmbEstado3;
    public javax.swing.JComboBox cmbEstadoEjercicio;
    public javax.swing.JPanel jPanel1;
    public javax.swing.JPanel jPanel2;
    public javax.swing.JPanel jPanel3;
    public javax.swing.JPanel jPanel4;
    public javax.swing.JLabel lblCliente;
    public javax.swing.JLabel lblCliente1;
    public javax.swing.JLabel lblCliente10;
    public javax.swing.JLabel lblCliente11;
    public javax.swing.JLabel lblCliente12;
    public javax.swing.JLabel lblCliente13;
    public javax.swing.JLabel lblCliente14;
    public javax.swing.JLabel lblCliente15;
    public javax.swing.JLabel lblCliente16;
    public javax.swing.JLabel lblCliente17;
    public javax.swing.JLabel lblCliente18;
    public javax.swing.JLabel lblCliente19;
    public javax.swing.JLabel lblCliente2;
    public javax.swing.JLabel lblCliente20;
    public javax.swing.JLabel lblCliente21;
    public javax.swing.JLabel lblCliente22;
    public javax.swing.JLabel lblCliente23;
    public javax.swing.JLabel lblCliente24;
    public javax.swing.JLabel lblCliente25;
    public javax.swing.JLabel lblCliente26;
    public javax.swing.JLabel lblCliente27;
    public javax.swing.JLabel lblCliente28;
    public javax.swing.JLabel lblCliente29;
    public javax.swing.JLabel lblCliente3;
    public javax.swing.JLabel lblCliente30;
    public javax.swing.JLabel lblCliente31;
    public javax.swing.JLabel lblCliente32;
    public javax.swing.JLabel lblCliente4;
    public javax.swing.JLabel lblCliente5;
    public javax.swing.JLabel lblCliente7;
    public javax.swing.JLabel lblCliente8;
    public javax.swing.JLabel lblCliente9;
    private javax.swing.JLabel lblEjercicios1;
    private javax.swing.JLabel lblEjercicios2;
    public javax.swing.JLabel lblEntrenador;
    public javax.swing.JLabel lblEntrenador1;
    public javax.swing.JLabel lblEntrenador2;
    public javax.swing.JLabel lblEntrenador3;
    public javax.swing.JLabel lblNombre;
    public javax.swing.JLabel lblNombre1;
    public javax.swing.JLabel lblNombre2;
    public javax.swing.JLabel lblNombre3;
    public javax.swing.JLabel lblObjetivo;
    public javax.swing.JLabel lblObjetivo1;
    public javax.swing.JLabel lblObjetivo2;
    public javax.swing.JLabel lblObjetivo3;
    public javax.swing.JLabel lblSubtitulo;
    public javax.swing.JLabel lblSubtitulo1;
    public javax.swing.JLabel lblSubtitulo2;
    public javax.swing.JLabel lblSubtitulo3;
    public javax.swing.JLabel lblTitulo;
    public javax.swing.JLabel lblTitulo1;
    public javax.swing.JLabel lblTitulo10;
    public javax.swing.JLabel lblTitulo11;
    public javax.swing.JLabel lblTitulo2;
    public javax.swing.JLabel lblTitulo3;
    public javax.swing.JLabel lblTitulo4;
    public javax.swing.JLabel lblTitulo5;
    public javax.swing.JLabel lblTitulo6;
    public javax.swing.JLabel lblTitulo7;
    public javax.swing.JLabel lblTitulo8;
    public javax.swing.JLabel lblTitulo9;
    public javax.swing.JTextField txtDescanso;
    public javax.swing.JTextField txtDescripcion;
    public javax.swing.JTextField txtGrupoMuscular;
    public javax.swing.JTextField txtNombre1;
    public javax.swing.JTextField txtNombre2;
    public javax.swing.JTextField txtNombre3;
    public javax.swing.JTextField txtNombreEjercicio;
    public javax.swing.JTextField txtObjetivo10;
    public javax.swing.JTextField txtObjetivo11;
    public javax.swing.JTextField txtObjetivo12;
    public javax.swing.JTextField txtObjetivo13;
    public javax.swing.JTextField txtObjetivo14;
    public javax.swing.JTextField txtObjetivo15;
    public javax.swing.JTextField txtObjetivo16;
    public javax.swing.JTextField txtObjetivo17;
    public javax.swing.JTextField txtObjetivo18;
    public javax.swing.JTextField txtObjetivo19;
    public javax.swing.JTextField txtObjetivo20;
    public javax.swing.JTextField txtObjetivo21;
    public javax.swing.JTextField txtObjetivo22;
    public javax.swing.JTextField txtObjetivo23;
    public javax.swing.JTextField txtObjetivo24;
    public javax.swing.JTextField txtObjetivo25;
    public javax.swing.JTextField txtObjetivo26;
    public javax.swing.JTextField txtObjetivo27;
    public javax.swing.JTextField txtObjetivo7;
    public javax.swing.JTextField txtObjetivo8;
    public javax.swing.JTextField txtObjetivo9;
    public javax.swing.JTextField txtObservaciones;
    public javax.swing.JTextField txtPeso;
    public javax.swing.JTextField txtRepeticiones;
    public javax.swing.JTextField txtSeries;
    // End of variables declaration//GEN-END:variables
}
