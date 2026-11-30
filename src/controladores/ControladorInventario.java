package controladores;

import Modelo.CategoriasPOO;
import Modelo.ConsultasCategorias;
import Modelo.ConsultasInventario;
import Modelo.ConsultasProductos;
import Modelo.ConsultasProveedores;
import Modelo.InventarioPOO;
import Modelo.ProductosPOO;
import Modelo.ProveedoresPOO;
import Vistas.InventarioPanel;
import Vistas.ProductoFormDialog;
import Vistas.ProveedorFormDialog;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControladorInventario implements ActionListener {

    private InventarioPanel invPanel;
    private ProductoFormDialog prodDialog;
    private ProveedorFormDialog provDialog;
    private ConsultasProductos modProductos;
    private ConsultasInventario modInventario;
    private ConsultasProveedores modProveedores;
    private ConsultasCategorias modCategorias;
    private int productoIdEnEdicion = -1;

    public ControladorInventario(InventarioPanel invPanel, ProductoFormDialog prodDialog, ProveedorFormDialog provDialog, ConsultasProductos modProductos, ConsultasInventario modInventario, ConsultasProveedores modProveedores, ConsultasCategorias modCategorias) {

        this.invPanel = invPanel;
        this.prodDialog = prodDialog;
        this.provDialog = provDialog;
        this.modProductos = modProductos;
        this.modInventario = modInventario;
        this.modProveedores = modProveedores;
        this.modCategorias = modCategorias;

        if (this.invPanel.btnNuevo != null) {
            this.invPanel.btnNuevo.addActionListener(this);
        }

        if (this.invPanel.btnBuscar != null) {
            this.invPanel.btnBuscar.addActionListener(this);
        }

        if (this.invPanel.btnEditar != null) {
            this.invPanel.btnEditar.addActionListener(this);
        }

        if (this.invPanel.btnEliminar != null) {
            this.invPanel.btnEliminar.addActionListener(this);
        }

        if (this.invPanel.cmbCategoria != null) {
            this.invPanel.cmbCategoria.addActionListener(this);
        }

        if (this.prodDialog.btnGuardar != null) {
            this.prodDialog.btnGuardar.addActionListener(this);
        }

        if (this.prodDialog.btnCancelar != null) {
            this.prodDialog.btnCancelar.addActionListener(this);
        }

        if (this.provDialog.btnGuardar != null) {
            this.provDialog.btnGuardar.addActionListener(this);
        }

        if (this.provDialog.btnCancelar != null) {
            this.provDialog.btnCancelar.addActionListener(this);
        }

        prodDialog.txtPrecioCompra.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                calcularPrecioVenta();
            }
        });

        llenarComboFiltroCategorias();
        llenarCombosDialogoProducto();
        cargarTablaInventario("", "Todas las categorias");
    }

    private void calcularPrecioVenta() {
        String precioCompraTexto = prodDialog.txtPrecioCompra.getText().trim();
        if (precioCompraTexto.isEmpty()) {
            prodDialog.txtPrecioVenta.setText("");
            return;
        }
        try {
            double precioCompra = Double.parseDouble(precioCompraTexto);
            double precioVenta = precioCompra * 1.18;
            prodDialog.txtPrecioVenta.setText(String.format("%.2f", precioVenta));
        } catch (NumberFormatException ex) {
            prodDialog.txtPrecioVenta.setText("");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == prodDialog.btnCancelar) {
            prodDialog.dispose();
            productoIdEnEdicion = -1;
        }

        if (e.getSource() == provDialog.btnCancelar) {
            provDialog.dispose();
        }

        if (e.getSource() == invPanel.btnNuevo) {
            abrirNuevoProducto();
        }

        if (e.getSource() == invPanel.btnBuscar) {
            buscarProductos();
        }

        if (e.getSource() == invPanel.cmbCategoria) {
            filtrarProductos();
        }

        if (e.getSource() == invPanel.btnEditar) {
            abrirEditarProducto();
        }

        if (e.getSource() == invPanel.btnEliminar) {
            desactivarProducto();
        }

        if (e.getSource() == prodDialog.btnGuardar) {
            guardarProducto();
        }

        if (e.getSource() == provDialog.btnGuardar) {
            guardarProveedor();
        }
    }

    private void abrirNuevoProducto() {
        productoIdEnEdicion = -1;
        llenarCombosDialogoProducto();
        prodDialog.setTitle("Nuevo Producto");
        prodDialog.lblTitulo.setText("Nuevo Producto");
        prodDialog.txtCodigo.setText("");
        prodDialog.txtNombre.setText("");
        prodDialog.txtDescripcion.setText("");
        prodDialog.txtPrecioCompra.setText("");
        prodDialog.txtPrecioVenta.setText("");
        prodDialog.txtExistencias.setText("");
        prodDialog.txtStockMinimo.setText("");
        prodDialog.txtStockMaximo.setText("");
        if (prodDialog.cmbEstado.getItemCount() > 0) {
            prodDialog.cmbEstado.setSelectedIndex(0);
        }

        if (prodDialog.cmbCategoria.getItemCount() > 0) {
            prodDialog.cmbCategoria.setSelectedIndex(0);
        }

        if (prodDialog.cmbProveedor.getItemCount() > 0) {
            prodDialog.cmbProveedor.setSelectedIndex(0);
        }

        prodDialog.setLocationRelativeTo(invPanel);
        prodDialog.setVisible(true);
    }

    private void buscarProductos() {
        String textoBusqueda = invPanel.txtBuscar.getText().trim();
        String categoriaFiltro = invPanel.cmbCategoria.getSelectedItem() != null ? invPanel.cmbCategoria.getSelectedItem().toString() : "Todas las categorias";
        cargarTablaInventario(textoBusqueda, categoriaFiltro);
    }

    private void filtrarProductos() {
        if (invPanel.cmbCategoria.getSelectedItem() == null) {
            return;
        }
        String textoBusqueda = invPanel.txtBuscar.getText().trim();
        String categoriaFiltro = invPanel.cmbCategoria.getSelectedItem().toString();
        cargarTablaInventario(textoBusqueda, categoriaFiltro);
    }

    private void abrirEditarProducto() {

        int filaSeleccionada
                = invPanel.tblProductos.getSelectedRow();

        if (filaSeleccionada == -1) {

            JOptionPane.showMessageDialog(
                    invPanel,
                    "Seleccione un producto de la tabla para editar",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int filaModelo
                = invPanel.tblProductos.convertRowIndexToModel(
                        filaSeleccionada
                );

        String codigoSeleccionado
                = invPanel.tblProductos
                        .getValueAt(filaModelo, 0)
                        .toString();

        ArrayList<ProductosPOO> lista
                = modProductos.leerProductos();

        ProductosPOO productoAEditar = null;

        for (ProductosPOO producto : lista) {

            if (producto.getCodigo() != null
                    && producto.getCodigo().equals(codigoSeleccionado)) {

                productoAEditar = producto;
                break;
            }
        }

        if (productoAEditar == null) {

            JOptionPane.showMessageDialog(
                    invPanel,
                    "No se encontró el producto seleccionado"
            );

            return;
        }

        productoIdEnEdicion
                = productoAEditar.getProducto_id();

        llenarCombosDialogoProducto();

        prodDialog.setTitle("Editar Producto");
        prodDialog.lblTitulo.setText("Editar Producto");

        prodDialog.txtCodigo.setText(
                productoAEditar.getCodigo()
        );

        prodDialog.txtNombre.setText(
                productoAEditar.getNombre()
        );

        prodDialog.txtDescripcion.setText(
                productoAEditar.getDescripcion()
        );

        prodDialog.txtPrecioCompra.setText(
                String.valueOf(
                        productoAEditar.getPrecioCompra()
                )
        );

        prodDialog.txtPrecioVenta.setText(
                String.valueOf(
                        productoAEditar.getPrecioVenta()
                )
        );

        if (productoAEditar.getEstado() != null) {
            prodDialog.cmbEstado.setSelectedItem(
                    productoAEditar.getEstado()
            );
        }

        InventarioPOO inventario
                = new InventarioPOO();

        inventario.setProducto_id(
                productoIdEnEdicion
        );

        if (modInventario.buscarPorProducto(inventario)) {

            prodDialog.txtExistencias.setText(
                    String.valueOf(
                            inventario.getExistencias()
                    )
            );

            prodDialog.txtStockMinimo.setText(
                    String.valueOf(
                            inventario.getStockMinimo()
                    )
            );

            prodDialog.txtStockMaximo.setText(
                    inventario.getStockMaximo() != null
                    ? String.valueOf(
                            inventario.getStockMaximo()
                    )
                    : ""
            );

        } else {

            prodDialog.txtExistencias.setText("0");
            prodDialog.txtStockMinimo.setText("0");
            prodDialog.txtStockMaximo.setText("");
        }

        seleccionarCategoria(
                productoAEditar.getCategoria_id()
        );

        seleccionarProveedor(
                productoAEditar.getProveedor_id()
        );

        prodDialog.setLocationRelativeTo(invPanel);
        prodDialog.setVisible(true);
    }

    private void seleccionarCategoria(int categoriaId) {

        for (int i = 0;
                i < prodDialog.cmbCategoria.getItemCount();
                i++) {

            Object elemento
                    = prodDialog.cmbCategoria.getItemAt(i);

            if (elemento instanceof CategoriasPOO) {

                CategoriasPOO categoria
                        = (CategoriasPOO) elemento;

                if (categoria.getCategoria_id()
                        == categoriaId) {

                    prodDialog.cmbCategoria
                            .setSelectedIndex(i);

                    break;
                }
            }
        }
    }

    private void seleccionarProveedor(Integer proveedorId) {
        if (proveedorId == null) {
            return;
        }
        for (int i = 0;
                i < prodDialog.cmbProveedor.getItemCount();
                i++) {

            Object elemento
                    = prodDialog.cmbProveedor.getItemAt(i);

            if (elemento instanceof ProveedoresPOO) {

                ProveedoresPOO proveedor
                        = (ProveedoresPOO) elemento;

                if (proveedor.getProveedor_id()
                        == proveedorId) {

                    prodDialog.cmbProveedor
                            .setSelectedIndex(i);

                    break;
                }
            }
        }
    }

    private void desactivarProducto() {
        int filaSeleccionada = invPanel.tblProductos.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(invPanel, "Seleccione un producto.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int filaModelo = invPanel.tblProductos.convertRowIndexToModel(filaSeleccionada);
        String codigoSeleccionado = invPanel.tblProductos.getValueAt(filaModelo, 0).toString();
        ArrayList<ProductosPOO> lista = modProductos.leerProductos();
        ProductosPOO productoSeleccionado = null;
        for (ProductosPOO producto : lista) {
            if (producto.getCodigo() != null && producto.getCodigo().equals(codigoSeleccionado)) {
                productoSeleccionado = producto;
                break;
            }
        }

        if (productoSeleccionado == null) {
            JOptionPane.showMessageDialog(invPanel, "No se encontró el producto seleccionado.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        InventarioPOO inventario = new InventarioPOO();
        inventario.setProducto_id(productoSeleccionado.getProducto_id());

        int existencias = 0;

        if (modInventario.buscarPorProducto(inventario)) {
            existencias = inventario.getExistencias();
        } else {
            existencias = productoSeleccionado.getExistencias();
        }

        if (existencias > 0) {

            JOptionPane.showMessageDialog(invPanel, "NO SE PUEDE ELIMINAR EL PRODUCTO TODAVÍA. El producto tiene existencias y primero debe registrar la salida.", "Producto con existencias", JOptionPane.WARNING_MESSAGE);

            String cantidadTexto = JOptionPane.showInputDialog(invPanel, "¿Cuántos productos desea sacar? Existencias actuales: " + existencias, "Salida de inventario", JOptionPane.QUESTION_MESSAGE);

            if (cantidadTexto == null) {
                return;
            }

            cantidadTexto = cantidadTexto.trim();

            if (cantidadTexto.isEmpty()) {
                JOptionPane.showMessageDialog(invPanel, "Debe ingresar una cantidad.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int cantidad;

            try {
                cantidad = Integer.parseInt(cantidadTexto);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(invPanel, "La cantidad debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(invPanel, "La cantidad debe ser mayor que 0.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (cantidad > existencias) {
                JOptionPane.showMessageDialog(invPanel, "No puede sacar esa cantidad porque supera las existencias disponibles.", "Existencias insuficientes", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String razon = JOptionPane.showInputDialog(invPanel, "Ingrese la razón de la salida:", "Razón de salida", JOptionPane.QUESTION_MESSAGE);

            if (razon == null) {
                return;
            }

            razon = razon.trim();

            if (razon.isEmpty()) {
                JOptionPane.showMessageDialog(invPanel, "Debe ingresar una razón.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirmacion = JOptionPane.showConfirmDialog(invPanel, "¿Desea registrar esta salida?", "Confirmar salida", JOptionPane.YES_NO_OPTION);

            if (confirmacion != JOptionPane.YES_OPTION) {
                return;
            }

            boolean salidaRegistrada = modProductos.registrarSalidaYActualizarExistencia(codigoSeleccionado, cantidad, razon);

            if (salidaRegistrada) {
                JOptionPane.showMessageDialog(invPanel, "Salida registrada correctamente.", "Salida registrada", JOptionPane.INFORMATION_MESSAGE);
                cargarTablaInventario("", obtenerCategoriaFiltro());
            }

            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(invPanel, "El producto no tiene existencias. ¿Seguro que desea desactivarlo?", "Confirmar desactivación", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        boolean actualizado = modProductos.actualizarEstadoProducto(productoSeleccionado.getProducto_id(), "Inactivo");

        if (actualizado) {
            JOptionPane.showMessageDialog(invPanel, "Producto desactivado correctamente.", "Producto desactivado", JOptionPane.INFORMATION_MESSAGE);
            cargarTablaInventario("", obtenerCategoriaFiltro());
        }
    }

    private void guardarProducto() {

        try {

            String codigo
                    = prodDialog.txtCodigo.getText().trim();

            String nombre
                    = prodDialog.txtNombre.getText().trim();

            String descripcion
                    = prodDialog.txtDescripcion
                            .getText()
                            .trim();

            String precioCompraTexto
                    = prodDialog.txtPrecioCompra
                            .getText()
                            .trim();

            String precioVentaTexto
                    = prodDialog.txtPrecioVenta
                            .getText()
                            .trim();

            String existenciasTexto
                    = prodDialog.txtExistencias
                            .getText()
                            .trim();

            String stockMinimoTexto
                    = prodDialog.txtStockMinimo
                            .getText()
                            .trim();

            String stockMaximoTexto
                    = prodDialog.txtStockMaximo
                            .getText()
                            .trim();

            if (codigo.isEmpty()
                    || nombre.isEmpty()
                    || precioCompraTexto.isEmpty()
                    || precioVentaTexto.isEmpty()
                    || existenciasTexto.isEmpty()
                    || stockMinimoTexto.isEmpty()) {

                JOptionPane.showMessageDialog(
                        prodDialog,
                        "Complete los campos obligatorios",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            Object categoriaObjeto
                    = prodDialog.cmbCategoria
                            .getSelectedItem();

            Object proveedorObjeto
                    = prodDialog.cmbProveedor
                            .getSelectedItem();

            if (!(categoriaObjeto instanceof CategoriasPOO)) {

                JOptionPane.showMessageDialog(
                        prodDialog,
                        "Seleccione una categoría"
                );

                return;
            }

            if (!(proveedorObjeto instanceof ProveedoresPOO)) {

                JOptionPane.showMessageDialog(
                        prodDialog,
                        "Seleccione un proveedor"
                );

                return;
            }

            CategoriasPOO categoriaSeleccionada
                    = (CategoriasPOO) categoriaObjeto;

            ProveedoresPOO proveedorSeleccionado
                    = (ProveedoresPOO) proveedorObjeto;
            double precioCompra = Double.parseDouble(precioCompraTexto.replace(",", "."));
            double precioVenta = Double.parseDouble(precioVentaTexto.replace(",", "."));
            int existencias
                    = Integer.parseInt(
                            existenciasTexto
                    );

            int stockMinimo
                    = Integer.parseInt(
                            stockMinimoTexto
                    );

            Integer stockMaximo
                    = stockMaximoTexto.isEmpty()
                    ? null
                    : Integer.parseInt(
                            stockMaximoTexto
                    );

            if (precioCompra < 0
                    || precioVenta < 0
                    || existencias < 0
                    || stockMinimo < 0
                    || (stockMaximo != null
                    && stockMaximo < 0)) {

                JOptionPane.showMessageDialog(
                        prodDialog,
                        "Los valores numéricos no pueden ser negativos"
                );

                return;
            }

            if (stockMaximo != null
                    && stockMaximo < stockMinimo) {

                JOptionPane.showMessageDialog(
                        prodDialog,
                        "El stock máximo no puede ser menor que el stock mínimo"
                );

                return;
            }

            String estadoProducto
                    = prodDialog.cmbEstado
                            .getSelectedItem() != null
                            ? prodDialog.cmbEstado
                                    .getSelectedItem()
                                    .toString()
                            : "Activo";

            ProductosPOO producto
                    = new ProductosPOO();

            producto.setCodigo(codigo);
            producto.setNombre(nombre);
            producto.setDescripcion(descripcion);
            producto.setPrecioCompra(precioCompra);
            producto.setPrecioVenta(precioVenta);

            producto.setCategoria_id(
                    categoriaSeleccionada
                            .getCategoria_id()
            );

            producto.setProveedor_id(
                    proveedorSeleccionado
                            .getProveedor_id()
            );

            producto.setExistencias(existencias);
            producto.setEstado(estadoProducto);

            if (productoIdEnEdicion == -1) {

                registrarProductoNuevo(
                        producto,
                        categoriaSeleccionada,
                        proveedorSeleccionado,
                        existencias,
                        stockMinimo,
                        stockMaximo
                );

            } else {

                modificarProductoExistente(
                        producto,
                        categoriaSeleccionada,
                        proveedorSeleccionado,
                        existencias,
                        stockMinimo,
                        stockMaximo
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    prodDialog,
                    "Verifique que precios, existencias y stock contengan números válidos",
                    "Error de formato",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void registrarProductoNuevo(
            ProductosPOO producto,
            CategoriasPOO categoria,
            ProveedoresPOO proveedor,
            int existencias,
            int stockMinimo,
            Integer stockMaximo
    ) {

        int idGenerado
                = modProductos.registrarProducto(
                        producto
                );

        if (idGenerado <= 0) {
            return;
        }

        InventarioPOO nuevoInventario
                = new InventarioPOO();

        nuevoInventario.setProducto_id(
                idGenerado
        );

        nuevoInventario.setCategoriaNombre(
                categoria.getNombre()
        );

        nuevoInventario.setProveedorNombre(
                proveedor.getNombre()
        );

        nuevoInventario.setExistencias(
                existencias
        );

        nuevoInventario.setStockMinimo(
                stockMinimo
        );

        nuevoInventario.setStockMaximo(
                stockMaximo
        );

        boolean inventarioCreado
                = modInventario.crearInventario(
                        nuevoInventario
                );

        if (inventarioCreado) {

            prodDialog.dispose();

            cargarTablaInventario(
                    "",
                    obtenerCategoriaFiltro()
            );

            productoIdEnEdicion = -1;
        }
    }

    private void modificarProductoExistente(
            ProductosPOO producto,
            CategoriasPOO categoria,
            ProveedoresPOO proveedor,
            int existencias,
            int stockMinimo,
            Integer stockMaximo
    ) {

        producto.setProducto_id(
                productoIdEnEdicion
        );

        boolean productoActualizado
                = modProductos.modificarProducto(
                        producto
                );

        if (!productoActualizado) {
            return;
        }

        InventarioPOO inventario
                = new InventarioPOO();

        inventario.setProducto_id(
                productoIdEnEdicion
        );

        if (modInventario.buscarPorProducto(
                inventario)) {

            inventario.setCategoriaNombre(
                    categoria.getNombre()
            );

            inventario.setProveedorNombre(
                    proveedor.getNombre()
            );

            inventario.setExistencias(
                    existencias
            );

            inventario.setStockMinimo(
                    stockMinimo
            );

            inventario.setStockMaximo(
                    stockMaximo
            );

            boolean inventarioActualizado
                    = modInventario.modificarInventario(
                            inventario
                    );

            if (!inventarioActualizado) {
                return;
            }

        } else {

            inventario.setCategoriaNombre(
                    categoria.getNombre()
            );

            inventario.setProveedorNombre(
                    proveedor.getNombre()
            );

            inventario.setExistencias(
                    existencias
            );

            inventario.setStockMinimo(
                    stockMinimo
            );

            inventario.setStockMaximo(
                    stockMaximo
            );

            boolean inventarioCreado
                    = modInventario.crearInventario(
                            inventario
                    );

            if (!inventarioCreado) {
                return;
            }
        }

        JOptionPane.showMessageDialog(
                prodDialog,
                "Producto actualizado correctamente"
        );

        prodDialog.dispose();

        cargarTablaInventario(
                "",
                obtenerCategoriaFiltro()
        );

        productoIdEnEdicion = -1;
    }

    private void guardarProveedor() {

        String nombre
                = provDialog.txtNombre
                        .getText()
                        .trim();

        if (nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                    provDialog,
                    "El nombre del proveedor es obligatorio",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String rtn
                = provDialog.txtRTN
                        .getText()
                        .trim();

        String telefono
                = provDialog.txtTelefono
                        .getText()
                        .trim();

        String correo
                = provDialog.txtCorreo
                        .getText()
                        .trim();

        String direccion
                = provDialog.txtDireccion
                        .getText()
                        .trim();

        String estado
                = provDialog.cmbEstado
                        .getSelectedItem() != null
                        ? provDialog.cmbEstado
                                .getSelectedItem()
                                .toString()
                        : "Activo";

        ProveedoresPOO nuevoProveedor
                = new ProveedoresPOO();

        nuevoProveedor.setNombre(nombre);
        nuevoProveedor.setRTN(rtn);
        nuevoProveedor.setTelefono(telefono);
        nuevoProveedor.setCorreo(correo);
        nuevoProveedor.setDireccion(direccion);
        nuevoProveedor.setEstado(estado);

        if (modProveedores.registrarProveedor(
                nuevoProveedor)) {

            provDialog.dispose();
            llenarCombosDialogoProducto();
        }
    }

    public void cargarTablaInventario(
            String buscar
    ) {

        cargarTablaInventario(
                buscar,
                obtenerCategoriaFiltro()
        );
    }

    public void cargarTablaInventario(
            String buscar,
            String categoriaSeleccionada
    ) {

        DefaultTableModel modeloTabla
                = (DefaultTableModel) invPanel.tblProductos.getModel();

        modeloTabla.setRowCount(0);

        ArrayList<ProductosPOO> lista
                = modProductos.leerProductos();

        if (lista == null) {
            return;
        }

        String texto
                = buscar == null
                        ? ""
                        : buscar.trim().toLowerCase();

        for (ProductosPOO producto : lista) {

            boolean coincideTexto
                    = texto.isEmpty()
                    || (producto.getNombre() != null
                    && producto.getNombre()
                            .toLowerCase()
                            .contains(texto))
                    || (producto.getCodigo() != null
                    && producto.getCodigo()
                            .toLowerCase()
                            .contains(texto));

            boolean coincideCategoria
                    = categoriaSeleccionada == null
                    || categoriaSeleccionada
                            .equals("Todas las categorias")
                    || categoriaSeleccionada
                            .equals("Todas las categorías")
                    || (producto.getCategoriaNombre() != null
                    && producto.getCategoriaNombre()
                            .equals(categoriaSeleccionada));

            if (!coincideTexto
                    || !coincideCategoria) {
                continue;
            }

            InventarioPOO inventario
                    = new InventarioPOO();

            inventario.setProducto_id(
                    producto.getProducto_id()
            );

            int existenciasReales
                    = producto.getExistencias();

            if (modInventario.buscarPorProducto(
                    inventario)) {

                existenciasReales
                        = inventario.getExistencias();
            }

            Object[] fila = {
                producto.getCodigo(),
                producto.getNombre(),
                producto.getCategoriaNombre() != null
                ? producto.getCategoriaNombre()
                : "Sin categoria",
                producto.getProveedorNombre() != null
                ? producto.getProveedorNombre()
                : "Sin proveedor",
                producto.getPrecioVenta(),
                existenciasReales,
                producto.getEstado()
            };

            modeloTabla.addRow(fila);
        }

        modeloTabla.fireTableDataChanged();

        invPanel.tblProductos.revalidate();
        invPanel.tblProductos.repaint();
        invPanel.revalidate();
        invPanel.repaint();
    }

    private String obtenerCategoriaFiltro() {

        if (invPanel.cmbCategoria == null
                || invPanel.cmbCategoria
                        .getSelectedItem() == null) {

            return "Todas las categorias";
        }

        return invPanel.cmbCategoria
                .getSelectedItem()
                .toString();
    }

    private void llenarComboFiltroCategorias() {

        if (invPanel.cmbCategoria == null) {
            return;
        }

        invPanel.cmbCategoria.removeAllItems();

        invPanel.cmbCategoria.addItem(
                "Todas las categorias"
        );

        ArrayList<CategoriasPOO> lista
                = modCategorias.leerCategorias();

        if (lista == null) {
            return;
        }

        for (CategoriasPOO categoria : lista) {
            invPanel.cmbCategoria.addItem(
                    categoria.getNombre()
            );
        }
    }

    private void llenarCombosDialogoProducto() {
        if (prodDialog.cmbCategoria != null) {
            prodDialog.cmbCategoria.removeAllItems();
            ArrayList<CategoriasPOO> categorias
                    = modCategorias.leerCategorias();
            if (categorias != null) {
                for (CategoriasPOO categoria
                        : categorias) {

                    prodDialog.cmbCategoria.addItem(
                            categoria
                    );
                }
            }
        }

        if (prodDialog.cmbProveedor != null) {

            prodDialog.cmbProveedor.removeAllItems();

            ArrayList<ProveedoresPOO> proveedores
                    = modProveedores.leerProveedores();

            if (proveedores != null) {

                for (ProveedoresPOO proveedor
                        : proveedores) {

                    prodDialog.cmbProveedor.addItem(
                            proveedor
                    );
                }
            }
        }
    }
}
