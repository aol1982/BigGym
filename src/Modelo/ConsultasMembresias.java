
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ConsultasMembresias extends Conexion {

    PreparedStatement ps = null;
    String sentenciaSQL;
    Connection con = null;
    ResultSet rs;

    private MembresiasPOO leerFila(ResultSet rs) throws SQLException {
        MembresiasPOO m = new MembresiasPOO();
        m.setMembresia_id(rs.getInt("Membresia_id"));
        m.setCliente_id(rs.getInt("Cliente_id"));
        m.setPlan_id(rs.getInt("Plan_id"));
        m.setFechaInicio(rs.getDate("FechaInicio"));
        m.setFechaVencimiento(rs.getDate("FechaVencimiento"));
        m.setPrecioPagado(rs.getDouble("PrecioPagado"));
        m.setEstado(rs.getString("Estado"));
        m.setNombreCliente(rs.getString("NombreCliente"));
        m.setNombrePlan(rs.getString("NombrePlan"));

        return m;
    }

    public boolean crearMembresia(MembresiasPOO mem) {

        sentenciaSQL = "INSERT INTO membresias "
                + "(Cliente_id, Plan_id, FechaInicio, FechaVencimiento, PrecioPagado, Estado) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(1, mem.getCliente_id());
            ps.setInt(2, mem.getPlan_id());
            ps.setDate(3, mem.getFechaInicio());
            ps.setDate(4, mem.getFechaVencimiento());
            ps.setDouble(5, mem.getPrecioPagado());
            ps.setString(6, mem.getEstado());

            ps.executeUpdate();
            return true;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "NO SE PUDO CREAR MEMBRESIA - CONSULTAS\n"
                    + ex.getMessage());
            return false;

        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public ArrayList<MembresiasPOO> buscarMembresias(String texto, String estado) {

        ArrayList<MembresiasPOO> membresias = new ArrayList<>();

        sentenciaSQL = "SELECT m.*, "
                + "CONCAT(c.Nombre, ' ', c.Apellido) AS NombreCliente, "
                + "p.Nombre AS NombrePlan "
                + "FROM membresias m "
                + "INNER JOIN clientes c ON m.Cliente_id = c.Cliente_id "
                + "INNER JOIN PlanesMembresia p ON m.Plan_id = p.Plan_id "
                + "WHERE (c.Nombre LIKE ? "
                + "OR c.Apellido LIKE ? "
                + "OR CONCAT(c.Nombre, ' ', c.Apellido) LIKE ? "
                + "OR c.Identidad LIKE ? "
                + "OR p.Nombre LIKE ?)";

        boolean filtrarEstado =
                estado != null && !estado.equals("Todos los estados");

        if (filtrarEstado) {
            sentenciaSQL += " AND m.Estado = ?";
        }

        sentenciaSQL += " ORDER BY m.Membresia_id";

        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);

            String filtro = "%"
                    + (texto == null ? "" : texto.trim())
                    + "%";

            for (int i = 1; i <= 5; i++) {
                ps.setString(i, filtro);
            }

            if (filtrarEstado) {
                ps.setString(6, estado);
            }
            System.out.println("SQL MEMBRESIAS: " + sentenciaSQL);
            System.out.println("ESTADO FILTRO: " + estado);
            rs = ps.executeQuery();

            while (rs.next()) {
                membresias.add(leerFila(rs));
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "NO SE PUDO LEER LOS DATOS\n"
                    + ex.getMessage());

        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return membresias;
    }

    public boolean modificarMembresia(MembresiasPOO mem) {

        sentenciaSQL = "UPDATE membresias SET "
                + "Cliente_id=?, "
                + "Plan_id=?, "
                + "FechaInicio=?, "
                + "FechaVencimiento=?, "
                + "PrecioPagado=?, "
                + "Estado=? "
                + "WHERE Membresia_id=?";

        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(1, mem.getCliente_id());
            ps.setInt(2, mem.getPlan_id());
            ps.setDate(3, mem.getFechaInicio());
            ps.setDate(4, mem.getFechaVencimiento());
            ps.setDouble(5, mem.getPrecioPagado());
            ps.setString(6, mem.getEstado());
            ps.setInt(7, mem.getMembresia_id());

            ps.executeUpdate();
            return true;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "NO SE PUDO ACTUALIZAR MEMBRESIA - CONSULTAS\n"
                    + ex.getMessage());
            return false;

        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public boolean eliminarMembresia(MembresiasPOO mem) {

        sentenciaSQL = "UPDATE membresias "
                + "SET Estado = 'Cancelada' "
                + "WHERE Membresia_id = ?";

        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(1, mem.getMembresia_id());
            ps.executeUpdate();

            return true;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "NO SE PUDO ELIMINAR LA MEMBRESIA\n"
                    + ex.getMessage());
            return false;

        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public ArrayList<PlanesMembresiaPOO> listarPlanes() {

        ArrayList<PlanesMembresiaPOO> planes = new ArrayList<>();

        sentenciaSQL = "SELECT Plan_id, Nombre, Precio, DuracionDias "
                + "FROM PlanesMembresia "
                + "WHERE Estado = 1 "
                + "ORDER BY Plan_id";

        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);

            rs = ps.executeQuery();

            while (rs.next()) {

                PlanesMembresiaPOO p = new PlanesMembresiaPOO();

                p.setPlan_id(rs.getInt("Plan_id"));
                p.setNombre(rs.getString("Nombre"));
                p.setPrecio(rs.getDouble("Precio"));
                p.setDuracionDias(rs.getInt("DuracionDias"));

                planes.add(p);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "NO SE PUDO LEER LOS PLANES\n"
                    + ex.getMessage());

        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }

        return planes;
    }
}
