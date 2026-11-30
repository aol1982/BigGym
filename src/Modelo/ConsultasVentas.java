package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ConsultasVentas extends Conexion {

    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;
    private String sentenciaSQL;

    public ArrayList<ItemVentaPOO> buscarItemsVenta(
            String texto,
            String categoria) {

        ArrayList<ItemVentaPOO> lista = new ArrayList<>();

        if (texto == null) {
            texto = "";
        }

        if (categoria == null) {
            categoria = "Todos";
        }

        try {
            con = getConexion();

            if (!categoria.equals("Membresías")) {

                sentenciaSQL = "SELECT "
                        + "P.Producto_id, "
                        + "P.Codigo, "
                        + "P.Nombre, "
                        + "P.PrecioVenta, "
                        + "I.Existencias "
                        + "FROM productos P "
                        + "INNER JOIN inventario I "
                        + "ON P.Producto_id = I.Producto_id "
                        + "WHERE P.Estado = 1 "
                        + "AND (P.Codigo LIKE ? OR P.Nombre LIKE ?) "
                        + "ORDER BY P.Nombre";

                ps = con.prepareStatement(sentenciaSQL);
                ps.setString(1, "%" + texto + "%");
                ps.setString(2, "%" + texto + "%");

                rs = ps.executeQuery();

                while (rs.next()) {

                    ItemVentaPOO item = new ItemVentaPOO();

                    item.setTipoItem("Producto");
                    item.setProducto_id(
                            rs.getInt("Producto_id")
                    );
                    item.setPlan_id(null);
                    item.setCodigo(
                            rs.getString("Codigo")
                    );
                    item.setNombre(
                            rs.getString("Nombre")
                    );
                    item.setPrecio(
                            rs.getDouble("PrecioVenta")
                    );
                    item.setExistencias(
                            rs.getInt("Existencias")
                    );
                    item.setDuracionDias(0);

                    lista.add(item);
                }

                rs.close();
                ps.close();

                rs = null;
                ps = null;
            }

            if (categoria.equals("Todos")
                    || categoria.equals("Membresías")) {

                sentenciaSQL = "SELECT "
                        + "Plan_id, "
                        + "Nombre, "
                        + "Precio, "
                        + "DuracionDias "
                        + "FROM PlanesMembresia "
                        + "WHERE Estado = 1 "
                        + "AND Nombre LIKE ? "
                        + "ORDER BY Nombre";

                ps = con.prepareStatement(sentenciaSQL);
                ps.setString(1, "%" + texto + "%");

                rs = ps.executeQuery();

                while (rs.next()) {

                    ItemVentaPOO item = new ItemVentaPOO();

                    item.setTipoItem("Membresia");
                    item.setProducto_id(null);
                    item.setPlan_id(
                            rs.getInt("Plan_id")
                    );
                    item.setCodigo(
                            "MEM-" + rs.getInt("Plan_id")
                    );
                    item.setNombre(
                            rs.getString("Nombre")
                    );
                    item.setPrecio(
                            rs.getDouble("Precio")
                    );
                    item.setExistencias(null);
                    item.setDuracionDias(
                            rs.getInt("DuracionDias")
                    );

                    lista.add(item);
                }
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDIERON CARGAR LOS ARTÍCULOS\n"
                    + ex.getMessage()
            );

        } finally {
            cerrarConexion();
        }

        return lista;
    }

    public Integer buscarClientePorUsuario(int usuarioId) {

        Integer clienteId = null;

        sentenciaSQL = "SELECT Cliente_id "
                + "FROM clientes "
                + "WHERE Usuario_id = ? "
                + "AND Estado = 'Activo'";

        try {
            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);
            ps.setInt(1, usuarioId);

            rs = ps.executeQuery();

            if (rs.next()) {
                clienteId = rs.getInt("Cliente_id");
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL BUSCAR CLIENTE\n"
                    + ex.getMessage()
            );

        } finally {
            cerrarConexion();
        }

        return clienteId;
    }
    
    public boolean existeClienteActivo(int clienteId) {

    boolean existe = false;

    sentenciaSQL = "SELECT Cliente_id "
            + "FROM clientes "
            + "WHERE Cliente_id = ? "
            + "AND Estado = 'Activo'";

    try {

        con = getConexion();

        ps = con.prepareStatement(sentenciaSQL);

        ps.setInt(
                1,
                clienteId
        );

        rs = ps.executeQuery();

        if (rs.next()) {
            existe = true;
        }

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(
                null,
                "ERROR AL CONSULTAR EL CLIENTE\n"
                + ex.getMessage()
        );

    } finally {

        cerrarConexion();
    }

    return existe;
}

    public int consultarExistencias(int productoId) {

        int existencias = 0;

        sentenciaSQL = "SELECT Existencias "
                + "FROM inventario "
                + "WHERE Producto_id = ?";

        try {
            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);
            ps.setInt(1, productoId);

            rs = ps.executeQuery();

            if (rs.next()) {
                existencias = rs.getInt("Existencias");
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDIERON CONSULTAR LAS EXISTENCIAS\n"
                    + ex.getMessage()
            );

        } finally {
            cerrarConexion();
        }

        return existencias;
    }

    
public boolean registrarVenta(
        VentasPOO venta,
        ArrayList<Detalle_ventasPOO> detalles) {

    String sqlBuscarCliente
            = "SELECT Cliente_id "
            + "FROM dbo.Clientes "
            + "WHERE Usuario_id = ? "
            + "AND Estado = 1";

    String sqlVenta
            = "INSERT INTO dbo.Ventas ("
            + "Cliente_id, Usuario_id, Caja_id, "
            + "Subtotal, Impuesto, Descuento, Total, "
            + "TipoPago, Estado"
            + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    String sqlDetalle
            = "INSERT INTO dbo.DetalleVentas ("
            + "Venta_id, Producto_id, Plan_id, "
            + "TipoItem, Cantidad, PrecioUnitario, Subtotal"
            + ") VALUES (?, ?, ?, ?, ?, ?, ?)";

    String sqlExistencias
            = "SELECT Existencias "
            + "FROM dbo.Inventario WITH (UPDLOCK, HOLDLOCK) "
            + "WHERE Producto_id = ?";

    String sqlInventario
            = "UPDATE dbo.Inventario "
            + "SET Existencias = Existencias - ?, "
            + "FechaActualizacion = GETDATE() "
            + "WHERE Producto_id = ? "
            + "AND Existencias >= ?";

    String sqlBuscarPlan
            = "SELECT Precio, DuracionDias "
            + "FROM dbo.PlanesMembresia "
            + "WHERE Plan_id = ? "
            + "AND Estado = 1";

    String sqlCrearMembresia
            = "INSERT INTO dbo.Membresias ("
            + "Cliente_id, Plan_id, FechaInicio, "
            + "FechaVencimiento, PrecioPagado, Estado"
            + ") VALUES (?, ?, CAST(GETDATE() AS DATE), "
            + "DATEADD(DAY, ?, CAST(GETDATE() AS DATE)), "
            + "?, 'Activa')";

    String sqlVerificarCaja
            = "SELECT Caja_id "
            + "FROM dbo.Cajas WITH (UPDLOCK, HOLDLOCK) "
            + "WHERE Caja_id = ? "
            + "AND Estado = 'Abierta'";

    String sqlMovimientoCaja
            = "INSERT INTO dbo.MovimientosCaja ("
            + "Caja_id, Usuario_id, Tipo, Descripcion, "
            + "Monto, FechaHora, Venta_id, PagoMembresia_id"
            + ") VALUES (?, ?, ?, ?, ?, GETDATE(), ?, ?)";

    if (venta == null) {

        JOptionPane.showMessageDialog(
                null,
                "No se recibieron los datos de la venta"
        );

        return false;
    }

    if (detalles == null || detalles.isEmpty()) {

        JOptionPane.showMessageDialog(
                null,
                "La venta no contiene artículos"
        );

        return false;
    }

    if (venta.getCaja_id() <= 0) {

        JOptionPane.showMessageDialog(
                null,
                "No existe una caja válida para registrar la venta"
        );

        return false;
    }

    try {

        con = getConexion();

        con.setAutoCommit(false);

        // ========================================
        // 1. VERIFICAR CAJA ABIERTA
        // ========================================
        ps = con.prepareStatement(sqlVerificarCaja);

        ps.setInt(1, venta.getCaja_id());

        rs = ps.executeQuery();

        if (!rs.next()) {

            throw new SQLException(
                    "La caja asignada no existe o está cerrada"
            );
        }

        rs.close();
        ps.close();

        rs = null;
        ps = null;

        // ========================================
        // 2. BUSCAR CLIENTE ASOCIADO
        // ========================================
        if (venta.getCliente_id() == null) {

            ps = con.prepareStatement(sqlBuscarCliente);

            ps.setInt(1, venta.getUsuario_id());

            rs = ps.executeQuery();

            if (rs.next()) {

                venta.setCliente_id(
                        rs.getInt("Cliente_id")
                );
            }

            rs.close();
            ps.close();

            rs = null;
            ps = null;
        }

        // ========================================
        // 3. REGISTRAR VENTA
        // ========================================
        ps = con.prepareStatement(
                sqlVenta,
                Statement.RETURN_GENERATED_KEYS
        );

        if (venta.getCliente_id() == null) {

            ps.setNull(1, Types.INTEGER);

        } else {

            ps.setInt(1, venta.getCliente_id());
        }

        ps.setInt(2, venta.getUsuario_id());
        ps.setInt(3, venta.getCaja_id());

        ps.setDouble(4, venta.getSubtotal());
        ps.setDouble(5, venta.getImpuesto());
        ps.setDouble(6, venta.getDescuento());
        ps.setDouble(7, venta.getTotal());

        ps.setString(8, venta.getTipoPago());
        ps.setString(9, venta.getEstado());

        int ventaRegistrada = ps.executeUpdate();

        if (ventaRegistrada == 0) {

            throw new SQLException(
                    "No se pudo registrar la venta"
            );
        }

        rs = ps.getGeneratedKeys();

        if (!rs.next()) {

            throw new SQLException(
                    "No se pudo obtener el número de venta"
            );
        }

        int ventaId = rs.getInt(1);

        venta.setVenta_id(ventaId);

        rs.close();
        ps.close();

        rs = null;
        ps = null;

        // ========================================
        // 4. REGISTRAR DETALLES
        // ========================================
        for (Detalle_ventasPOO detalle : detalles) {

            if (detalle.getTipoItem() == null) {

                throw new SQLException(
                        "Uno de los artículos no tiene tipo"
                );
            }

            if (detalle.getCantidad() <= 0) {

                throw new SQLException(
                        "La cantidad debe ser mayor que cero"
                );
            }

            // ====================================
            // VALIDAR PRODUCTO
            // ====================================
            if (detalle.getTipoItem().equals("Producto")) {

                if (detalle.getProducto_id() == null) {

                    throw new SQLException(
                            "El producto no tiene un ID válido"
                    );
                }

                ps = con.prepareStatement(sqlExistencias);

                ps.setInt(
                        1,
                        detalle.getProducto_id()
                );

                rs = ps.executeQuery();

                if (!rs.next()) {

                    throw new SQLException(
                            "El producto "
                            + detalle.getNombreItem()
                            + " no tiene registro de inventario"
                    );
                }

                int existencias = rs.getInt("Existencias");

                rs.close();
                ps.close();

                rs = null;
                ps = null;

                if (detalle.getCantidad() > existencias) {

                    throw new SQLException(
                            "No hay suficientes existencias para "
                            + detalle.getNombreItem()
                            + "\nDisponibles: "
                            + existencias
                    );
                }

            } else if (detalle.getTipoItem()
                    .equals("Membresia")) {

                // ====================================
                // VALIDAR MEMBRESÍA
                // ====================================
                if (detalle.getPlan_id() == null) {

                    throw new SQLException(
                            "La membresía no tiene un plan válido"
                    );
                }

                if (venta.getCliente_id() == null) {

                    throw new SQLException(
                            "Para comprar una membresía "
                            + "se necesita un cliente válido"
                    );
                }

                detalle.setCantidad(1);

            } else {

                throw new SQLException(
                        "Tipo de artículo no válido: "
                        + detalle.getTipoItem()
                );
            }

            // ====================================
            // GUARDAR DETALLE
            // ====================================
            detalle.setVenta_id(ventaId);

            ps = con.prepareStatement(sqlDetalle);

            ps.setInt(1, detalle.getVenta_id());

            if (detalle.getProducto_id() == null) {

                ps.setNull(2, Types.INTEGER);

            } else {

                ps.setInt(2, detalle.getProducto_id());
            }

            if (detalle.getPlan_id() == null) {

                ps.setNull(3, Types.INTEGER);

            } else {

                ps.setInt(3, detalle.getPlan_id());
            }

            ps.setString(4, detalle.getTipoItem());
            ps.setInt(5, detalle.getCantidad());

            ps.setDouble(
                    6,
                    detalle.getPrecioUnitario()
            );

            ps.setDouble(
                    7,
                    detalle.getSubtotal()
            );

            int detalleRegistrado = ps.executeUpdate();

            ps.close();
            ps = null;

            if (detalleRegistrado == 0) {

                throw new SQLException(
                        "No se pudo registrar "
                        + detalle.getNombreItem()
                );
            }

            // ====================================
            // DESCONTAR INVENTARIO
            // ====================================
            if (detalle.getTipoItem().equals("Producto")) {

                ps = con.prepareStatement(sqlInventario);

                ps.setInt(1, detalle.getCantidad());

                ps.setInt(
                        2,
                        detalle.getProducto_id()
                );

                ps.setInt(3, detalle.getCantidad());

                int inventarioActualizado
                        = ps.executeUpdate();

                ps.close();
                ps = null;

                if (inventarioActualizado == 0) {

                    throw new SQLException(
                            "No se pudo actualizar el inventario de "
                            + detalle.getNombreItem()
                    );
                }

            } else if (detalle.getTipoItem()
                    .equals("Membresia")) {

                // ====================================
                // CONSULTAR PLAN
                // ====================================
                ps = con.prepareStatement(sqlBuscarPlan);

                ps.setInt(1, detalle.getPlan_id());

                rs = ps.executeQuery();

                if (!rs.next()) {

                    throw new SQLException(
                            "El plan de membresía no existe "
                            + "o está inactivo"
                    );
                }

                int duracionDias
                        = rs.getInt("DuracionDias");

                rs.close();
                ps.close();

                rs = null;
                ps = null;

                // ====================================
                // CREAR MEMBRESÍA
                // ====================================
                ps = con.prepareStatement(sqlCrearMembresia);

                ps.setInt(1, venta.getCliente_id());
                ps.setInt(2, detalle.getPlan_id());
                ps.setInt(3, duracionDias);

                ps.setDouble(
                        4,
                        detalle.getPrecioUnitario()
                );

                int membresiaCreada = ps.executeUpdate();

                ps.close();
                ps = null;

                if (membresiaCreada == 0) {

                    throw new SQLException(
                            "No se pudo activar la membresía "
                            + detalle.getNombreItem()
                    );
                }
            }
        }

        // ========================================
        // 5. REGISTRAR MOVIMIENTO DE CAJA
        // ========================================
        ps = con.prepareStatement(sqlMovimientoCaja);

        ps.setInt(1, venta.getCaja_id());
        ps.setInt(2, venta.getUsuario_id());
        ps.setString(3, "Ingreso");

        ps.setString(
                4,
                "Venta #" + ventaId
                + " - Pago: " + venta.getTipoPago()
        );

        ps.setDouble(5, venta.getTotal());

        ps.setInt(6, ventaId);

        ps.setNull(7, Types.INTEGER);

        int movimientoRegistrado = ps.executeUpdate();

        ps.close();
        ps = null;

        if (movimientoRegistrado == 0) {

            throw new SQLException(
                    "No se pudo registrar el movimiento de caja"
            );
        }

        // ========================================
        // 6. CONFIRMAR TRANSACCIÓN
        // ========================================
        con.commit();

        JOptionPane.showMessageDialog(
                null,
                "VENTA REGISTRADA CORRECTAMENTE\n"
                + "NÚMERO DE VENTA: " + ventaId
        );

        return true;

    } catch (SQLException ex) {

        if (con != null) {

            try {

                con.rollback();

            } catch (SQLException errorRollback) {

                System.out.println(
                        "Error al revertir la venta: "
                        + errorRollback.getMessage()
                );
            }
        }

        JOptionPane.showMessageDialog(
                null,
                "NO SE PUDO REGISTRAR LA VENTA\n"
                + ex.getMessage()
        );

        return false;

    } finally {

        if (con != null) {

            try {

                con.setAutoCommit(true);

            } catch (SQLException ex) {

                System.out.println(ex.getMessage());
            }
        }

        cerrarConexion();
    }
}


    private void cerrarConexion() {

        try {
            if (rs != null && !rs.isClosed()) {
                rs.close();
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        try {
            if (ps != null && !ps.isClosed()) {
                ps.close();
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        try {
            if (con != null && !con.isClosed()) {
                con.close();
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        rs = null;
        ps = null;
        con = null;
    }
}