package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ConsultasProductos extends Conexion {

    PreparedStatement ps = null;
    String sentenciaSQL;
    Connection con = null;
    ResultSet rs;

   
public int registrarProducto(ProductosPOO producto) {

    sentenciaSQL = "INSERT INTO Productos "
            + "(Nombre, Codigo, Descripcion, PrecioCompra, PrecioVenta, "
            + "Categoria_id, Proveedor_id, Estado) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    int productoIdGenerado = -1;

    try {
        con = getConexion();

        ps = con.prepareStatement(
                sentenciaSQL,
                Statement.RETURN_GENERATED_KEYS
        );

        ps.setString(1, producto.getNombre());
        ps.setString(2, producto.getCodigo());
        ps.setString(3, producto.getDescripcion());
        ps.setDouble(4, producto.getPrecioCompra());
        ps.setDouble(5, producto.getPrecioVenta());
        ps.setInt(6, producto.getCategoria_id());

        if (producto.getProveedor_id() != null) {
            ps.setInt(7, producto.getProveedor_id());
        } else {
            ps.setNull(7, java.sql.Types.INTEGER);
        }

        ps.setBoolean(
                8,
                producto.getEstado() == null
                || "Activo".equalsIgnoreCase(producto.getEstado())
        );

        int filas = ps.executeUpdate();

        if (filas > 0) {
            rs = ps.getGeneratedKeys();

            if (rs.next()) {
                productoIdGenerado = rs.getInt(1);
            }
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(
                null,
                "NO SE PUDO REGISTRAR EL PRODUCTO: "
                + ex.getMessage()
        );

    } finally {
        cerrarConexiones();
    }

    return productoIdGenerado;
}

    public ArrayList<ProductosPOO> leerProductos() {

        ArrayList<ProductosPOO> listaProductos
                = new ArrayList<>();

        sentenciaSQL = "SELECT "
                + "p.Producto_id, "
                + "p.Nombre, "
                + "p.Codigo, "
                + "p.Descripcion, "
                + "p.PrecioCompra, "
                + "p.PrecioVenta, "
                + "p.Categoria_id, "
                + "p.Proveedor_id, "
                + "p.Estado, "
                + "c.Nombre AS CatNombre, "
                + "pr.Nombre AS ProvNombre, "
                + "COALESCE(i.Existencias, 0) AS Existencias "
                + "FROM productos p "
                + "LEFT JOIN categorias c "
                + "ON p.Categoria_id = c.Categoria_id "
                + "LEFT JOIN proveedores pr "
                + "ON p.Proveedor_id = pr.Proveedor_id "
                + "LEFT JOIN inventario i "
                + "ON p.Producto_id = i.Producto_id";

        

        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            rs = ps.executeQuery();

            while (rs.next()) {

                ProductosPOO prod = new ProductosPOO();

                prod.setProducto_id(
                        rs.getInt("Producto_id")
                );

                prod.setNombre(
                        rs.getString("Nombre")
                );

                prod.setCodigo(
                        rs.getString("Codigo")
                );

                prod.setDescripcion(
                        rs.getString("Descripcion")
                );

                prod.setPrecioCompra(
                        rs.getDouble("PrecioCompra")
                );

                prod.setPrecioVenta(
                        rs.getDouble("PrecioVenta")
                );

                prod.setCategoria_id(
                        rs.getInt("Categoria_id")
                );

                int proveedorId
                        = rs.getInt("Proveedor_id");

                if (rs.wasNull()) {
                    prod.setProveedor_id(null);
                } else {
                    prod.setProveedor_id(proveedorId);
                }

                prod.setEstado(
                        rs.getString("Estado")
                );

                prod.setCategoriaNombre(
                        rs.getString("CatNombre")
                );

                prod.setProveedorNombre(
                        rs.getString("ProvNombre")
                );

                prod.setExistencias(
                        rs.getInt("Existencias")
                );

                listaProductos.add(prod);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDIERON LEER LOS PRODUCTOS: "
                    + ex.getMessage()
            );

        } finally {
            cerrarConexiones();
        }

        return listaProductos;
    }

    public boolean modificarProducto(ProductosPOO producto) {

        

        sentenciaSQL = "UPDATE productos SET "
                + "Nombre = ?, "
                + "Codigo = ?, "
                + "Descripcion = ?, "
                + "PrecioCompra = ?, "
                + "PrecioVenta = ?, "
                + "Categoria_id = ?, "
                + "Proveedor_id = ?, "
                + "Estado = ? "
                + "WHERE Producto_id = ?";

        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getCodigo());
            ps.setString(3, producto.getDescripcion());
            ps.setDouble(4, producto.getPrecioCompra());
            ps.setDouble(5, producto.getPrecioVenta());
            ps.setInt(6, producto.getCategoria_id());

            if (producto.getProveedor_id() != null) {
                ps.setInt(7, producto.getProveedor_id());
            } else {
                ps.setNull(7, java.sql.Types.INTEGER);
            }

            ps.setBoolean(8, "Activo".equalsIgnoreCase(producto.getEstado()));
            ps.setInt(9, producto.getProducto_id());

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO ACTUALIZAR EL PRODUCTO: "
                    + ex.getMessage()
            );

            return false;

        } finally {
            cerrarConexiones();
        }
    }

    public boolean actualizarEstadoProducto(
            int productoId,
            String nuevoEstado
    ) {

        

        sentenciaSQL = "UPDATE productos "
                + "SET Estado = ? "
                + "WHERE Producto_id = ?";

        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);

            ps.setString(1, nuevoEstado);
            ps.setInt(2, productoId);

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO ACTUALIZAR EL ESTADO: "
                    + ex.getMessage()
            );

            return false;

        } finally {
            cerrarConexiones();
        }
    }

    private void cerrarConexiones() {

        try {

            if (rs != null) {
                rs.close();
            }

            if (ps != null) {
                ps.close();
            }

            if (con != null) {
                con.close();
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        rs = null;
        ps = null;
        con = null;
    }

    public boolean eliminarProducto(ProductosPOO produ) {
        

        try {
            con = getConexion();
            sentenciaSQL = "SELECT Existencias FROM productos WHERE Codigo = ?";
            ps = con.prepareStatement(sentenciaSQL);
            ps.setString(1, produ.getCodigo());
            rs = ps.executeQuery();

            if (rs.next()) {

                int existencias = rs.getInt("Existencias");

               
                if (existencias > 0) {
                    JOptionPane.showMessageDialog(
                            null,
                            "NO SE PUEDE ELIMINAR EL PRODUCTO PORQUE AÚN TIENE "
                            + existencias + " EXISTENCIAS.",
                            "NO SE PUEDE ELIMINAR",
                            JOptionPane.WARNING_MESSAGE
                    );

                    return false;
                }
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "NO SE ENCONTRÓ EL PRODUCTO.",
                        "ERROR",
                        JOptionPane.ERROR_MESSAGE
                );

                return false;
            }

            
            sentenciaSQL = "UPDATE productos SET Estado = ? WHERE Codigo = ?";
            ps = con.prepareStatement(sentenciaSQL);

            ps.setString(1, "Inactivo");
            ps.setString(2, produ.getCodigo());

            int filas = ps.executeUpdate();

            if (filas > 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "PRODUCTO ELIMINADO CORRECTAMENTE."
                );

                return true;
            }

            return false;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL ELIMINAR EL PRODUCTO:\n" + ex.getMessage(),
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE
            );

            return false;

        } finally {

            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public boolean registrarSalidaYActualizarExistencia(String codigo, int cantidad, String razon) {
        

        try {
            con = getConexion();
            con.setAutoCommit(false);

            sentenciaSQL = "SELECT p.Existencias, i.Existencias FROM productos p INNER JOIN inventario i ON p.Producto_id = i.Producto_id WHERE p.Codigo = ?";

            ps = con.prepareStatement(sentenciaSQL);
            ps.setString(1, codigo);

            rs = ps.executeQuery();

            if (!rs.next()) {
                con.rollback();
                return false;
            }

            int existenciasProductos = rs.getInt("p.Existencias");
            int existenciasInventario = rs.getInt("i.Existencias");

            int existenciasActuales = existenciasInventario;

            if (cantidad > existenciasActuales) {
                con.rollback();

                JOptionPane.showMessageDialog(null, "No puede sacar " + cantidad + " productos. Existencias actuales: " + existenciasActuales, "Existencias insuficientes", JOptionPane.WARNING_MESSAGE);

                return false;
            }

            sentenciaSQL = "INSERT INTO salidainventario (codigo, cantidad, razon) VALUES (?, ?, ?)";

            ps = con.prepareStatement(sentenciaSQL);

            ps.setString(1, codigo);
            ps.setInt(2, cantidad);
            ps.setString(3, razon);

            ps.executeUpdate();

            sentenciaSQL = "UPDATE productos SET Existencias = ? WHERE Codigo = ?";

            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(1, existenciasActuales - cantidad);
            ps.setString(2, codigo);

            ps.executeUpdate();

            sentenciaSQL = "UPDATE inventario i INNER JOIN productos p ON i.Producto_id = p.Producto_id SET i.Existencias = ? WHERE p.Codigo = ?";

            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(1, existenciasActuales - cantidad);
            ps.setString(2, codigo);

            ps.executeUpdate();

            con.commit();

            return true;

        } catch (SQLException ex) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

            JOptionPane.showMessageDialog(null, "Error al registrar la salida:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);

            return false;

        } finally {

            try {

                if (rs != null) {
                    rs.close();
                }

                if (ps != null) {
                    ps.close();
                }

                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}
