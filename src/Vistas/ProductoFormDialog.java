package Vistas;

public class ProductoFormDialog extends javax.swing.JDialog {

    public ProductoFormDialog(java.awt.Frame padre, boolean modal) {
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
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblCategoria = new javax.swing.JLabel();
        cmbCategoria = new javax.swing.JComboBox();
        lblProveedor = new javax.swing.JLabel();
        cmbProveedor = new javax.swing.JComboBox();
        lblPrecioCompra = new javax.swing.JLabel();
        txtPrecioCompra = new javax.swing.JTextField();
        lblPrecioVenta = new javax.swing.JLabel();
        txtPrecioVenta = new javax.swing.JTextField();
        lblExistencias = new javax.swing.JLabel();
        txtExistencias = new javax.swing.JTextField();
        lblStockMinimo = new javax.swing.JLabel();
        txtStockMinimo = new javax.swing.JTextField();
        lblStockMaximo = new javax.swing.JLabel();
        txtStockMaximo = new javax.swing.JTextField();
        lblDescripcion = new javax.swing.JLabel();
        scrollDescripcion = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        lblEstado = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nuevo Producto");
        setMaximumSize(new java.awt.Dimension(640, 760));
        setMinimumSize(new java.awt.Dimension(640, 760));
        setModal(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(12, 12, 14));
        jPanel1.setLayout(null);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Nuevo Producto");
        jPanel1.add(lblTitulo);
        lblTitulo.setBounds(30, 25, 400, 30);

        lblSubtitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtitulo.setText("Completa la información del producto");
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

        lblCategoria.setForeground(new java.awt.Color(170, 170, 176));
        lblCategoria.setText("Categoría");
        jPanel1.add(lblCategoria);
        lblCategoria.setBounds(30, 175, 270, 18);

        cmbCategoria.setBackground(new java.awt.Color(19, 19, 23));
        cmbCategoria.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbCategoria.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Suplementos", "Bebidas", "Accesorios", "Ropa deportiva" }));
        jPanel1.add(cmbCategoria);
        cmbCategoria.setBounds(30, 195, 270, 38);

        lblProveedor.setForeground(new java.awt.Color(170, 170, 176));
        lblProveedor.setText("Proveedor");
        jPanel1.add(lblProveedor);
        lblProveedor.setBounds(330, 175, 270, 18);

        cmbProveedor.setBackground(new java.awt.Color(19, 19, 23));
        cmbProveedor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbProveedor.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        jPanel1.add(cmbProveedor);
        cmbProveedor.setBounds(330, 195, 270, 38);

        lblPrecioCompra.setForeground(new java.awt.Color(170, 170, 176));
        lblPrecioCompra.setText("Precio de compra (L.)");
        jPanel1.add(lblPrecioCompra);
        lblPrecioCompra.setBounds(30, 250, 270, 18);

        txtPrecioCompra.setBackground(new java.awt.Color(19, 19, 23));
        txtPrecioCompra.setForeground(new java.awt.Color(255, 255, 255));
        txtPrecioCompra.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPrecioCompra.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtPrecioCompra.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtPrecioCompra);
        txtPrecioCompra.setBounds(30, 270, 270, 38);

        lblPrecioVenta.setForeground(new java.awt.Color(170, 170, 176));
        lblPrecioVenta.setText("Precio de venta (L.)");
        jPanel1.add(lblPrecioVenta);
        lblPrecioVenta.setBounds(330, 250, 270, 18);

        txtPrecioVenta.setEditable(false);
        txtPrecioVenta.setBackground(new java.awt.Color(19, 19, 23));
        txtPrecioVenta.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPrecioVenta.setForeground(new java.awt.Color(255, 255, 255));
        txtPrecioVenta.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtPrecioVenta.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtPrecioVenta);
        txtPrecioVenta.setBounds(330, 270, 270, 38);

        lblExistencias.setForeground(new java.awt.Color(170, 170, 176));
        lblExistencias.setText("Existencias");
        jPanel1.add(lblExistencias);
        lblExistencias.setBounds(30, 325, 170, 18);

        txtExistencias.setBackground(new java.awt.Color(19, 19, 23));
        txtExistencias.setForeground(new java.awt.Color(255, 255, 255));
        txtExistencias.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtExistencias.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtExistencias.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtExistencias);
        txtExistencias.setBounds(30, 345, 170, 38);

        lblStockMinimo.setForeground(new java.awt.Color(170, 170, 176));
        lblStockMinimo.setText("Stock mínimo");
        jPanel1.add(lblStockMinimo);
        lblStockMinimo.setBounds(215, 325, 170, 18);

        txtStockMinimo.setBackground(new java.awt.Color(19, 19, 23));
        txtStockMinimo.setForeground(new java.awt.Color(255, 255, 255));
        txtStockMinimo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStockMinimo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtStockMinimo.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtStockMinimo);
        txtStockMinimo.setBounds(215, 345, 170, 38);

        lblStockMaximo.setForeground(new java.awt.Color(170, 170, 176));
        lblStockMaximo.setText("Stock máximo");
        jPanel1.add(lblStockMaximo);
        lblStockMaximo.setBounds(400, 325, 200, 18);

        txtStockMaximo.setBackground(new java.awt.Color(19, 19, 23));
        txtStockMaximo.setForeground(new java.awt.Color(255, 255, 255));
        txtStockMaximo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStockMaximo.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        txtStockMaximo.setCaretColor(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtStockMaximo);
        txtStockMaximo.setBounds(400, 345, 200, 38);

        lblDescripcion.setForeground(new java.awt.Color(170, 170, 176));
        lblDescripcion.setText("Descripción");
        jPanel1.add(lblDescripcion);
        lblDescripcion.setBounds(30, 400, 570, 18);

        scrollDescripcion.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        txtDescripcion.setBackground(new java.awt.Color(19, 19, 23));
        txtDescripcion.setForeground(new java.awt.Color(255, 255, 255));
        txtDescripcion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setRows(2);
        txtDescripcion.setWrapStyleWord(true);
        scrollDescripcion.setViewportView(txtDescripcion);

        jPanel1.add(scrollDescripcion);
        scrollDescripcion.setBounds(30, 420, 570, 70);

        lblEstado.setForeground(new java.awt.Color(170, 170, 176));
        lblEstado.setText("Estado");
        jPanel1.add(lblEstado);
        lblEstado.setBounds(30, 510, 270, 18);

        cmbEstado.setBackground(new java.awt.Color(19, 19, 23));
        cmbEstado.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Activo", "Inactivo" }));
        jPanel1.add(cmbEstado);
        cmbEstado.setBounds(30, 530, 270, 38);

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
        btnCancelar.setBounds(330, 650, 130, 42);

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
        btnGuardar.setBounds(470, 650, 140, 42);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 760, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCancelar;
    public javax.swing.JButton btnGuardar;
    public javax.swing.JComboBox cmbCategoria;
    public javax.swing.JComboBox cmbEstado;
    public javax.swing.JComboBox cmbProveedor;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblCategoria;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblExistencias;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecioCompra;
    private javax.swing.JLabel lblPrecioVenta;
    private javax.swing.JLabel lblProveedor;
    private javax.swing.JLabel lblStockMaximo;
    private javax.swing.JLabel lblStockMinimo;
    private javax.swing.JLabel lblSubtitulo;
    public javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane scrollDescripcion;
    public javax.swing.JTextField txtCodigo;
    public javax.swing.JTextArea txtDescripcion;
    public javax.swing.JTextField txtExistencias;
    public javax.swing.JTextField txtNombre;
    public javax.swing.JTextField txtPrecioCompra;
    public javax.swing.JTextField txtPrecioVenta;
    public javax.swing.JTextField txtStockMaximo;
    public javax.swing.JTextField txtStockMinimo;
    // End of variables declaration//GEN-END:variables
}
