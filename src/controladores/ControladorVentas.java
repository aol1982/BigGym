package controladores;

import Modelo.ConsultasVentas;
import Modelo.Detalle_ventasPOO;
import Modelo.ItemVentaPOO;
import Modelo.Sesion;
import Modelo.VentasPOO;
import Vistas.VentasPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControladorVentas implements ActionListener {

    private VentasPanel formVentas;
    private ConsultasVentas conBD;

    private DefaultTableModel modeloProductos;
    private DefaultTableModel modeloCarrito;

    private ArrayList<ItemVentaPOO> listaItems = new ArrayList<>();
    private ArrayList<Detalle_ventasPOO> carrito = new ArrayList<>();

    private double subtotalVenta = 0;
    private double impuestoVenta = 0;
    private double totalVenta = 0;

    private final double porcentajeImpuesto = 0.15;

    public ControladorVentas(
            VentasPanel formVentas,
            ConsultasVentas conBD) {

        this.formVentas = formVentas;
        this.conBD = conBD;
        this.formVentas = formVentas;
this.conBD = conBD;

System.out.println(">>> CONTROLADOR DE PUNTO DE VENTAS INICIADO <<<");

        this.formVentas.btnBuscarProducto.addActionListener(this);
        this.formVentas.btnAgregarCarrito.addActionListener(this);
        this.formVentas.btnQuitarDelCarrito.addActionListener(this);
        this.formVentas.btnCancelarVenta.addActionListener(this);
        this.formVentas.btnCobrar.addActionListener(this);
        this.formVentas.cmbCategoriaVenta.addActionListener(this);

        modeloProductos = (DefaultTableModel) formVentas.tblProductosVenta.getModel();

        modeloCarrito = (DefaultTableModel) formVentas.tblCarrito.getModel();

        cargarItems();
        calcularTotales();
    }

    private boolean carritoTieneMembresia() {

        for (int i = 0; i < carrito.size(); i++) {

            if (carrito.get(i)
                    .getTipoItem()
                    .equals("Membresia")) {

                return true;
            }
        }

        return false;
    }

    private void limpiarTabla(DefaultTableModel modelo) {

        while (modelo.getRowCount() > 0) {
            modelo.removeRow(0);
        }
    }

    private void cargarItems() {

        String texto = formVentas.txtBuscarProducto
                .getText()
                .trim();

        String categoria = "Todos";

        if (formVentas.cmbCategoriaVenta.getSelectedItem() != null) {
            categoria = formVentas.cmbCategoriaVenta
                    .getSelectedItem()
                    .toString();
        }

        listaItems = conBD.buscarItemsVenta(
                texto,
                categoria
        );
        
        System.out.println("=== DEPURACIÓN PUNTO DE VENTAS ===");
System.out.println("Texto buscado: [" + texto + "]");
System.out.println("Categoría seleccionada: [" + categoria + "]");
System.out.println("Productos encontrados: " + listaItems.size());

for (ItemVentaPOO item : listaItems) {
    System.out.println(
            "Producto: " + item.getNombre()
            + " | Código: " + item.getCodigo()
            + " | Existencias: " + item.getExistencias()
    );
}

        limpiarTabla(modeloProductos);

        for (int i = 0; i < listaItems.size(); i++) {

            ItemVentaPOO item = listaItems.get(i);

            Object datos[] = {
                item.getCodigo(),
                item.getNombre(),
                String.format("L. %.2f", item.getPrecio()),
                item.getTipoItem().equals("Producto")
                ? item.getExistencias()
                : "N/A"
            };

            modeloProductos.addRow(datos);
        }
    }

    private void agregarAlCarrito() {

        int fila = formVentas.tblProductosVenta
                .getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(
                    formVentas,
                    "Debe seleccionar un producto o membresía"
            );
            return;
        }

        ItemVentaPOO item = listaItems.get(fila);

        int cantidad;

        if (item.getTipoItem().equals("Membresia")) {

            cantidad = 1;

            int posicion = buscarItemEnCarrito(item);

            if (posicion >= 0) {
                JOptionPane.showMessageDialog(
                        formVentas,
                        "Esta membresía ya fue agregada al carrito"
                );
                return;
            }

        } else {

            if (item.getExistencias() == null
                    || item.getExistencias() <= 0) {

                JOptionPane.showMessageDialog(
                        formVentas,
                        "El producto no tiene existencias disponibles"
                );
                return;
            }

            String cantidadTexto = JOptionPane.showInputDialog(
                    formVentas,
                    "Ingrese la cantidad:",
                    "Agregar producto",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (cantidadTexto == null) {
                return;
            }

            try {
                cantidad = Integer.parseInt(
                        cantidadTexto.trim()
                );
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        formVentas,
                        "La cantidad debe ser un número entero"
                );
                return;
            }

            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(
                        formVentas,
                        "La cantidad debe ser mayor que cero"
                );
                return;
            }
        }

        int posicion = buscarItemEnCarrito(item);

        if (posicion >= 0
                && item.getTipoItem().equals("Producto")) {

            Detalle_ventasPOO detalle
                    = carrito.get(posicion);

            int nuevaCantidad
                    = detalle.getCantidad() + cantidad;

            if (nuevaCantidad > item.getExistencias()) {
                JOptionPane.showMessageDialog(
                        formVentas,
                        "No hay suficientes existencias\n"
                        + "Disponibles: "
                        + item.getExistencias()
                );
                return;
            }

            detalle.setCantidad(nuevaCantidad);

            detalle.setSubtotal(
                    nuevaCantidad
                    * detalle.getPrecioUnitario()
            );

        } else {

            if (item.getTipoItem().equals("Producto")
                    && cantidad > item.getExistencias()) {

                JOptionPane.showMessageDialog(
                        formVentas,
                        "No hay suficientes existencias\n"
                        + "Disponibles: "
                        + item.getExistencias()
                );
                return;
            }

            Detalle_ventasPOO detalle = new Detalle_ventasPOO();

            detalle.setProducto_id(
                    item.getProducto_id()
            );

            if (item.getTipoItem().equals("Membresia")) {

                if (item.getPlan_id() == null || item.getPlan_id() <= 0) {
                    JOptionPane.showMessageDialog(
                            formVentas,
                            "ERROR: La membresía no tiene Plan_id"
                    );
                    return;
                }

                detalle.setPlan_id(item.getPlan_id());

                System.out.println(
                        "PLAN ID QUE SE GUARDARÁ: "
                        + detalle.getPlan_id()
                );

            } else {

                detalle.setPlan_id(null);
            }

            detalle.setTipoItem(
                    item.getTipoItem()
            );

            detalle.setNombreItem(
                    item.getNombre()
            );

            detalle.setCantidad(cantidad);

            detalle.setPrecioUnitario(
                    item.getPrecio()
            );

            detalle.setSubtotal(
                    cantidad * item.getPrecio()
            );

            carrito.add(detalle);
        }

        llenarCarrito();
        calcularTotales();
    }

    private int buscarItemEnCarrito(ItemVentaPOO item) {

        for (int i = 0; i < carrito.size(); i++) {

            Detalle_ventasPOO detalle
                    = carrito.get(i);

            if (item.getTipoItem().equals("Producto")
                    && detalle.getTipoItem().equals("Producto")
                    && detalle.getProducto_id() != null
                    && item.getProducto_id() != null
                    && detalle.getProducto_id().equals(
                            item.getProducto_id()
                    )) {

                return i;
            }

            if (item.getTipoItem().equals("Membresia")
                    && detalle.getTipoItem().equals("Membresia")
                    && detalle.getPlan_id() != null
                    && item.getPlan_id() != null
                    && detalle.getPlan_id().equals(
                            item.getPlan_id()
                    )) {

                return i;
            }
        }

        return -1;
    }

    private void llenarCarrito() {

        limpiarTabla(modeloCarrito);

        for (int i = 0; i < carrito.size(); i++) {

            Detalle_ventasPOO detalle
                    = carrito.get(i);

            Object datos[] = {
                detalle.getNombreItem(),
                detalle.getCantidad(),
                String.format(
                "L. %.2f",
                detalle.getPrecioUnitario()
                ),
                String.format(
                "L. %.2f",
                detalle.getSubtotal()
                )
            };

            modeloCarrito.addRow(datos);
        }
    }

    private void quitarDelCarrito() {

        int fila = formVentas.tblCarrito
                .getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(
                    formVentas,
                    "Debe seleccionar un artículo del carrito"
            );
            return;
        }

        carrito.remove(fila);

        llenarCarrito();
        calcularTotales();
    }

    private void calcularTotales() {

        subtotalVenta = 0;

        for (int i = 0; i < carrito.size(); i++) {
            subtotalVenta += carrito
                    .get(i)
                    .getSubtotal();
        }

        impuestoVenta
                = subtotalVenta * porcentajeImpuesto;

        totalVenta
                = subtotalVenta + impuestoVenta;

        formVentas.lblSubtotalValor.setText(
                String.format(
                        "L. %.2f",
                        subtotalVenta
                )
        );

        formVentas.lblImpuestoValor.setText(
                String.format(
                        "L. %.2f",
                        impuestoVenta
                )
        );

        formVentas.lblTotalValor.setText(
                String.format(
                        "L. %.2f",
                        totalVenta
                )
        );
    }

    private void cobrar() {
        if (Sesion.getUsuario_id() <= 0) {
            JOptionPane.showMessageDialog(
                    formVentas,
                    "No existe una sesión iniciada"
            );
            return;
        }

        if (Sesion.getRol_id() != 1
                && Sesion.getRol_id() != 3) {

            JOptionPane.showMessageDialog(
                    formVentas,
                    "No tiene permiso para realizar compras"
            );
            return;
        }

        if (Sesion.getCaja_id() <= 0) {
            JOptionPane.showMessageDialog(
                    formVentas,
                    "No existe una caja asignada"
            );
            return;
        }

        if (carrito.isEmpty()) {
            JOptionPane.showMessageDialog(
                    formVentas,
                    "Debe agregar artículos al carrito"
            );
            return;
        }

        if (formVentas.cmbMetodoPago
                .getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    formVentas,
                    "Debe seleccionar el método de pago"
            );
            return;
        }

        String metodoPago
                = formVentas.cmbMetodoPago
                        .getSelectedItem()
                        .toString();

        if (!metodoPago.equals("Efectivo")
                && !metodoPago.equals("Tarjeta")
                && !metodoPago.equals("Transferencia")) {

            JOptionPane.showMessageDialog(
                    formVentas,
                    "Método de pago no válido"
            );
            return;
        }

        boolean tieneMembresia = false;

        for (int i = 0; i < carrito.size(); i++) {

            if (carrito.get(i)
                    .getTipoItem()
                    .equals("Membresia")) {

                tieneMembresia = true;
                break;
            }
        }

        Integer clienteId = null;

        if (Sesion.getRol_id() == 3) {

            clienteId = conBD.buscarClientePorUsuario(
                    Sesion.getUsuario_id()
            );

            if (tieneMembresia
                    && clienteId == null) {

                JOptionPane.showMessageDialog(
                        formVentas,
                        "Su usuario no está relacionado "
                        + "con un cliente activo"
                );

                return;
            }
        }

        if (Sesion.getRol_id() == 1
                && tieneMembresia) {

            String clienteTexto
                    = JOptionPane.showInputDialog(
                            formVentas,
                            "Ingrese el ID del cliente "
                            + "que recibirá la membresía:",
                            "Cliente de la membresía",
                            JOptionPane.QUESTION_MESSAGE
                    );

            if (clienteTexto == null) {
                return;
            }

            clienteTexto = clienteTexto.trim();

            if (clienteTexto.isEmpty()) {

                JOptionPane.showMessageDialog(
                        formVentas,
                        "Debe ingresar el ID del cliente"
                );

                return;
            }

            try {

                clienteId = Integer.parseInt(
                        clienteTexto
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        formVentas,
                        "El ID del cliente debe ser numérico"
                );

                return;
            }

            if (clienteId <= 0) {

                JOptionPane.showMessageDialog(
                        formVentas,
                        "El ID del cliente no es válido"
                );

                return;
            }

            if (!conBD.existeClienteActivo(
                    clienteId)) {

                JOptionPane.showMessageDialog(
                        formVentas,
                        "El cliente no existe "
                        + "o no está activo"
                );

                return;
            }
        }

        int opcion = JOptionPane.showConfirmDialog(
                formVentas,
                "¿Desea cobrar la venta por "
                + String.format(
                        "L. %.2f",
                        totalVenta
                )
                + "?",
                "Confirmar venta",
                JOptionPane.YES_NO_OPTION
        );

        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }

        VentasPOO venta = new VentasPOO();

        venta.setCliente_id(
                clienteId
        );

        venta.setUsuario_id(
                Sesion.getUsuario_id()
        );

        venta.setCaja_id(
                Sesion.getCaja_id()
        );

        venta.setSubtotal(
                subtotalVenta
        );

        venta.setImpuesto(
                impuestoVenta
        );

        venta.setDescuento(
                0
        );

        venta.setTotal(
                totalVenta
        );

        venta.setTipoPago(
                metodoPago
        );

        venta.setEstado(
                "Completada"
        );

        if (conBD.registrarVenta(
                venta,
                carrito)) {

            limpiarVenta();
            cargarItems();
        }
    }

    private void cancelarVenta() {

        if (carrito.isEmpty()) {
            limpiarVenta();
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(
                formVentas,
                "¿Desea cancelar la venta actual?",
                "Cancelar venta",
                JOptionPane.YES_NO_OPTION
        );

        if (opcion == JOptionPane.YES_OPTION) {
            limpiarVenta();
        }
    }

    private void limpiarVenta() {

        carrito.clear();

        limpiarTabla(modeloCarrito);

        formVentas.txtBuscarProducto.setText("");

        subtotalVenta = 0;
        impuestoVenta = 0;
        totalVenta = 0;

        calcularTotales();

        if (formVentas.cmbMetodoPago
                .getItemCount() > 0) {

            formVentas.cmbMetodoPago
                    .setSelectedIndex(0);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()
                == formVentas.btnBuscarProducto) {

            cargarItems();
        }

        if (e.getSource()
                == formVentas.cmbCategoriaVenta) {

            cargarItems();
        }

        if (e.getSource()
                == formVentas.btnAgregarCarrito) {

            agregarAlCarrito();
        }

        if (e.getSource()
                == formVentas.btnQuitarDelCarrito) {

            quitarDelCarrito();
        }

        if (e.getSource()
                == formVentas.btnCancelarVenta) {

            cancelarVenta();
        }

        if (e.getSource()
                == formVentas.btnCobrar) {

            cobrar();
        }
    }
}
