package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author angel
 */
public class ConsultasProveedores extends Conexion {
    PreparedStatement ps = null;
    String sentenciaSQL;
    Connection con = null;
    ResultSet rs;
    ProveedoresPOO prov;

    public boolean registrarProveedor(ProveedoresPOO p) {
        sentenciaSQL = "INSERT INTO proveedores (Nombre, RTN, Telefono, Correo, Direccion, Estado) VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getRTN());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getCorreo());
            ps.setString(5, p.getDireccion());
            ps.setString(6, p.getEstado());
            ps.execute();
            JOptionPane.showMessageDialog(null, "PROVEEDOR REGISTRADO CORRECTAMENTE");
            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "ERROR AL REGISTRAR PROVEEDOR" + ex.getMessage());
            return false;
        } finally {
            cerrarConexiones();
        }
    }

    public ArrayList<ProveedoresPOO> leerProveedores() {
        ArrayList<ProveedoresPOO> listaProveedores = new ArrayList<>();
        sentenciaSQL = "SELECT * FROM proveedores";
        
        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            rs = ps.executeQuery();

            while (rs.next()) {
                prov = new ProveedoresPOO();
                prov.setProveedor_id(rs.getInt("Proveedor_id"));
                prov.setNombre(rs.getString("Nombre"));
                prov.setRTN(rs.getString("RTN"));
                prov.setTelefono(rs.getString("Telefono"));
                prov.setCorreo(rs.getString("Correo"));
                prov.setDireccion(rs.getString("Direccion"));
                prov.setEstado(rs.getString("Estado"));
                listaProveedores.add(prov);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "NO SE PUDIERON LEER LOS PROVEEDORES" + ex.getMessage());
        } finally {
            cerrarConexiones();
        }
        return listaProveedores;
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
    }
}