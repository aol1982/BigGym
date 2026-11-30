package Vistas;

public class VentasPanel extends javax.swing.JPanel {

    public VentasPanel() {
        initComponents();
        EstiloCombos.aplicar(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBarraProductos = new javax.swing.JPanel();
        txtBuscarProducto = new javax.swing.JTextField();
        btnBuscarProducto = new javax.swing.JButton();
        cmbCategoriaVenta = new javax.swing.JComboBox();
        scrollProductos = new javax.swing.JScrollPane();
        tblProductosVenta = new javax.swing.JTable();
        btnAgregarCarrito = new javax.swing.JButton();
        lblCarritoTitulo = new javax.swing.JLabel();
        scrollCarrito = new javax.swing.JScrollPane();
        tblCarrito = new javax.swing.JTable();
        btnQuitarDelCarrito = new javax.swing.JButton();
        lblSubtotalTitulo = new javax.swing.JLabel();
        lblSubtotalValor = new javax.swing.JLabel();
        lblImpuestoTitulo = new javax.swing.JLabel();
        lblImpuestoValor = new javax.swing.JLabel();
        lblTotalTitulo = new javax.swing.JLabel();
        lblTotalValor = new javax.swing.JLabel();
        lblMetodoPago = new javax.swing.JLabel();
        cmbMetodoPago = new javax.swing.JComboBox();
        btnCancelarVenta = new javax.swing.JButton();
        btnCobrar = new javax.swing.JButton();

        setBackground(new java.awt.Color(12, 12, 14));
        setPreferredSize(new java.awt.Dimension(1290, 800));
        setLayout(null);

        pnlBarraProductos.setOpaque(false);
        pnlBarraProductos.setLayout(null);

        txtBuscarProducto.setBackground(new java.awt.Color(19, 19, 23));
        txtBuscarProducto.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBuscarProducto.setForeground(new java.awt.Color(255, 255, 255));
        txtBuscarProducto.setToolTipText("Escanea o busca un producto");
        txtBuscarProducto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        pnlBarraProductos.add(txtBuscarProducto);
        txtBuscarProducto.setBounds(0, 0, 250, 38);

        btnBuscarProducto.setBackground(new java.awt.Color(228, 179, 84));
        btnBuscarProducto.setOpaque(true);
        btnBuscarProducto.setContentAreaFilled(true);
        btnBuscarProducto.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBuscarProducto.setForeground(new java.awt.Color(19, 19, 23));
        btnBuscarProducto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-search-gray-24.png"))); // NOI18N
        btnBuscarProducto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnBuscarProducto.setFocusPainted(false);
        pnlBarraProductos.add(btnBuscarProducto);
        btnBuscarProducto.setBounds(270, 0, 60, 38);

        cmbCategoriaVenta.setBackground(new java.awt.Color(19, 19, 23));
        cmbCategoriaVenta.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbCategoriaVenta.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Todos", "Suplementos", "Bebidas", "Accesorios", "Ropa deportiva", "Membresías" }));
        pnlBarraProductos.add(cmbCategoriaVenta);
        cmbCategoriaVenta.setBounds(350, 0, 130, 38);

        add(pnlBarraProductos);
        pnlBarraProductos.setBounds(30, 10, 740, 38);

        scrollProductos.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        tblProductosVenta.setBackground(new java.awt.Color(19, 19, 23));
        tblProductosVenta.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblProductosVenta.setForeground(new java.awt.Color(230, 230, 230));
        tblProductosVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Producto", "Precio", "Existencias"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblProductosVenta.setGridColor(new java.awt.Color(42, 42, 49));
        tblProductosVenta.setRowHeight(34);
        tblProductosVenta.setSelectionBackground(new java.awt.Color(42, 34, 15));
        tblProductosVenta.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblProductosVenta.setShowGrid(false);
        scrollProductos.setViewportView(tblProductosVenta);

        add(scrollProductos);
        scrollProductos.setBounds(30, 60, 480, 510);

        btnAgregarCarrito.setBackground(new java.awt.Color(228, 179, 84));
        btnAgregarCarrito.setOpaque(true);
        btnAgregarCarrito.setContentAreaFilled(true);
        btnAgregarCarrito.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAgregarCarrito.setForeground(new java.awt.Color(19, 19, 23));
        btnAgregarCarrito.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-cart-dark-24.png"))); // NOI18N
        btnAgregarCarrito.setText("Agregar al carrito");
        btnAgregarCarrito.setBorderPainted(false);
        btnAgregarCarrito.setFocusPainted(false);
        add(btnAgregarCarrito);
        btnAgregarCarrito.setBounds(30, 600, 470, 30);

        lblCarritoTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCarritoTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblCarritoTitulo.setText("Ticket de venta");
        add(lblCarritoTitulo);
        lblCarritoTitulo.setBounds(530, 10, 460, 28);

        scrollCarrito.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        tblCarrito.setBackground(new java.awt.Color(19, 19, 23));
        tblCarrito.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblCarrito.setForeground(new java.awt.Color(230, 230, 230));
        tblCarrito.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Producto", "Cant.", "Precio", "Subtotal"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblCarrito.setGridColor(new java.awt.Color(42, 42, 49));
        tblCarrito.setRowHeight(32);
        tblCarrito.setSelectionBackground(new java.awt.Color(42, 34, 15));
        tblCarrito.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblCarrito.setShowGrid(false);
        scrollCarrito.setViewportView(tblCarrito);

        add(scrollCarrito);
        scrollCarrito.setBounds(530, 40, 380, 310);

        btnQuitarDelCarrito.setBackground(new java.awt.Color(228, 179, 84));
        btnQuitarDelCarrito.setOpaque(true);
        btnQuitarDelCarrito.setContentAreaFilled(true);
        btnQuitarDelCarrito.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnQuitarDelCarrito.setForeground(new java.awt.Color(19, 19, 23));
        btnQuitarDelCarrito.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-trash-red-24.png"))); // NOI18N
        btnQuitarDelCarrito.setText("Quitar del carrito");
        btnQuitarDelCarrito.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(224, 108, 108), 1, true));
        btnQuitarDelCarrito.setFocusPainted(false);
        add(btnQuitarDelCarrito);
        btnQuitarDelCarrito.setBounds(530, 370, 380, 34);

        lblSubtotalTitulo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtotalTitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblSubtotalTitulo.setText("Subtotal");
        add(lblSubtotalTitulo);
        lblSubtotalTitulo.setBounds(530, 420, 220, 20);

        lblSubtotalValor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblSubtotalValor.setForeground(new java.awt.Color(255, 255, 255));
        lblSubtotalValor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblSubtotalValor.setText("L. 0.00");
        add(lblSubtotalValor);
        lblSubtotalValor.setBounds(820, 440, 100, 20);

        lblImpuestoTitulo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblImpuestoTitulo.setForeground(new java.awt.Color(170, 170, 176));
        lblImpuestoTitulo.setText("IVA (15%)");
        add(lblImpuestoTitulo);
        lblImpuestoTitulo.setBounds(530, 450, 220, 20);

        lblImpuestoValor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblImpuestoValor.setForeground(new java.awt.Color(255, 255, 255));
        lblImpuestoValor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblImpuestoValor.setText("L. 0.00");
        add(lblImpuestoValor);
        lblImpuestoValor.setBounds(820, 470, 100, 20);

        lblTotalTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTotalTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTotalTitulo.setText("Total");
        add(lblTotalTitulo);
        lblTotalTitulo.setBounds(530, 470, 220, 30);

        lblTotalValor.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTotalValor.setForeground(new java.awt.Color(228, 179, 84));
        lblTotalValor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalValor.setText("L. 0.00");
        add(lblTotalValor);
        lblTotalValor.setBounds(740, 500, 180, 30);

        lblMetodoPago.setForeground(new java.awt.Color(170, 170, 176));
        lblMetodoPago.setText("Método de pago");
        add(lblMetodoPago);
        lblMetodoPago.setBounds(530, 510, 220, 18);

        cmbMetodoPago.setBackground(new java.awt.Color(19, 19, 23));
        cmbMetodoPago.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbMetodoPago.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Efectivo", "Tarjeta", "Transferencia" }));
        add(cmbMetodoPago);
        cmbMetodoPago.setBounds(530, 540, 380, 38);

        btnCancelarVenta.setBackground(new java.awt.Color(228, 179, 84));
        btnCancelarVenta.setOpaque(true);
        btnCancelarVenta.setContentAreaFilled(true);
        btnCancelarVenta.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCancelarVenta.setForeground(new java.awt.Color(19, 19, 23));
        btnCancelarVenta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-x-gray-24.png"))); // NOI18N
        btnCancelarVenta.setText("Cancelar");
        btnCancelarVenta.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));
        btnCancelarVenta.setFocusPainted(false);
        add(btnCancelarVenta);
        btnCancelarVenta.setBounds(530, 600, 150, 30);

        btnCobrar.setBackground(new java.awt.Color(228, 179, 84));
        btnCobrar.setOpaque(true);
        btnCobrar.setContentAreaFilled(true);
        btnCobrar.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        btnCobrar.setForeground(new java.awt.Color(19, 19, 23));
        btnCobrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-dollar-dark-24.png"))); // NOI18N
        btnCobrar.setText("Cobrar");
        btnCobrar.setBorderPainted(false);
        btnCobrar.setFocusPainted(false);
        add(btnCobrar);
        btnCobrar.setBounds(750, 600, 150, 30);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnAgregarCarrito;
    public javax.swing.JButton btnBuscarProducto;
    public javax.swing.JButton btnCancelarVenta;
    public javax.swing.JButton btnCobrar;
    public javax.swing.JButton btnQuitarDelCarrito;
    public javax.swing.JComboBox cmbCategoriaVenta;
    public javax.swing.JComboBox cmbMetodoPago;
    private javax.swing.JLabel lblCarritoTitulo;
    private javax.swing.JLabel lblImpuestoTitulo;
    public javax.swing.JLabel lblImpuestoValor;
    private javax.swing.JLabel lblMetodoPago;
    private javax.swing.JLabel lblSubtotalTitulo;
    public javax.swing.JLabel lblSubtotalValor;
    private javax.swing.JLabel lblTotalTitulo;
    public javax.swing.JLabel lblTotalValor;
    private javax.swing.JPanel pnlBarraProductos;
    private javax.swing.JScrollPane scrollCarrito;
    private javax.swing.JScrollPane scrollProductos;
    public javax.swing.JTable tblCarrito;
    public javax.swing.JTable tblProductosVenta;
    public javax.swing.JTextField txtBuscarProducto;
    // End of variables declaration//GEN-END:variables
}
