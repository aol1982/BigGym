package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ConsultasEntrenadores extends Conexion {

    PreparedStatement ps = null;
    String sentenciaSQL;
    Connection con = null;
    ResultSet rs;

    private EntrenadoresPOO leerFila(ResultSet rs) throws SQLException {
        EntrenadoresPOO e = new EntrenadoresPOO();
        e.setEntrenador_id(rs.getInt("Entrenador_id"));
        e.setCodigo(rs.getString("Codigo"));
        e.setNombre(rs.getString("Nombre"));
        e.setApellido(rs.getString("Apellido"));
        e.setIdentidad(rs.getString("Identidad"));
        e.setTelefono(rs.getString("Telefono"));
        e.setCorreo(rs.getString("Correo"));
        e.setDireccion(rs.getString("Direccion"));
        e.setEspecialidad(rs.getString("Especialidad"));
        e.setFechaContratacion(rs.getDate("FechaContratacion"));
        e.setEstado(rs.getString("Estado"));
        int usuarioId = rs.getInt("Usuario_id");
        e.setUsuario_id(rs.wasNull() ? null : usuarioId);
        return e;
    }


    public String siguienteCodigo() {
        String codigo = "1";
        sentenciaSQL = "SELECT ISNULL(MAX(CAST(Codigo AS INT)),0)+1 AS Siguiente FROM entrenadores";
        
        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            rs = ps.executeQuery();
            if (rs.next()) {
                codigo = String.valueOf(rs.getInt("Siguiente"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "NO SE PUDO GENERAR EL CODIGO\n" + ex.getMessage());
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
        return codigo;
    }

    public boolean crearEntrenador(EntrenadoresPOO ent) {
        
        sentenciaSQL = "INSERT INTO entrenadores (Codigo,Nombre,Apellido,Identidad,Telefono,Correo,Direccion,Especialidad,FechaContratacion,Estado,Usuario_id) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            ps.setString(1, ent.getCodigo());
            ps.setString(2, ent.getNombre());
            ps.setString(3, ent.getApellido());
            ps.setString(4, ent.getIdentidad());
            ps.setString(5, ent.getTelefono());
            ps.setString(6, ent.getCorreo());
            ps.setString(7, ent.getDireccion());
            ps.setString(8, ent.getEspecialidad());
            ps.setDate(9, ent.getFechaContratacion());
            ps.setBoolean(10, "Activo".equalsIgnoreCase(ent.getEstado()));
            if (ent.getUsuario_id() != null) {
                ps.setInt(11, ent.getUsuario_id());
            } else {
                ps.setNull(11, java.sql.Types.INTEGER);
            }
            ps.execute();
            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "NO SE PUDO CREAR ENTRENADOR - CONSULTAS\n" + ex.getMessage());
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

    public ArrayList<EntrenadoresPOO> leerTodosentrenadores() {
        ArrayList<EntrenadoresPOO> entrenadores = new ArrayList<>();
        sentenciaSQL = "SELECT * FROM entrenadores ORDER BY Entrenador_id";
        
        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            rs = ps.executeQuery();
            while (rs.next()) {
                entrenadores.add(leerFila(rs));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "NO SE PUDO LEER LOS DATOS " + ex.getMessage());
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
        return entrenadores;
    }

    
    public ArrayList<EntrenadoresPOO> buscarEntrenadores(String texto, String estado) {
        ArrayList<EntrenadoresPOO> entrenadores = new ArrayList<>();

        sentenciaSQL = "SELECT * FROM entrenadores "
                + "WHERE (Nombre LIKE ? "
                + "OR Apellido LIKE ? "
                + "OR CONCAT(Nombre,' ',Apellido) LIKE ? "
                + "OR Identidad LIKE ? "
                + "OR Telefono LIKE ? "
                + "OR Codigo LIKE ? "
                + "OR Especialidad LIKE ?)";

        boolean filtrarEstado = estado != null
                && !estado.equals("Todos los estados");

        if (filtrarEstado) {
            sentenciaSQL += " AND Estado = ?";
        }

        sentenciaSQL += " ORDER BY Entrenador_id";

        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);

            String filtro = "%"
                    + (texto == null ? "" : texto.trim())
                    + "%";

            for (int i = 1; i <= 7; i++) {
                ps.setString(i, filtro);
            }

            if (filtrarEstado) {
                ps.setBoolean(8, "Activo".equalsIgnoreCase(estado));
            }

            rs = ps.executeQuery();

            while (rs.next()) {
                entrenadores.add(leerFila(rs));
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "NO SE PUDO BUSCAR ENTRENADORES\n"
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

        return entrenadores;
    }


    public boolean modificarEntrenador(EntrenadoresPOO ent) {
        
        sentenciaSQL = "UPDATE entrenadores SET Codigo=?, Nombre=?, Apellido=?, Identidad=?, Telefono=?, Correo=?, Direccion=?, Especialidad=?, FechaContratacion=?, Estado=? WHERE Entrenador_id=?";
        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            ps.setString(1, ent.getCodigo());
            ps.setString(2, ent.getNombre());
            ps.setString(3, ent.getApellido());
            ps.setString(4, ent.getIdentidad());
            ps.setString(5, ent.getTelefono());
            ps.setString(6, ent.getCorreo());
            ps.setString(7, ent.getDireccion());
            ps.setString(8, ent.getEspecialidad());
            ps.setDate(9, ent.getFechaContratacion());
            ps.setBoolean(10, "Activo".equalsIgnoreCase(ent.getEstado()));
            ps.setInt(11, ent.getEntrenador_id());
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "NO SE PUDO ACTUALIZAR ENTRENADOR\n" + ex.getMessage());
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

    public boolean eliminarEntrenador(EntrenadoresPOO ent) {
        
        sentenciaSQL = "UPDATE entrenadores SET Estado = '0' WHERE Entrenador_id = ?";
        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            ps.setInt(1, ent.getEntrenador_id());
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "NO SE PUDO ELIMINAR EL ENTRENADOR\n" + ex.getMessage());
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

}
