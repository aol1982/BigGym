package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ConsultasInventario extends Conexion {

    PreparedStatement ps = null;
    String sentenciaSQL;
    Connection con = null;
    ResultSet rs;

   public boolean crearInventario(InventarioPOO inven) {

    sentenciaSQL = "INSERT INTO Inventario "
            + "(Producto_id, Existencias, StockMinimo, "
            + "StockMaximo, FechaActualizacion) "
            + "VALUES (?, ?, ?, ?, GETDATE())";

    try {
        con = getConexion();

        ps = con.prepareStatement(sentenciaSQL);

        ps.setInt(1, inven.getProducto_id());
        ps.setInt(2, inven.getExistencias());
        ps.setInt(3, inven.getStockMinimo());

        if (inven.getStockMaximo() != null) {
            ps.setInt(4, inven.getStockMaximo());
        } else {
            ps.setNull(4, java.sql.Types.INTEGER);
        }

        int filas = ps.executeUpdate();

        if (filas > 0) {
            JOptionPane.showMessageDialog(
                    null,
                    "INVENTARIO REGISTRADO CORRECTAMENTE"
            );
            return true;
        }

        return false;

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(
                null,
                "NO SE PUDO REGISTRAR EL INVENTARIO: "
                + ex.getMessage()
        );

        return false;

    } finally {
        cerrarConexiones();
    }
}
    public ArrayList<InventarioPOO> leerTodos() {

        ArrayList<InventarioPOO> listaInventario =
                new ArrayList<>();

        sentenciaSQL = "SELECT * FROM inventario";

        

        try {
            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);
            rs = ps.executeQuery();

            while (rs.next()) {

                InventarioPOO inv = new InventarioPOO();

                inv.setInventario_id(
                        rs.getInt("Inventario_id")
                );

                inv.setProducto_id(
                        rs.getInt("Producto_id")
                );

                inv.setExistencias(
                        rs.getInt("Existencias")
                );

                inv.setStockMinimo(
                        rs.getInt("StockMinimo")
                );

                Object stockMaximo =
                        rs.getObject("StockMaximo");

                if (stockMaximo != null) {
                    inv.setStockMaximo(
                            ((Number) stockMaximo).intValue()
                    );
                } else {
                    inv.setStockMaximo(null);
                }

                inv.setFechaActualizacion(
                        rs.getTimestamp("FechaActualizacion")
                );

                listaInventario.add(inv);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO LEER EL INVENTARIO: "
                    + ex.getMessage()
            );

        } finally {
            cerrarConexiones();
        }

        return listaInventario;
    }

    public boolean buscarPorProducto(InventarioPOO inven) {

        

        sentenciaSQL = "SELECT * FROM inventario "
                + "WHERE Producto_id = ?";

        try {
            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);
            ps.setInt(1, inven.getProducto_id());

            rs = ps.executeQuery();

            if (rs.next()) {

                inven.setInventario_id(
                        rs.getInt("Inventario_id")
                );

                inven.setProducto_id(
                        rs.getInt("Producto_id")
                );

                inven.setExistencias(
                        rs.getInt("Existencias")
                );

                inven.setStockMinimo(
                        rs.getInt("StockMinimo")
                );

                Object stockMaximo =
                        rs.getObject("StockMaximo");

                if (stockMaximo != null) {
                    inven.setStockMaximo(
                            ((Number) stockMaximo).intValue()
                    );
                } else {
                    inven.setStockMaximo(null);
                }

                inven.setFechaActualizacion(
                        rs.getTimestamp("FechaActualizacion")
                );

                return true;
            }

            return false;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO BUSCAR EL INVENTARIO: "
                    + ex.getMessage()
            );

            return false;

        } finally {
            cerrarConexiones();
        }
    }

    public boolean modificarInventario(InventarioPOO inven) {

        

        sentenciaSQL = "UPDATE inventario SET "
                + "Existencias = ?, "
                + "StockMinimo = ?, "
                + "StockMaximo = ?, "
                + "FechaActualizacion = GETDATE() "
                + "WHERE Inventario_id = ?";

        try {
            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(1, inven.getExistencias());
            ps.setInt(2, inven.getStockMinimo());

            if (inven.getStockMaximo() != null) {
                ps.setInt(3, inven.getStockMaximo());
            } else {
                ps.setNull(3, Types.INTEGER);
            }

            ps.setInt(4, inven.getInventario_id());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(
                        null,
                        "INVENTARIO ACTUALIZADO CORRECTAMENTE"
                );
                return true;
            }

            return false;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO ACTUALIZAR EL INVENTARIO: "
                    + ex.getMessage()
            );

            return false;

        } finally {
            cerrarConexiones();
        }
    }

    public boolean actualizarStock(
            int productoId,
            int cantidad
    ) {

        

        sentenciaSQL = "UPDATE inventario SET "
                + "Existencias = Existencias + ?, "
                + "FechaActualizacion = GETDATE() "
                + "WHERE Producto_id = ?";

        try {
               con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(1, cantidad);
            ps.setInt(2, productoId);

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL ACTUALIZAR EL STOCK: "
                    + ex.getMessage()
            );

            return false;

        } finally {
            cerrarConexiones();
        }
    }

    public boolean eliminarInventario(
            InventarioPOO inven
    ) {

        

        sentenciaSQL = "DELETE FROM inventario "
                + "WHERE Inventario_id = ?";

        try {
            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(
                    1,
                    inven.getInventario_id()
            );

            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(
                        null,
                        "REGISTRO DE INVENTARIO ELIMINADO"
                );
                return true;
            }

            return false;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO ELIMINAR EL INVENTARIO: "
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
}