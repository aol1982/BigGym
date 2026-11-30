package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ConsultasClientes extends Conexion {

    PreparedStatement ps = null;
    String sentenciaSQL;
    Connection con = null;
    ResultSet rs;
    ClientesPOO cli;

    public String siguienteCodigo() {
        String codigo = "1";
        sentenciaSQL = "SELECT IFNULL(MAX(CAST(Codigo AS UNSIGNED)),0)+1 AS Siguiente FROM clientes";
        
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

    public boolean crearCliente(ClientesPOO clie) {
        
        sentenciaSQL = "INSERT INTO clientes (Codigo,Nombre,Apellido,Identidad,Telefono,Correo,Direccion,FechaIngreso,Usuario_id,Foto,Objetivo,Estado) VALUES (?,?,?,?,?,?,?,?,?,?,?,'1')";
        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            ps.setString(1, clie.getCodigo());
            ps.setString(2, clie.getNombre());
            ps.setString(3, clie.getApellido());
            ps.setString(4, clie.getIdentidad());
            ps.setString(5, clie.getTelefono());
            ps.setString(6, clie.getCorreo());
            ps.setString(7, clie.getDireccion());
            ps.setDate(8, clie.getFechaIngreso());
            if (clie.getUsuario_id() != null) {
                ps.setInt(9, clie.getUsuario_id());
            } else {
                ps.setNull(9, java.sql.Types.INTEGER);
            }
            ps.setString(10, clie.getFoto());
            ps.setString(11, clie.getObjetivo());
            ps.execute();
            return true;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "NO SE PUDO CREAR CLIENTE - CONSULTAS\n" + ex.getMessage());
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
    
    public boolean existeUsuario(int usuarioId) {
    sentenciaSQL = "SELECT Usuario_id FROM usuarios WHERE Usuario_id = ? AND Estado = '1'";
    
    try {
        con = getConexion();
        ps = con.prepareStatement(sentenciaSQL);
        ps.setInt(1, usuarioId);
        rs = ps.executeQuery();
        return rs.next();
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null,"NO SE PUDO VALIDAR EL USUARIO\n" + ex.getMessage());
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

    private ClientesPOO leerFila(ResultSet rs) throws SQLException {
        ClientesPOO c = new ClientesPOO();
        c.setCliente_id(rs.getInt("Cliente_id"));
        c.setCodigo(rs.getString("Codigo"));
        c.setNombre(rs.getString("Nombre"));
        c.setApellido(rs.getString("Apellido"));
        c.setIdentidad(rs.getString("Identidad"));
        c.setTelefono(rs.getString("Telefono"));
        c.setCorreo(rs.getString("Correo"));
        c.setDireccion(rs.getString("Direccion"));
        c.setFechaIngreso(rs.getDate("FechaIngreso"));
        c.setFoto(rs.getString("Foto"));
        int usuarioId = rs.getInt("Usuario_id");
        c.setUsuario_id(rs.wasNull() ? null : usuarioId);
        c.setObjetivo(rs.getString("Objetivo"));
        c.setEstado(rs.getString("Estado"));
        return c;
    }

    
public ArrayList<ClientesPOO> leerTodosclientes() {
    ArrayList<ClientesPOO> clientes = new ArrayList<>();

    sentenciaSQL = "SELECT * FROM clientes WHERE Estado = 1 ORDER BY Cliente_id";

    try {
        con = getConexion();
        ps = con.prepareStatement(sentenciaSQL);
        rs = ps.executeQuery();

        while (rs.next()) {
            clientes.add(leerFila(rs));
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null,
                "NO SE PUDO LEER LOS DATOS\n" + ex.getMessage());

    } finally {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    return clientes;
}

    public ArrayList<ClientesPOO> leerClientesSinUsuario() {
        ArrayList<ClientesPOO> clientes = new ArrayList<>();
        String sql = """
            SELECT *
            FROM Clientes
            WHERE Estado = 1 AND Usuario_id IS NULL
            ORDER BY Cliente_id
            """;

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultados = sentencia.executeQuery()) {

            while (resultados.next()) {
                clientes.add(leerFila(resultados));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    null,
                    "No se pudieron cargar los clientes sin usuario.\n"
                    + ex.getMessage()
            );
        }

        return clientes;
    }


    public ArrayList<ClientesPOO> buscarClientes(String texto, String objetivo) {
        ArrayList<ClientesPOO> clientes = new ArrayList<>();
        sentenciaSQL = "SELECT * FROM clientes WHERE (Nombre LIKE ? OR Apellido LIKE ? OR CONCAT(Nombre,' ',Apellido) LIKE ? OR Identidad LIKE ? OR Telefono LIKE ? OR Codigo LIKE ?) AND Estado = '1'";
        boolean filtrarObjetivo = objetivo != null && !objetivo.equals("Todos los objetivos");
        if (filtrarObjetivo) {
            sentenciaSQL += " AND Objetivo = ?";
        }
        sentenciaSQL += " ORDER BY Cliente_id";
        
        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            String filtro = "%" + (texto == null ? "" : texto.trim()) + "%";
            for (int i = 1; i <= 6; i++) {
                ps.setString(i, filtro);
            }
            if (filtrarObjetivo) {
                ps.setString(7, objetivo);
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                clientes.add(leerFila(rs));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "NO SE PUDO BUSCAR CLIENTES\n" + ex.getMessage());
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
        return clientes;
    }

   public boolean modificarCliente(ClientesPOO clie) {
    
    boolean actualizarFoto = clie.getFoto() != null && !clie.getFoto().isEmpty();
    sentenciaSQL = "UPDATE clientes SET Codigo=?, Usuario_id=?, Nombre=?, Apellido=?, Identidad=?, Telefono=?, Correo=?, Direccion=?, FechaIngreso=?, Objetivo=?" + (actualizarFoto ? ", Foto=?" : "") + " WHERE Cliente_id=?";
    try {
        con = getConexion();
        ps = con.prepareStatement(sentenciaSQL);
        ps.setString(1, clie.getCodigo());
        if (clie.getUsuario_id() != null) {
            ps.setInt(2, clie.getUsuario_id());
        } else {
            ps.setNull(2, java.sql.Types.INTEGER);
        }
        ps.setString(3, clie.getNombre());
        ps.setString(4, clie.getApellido());
        ps.setString(5, clie.getIdentidad());
        ps.setString(6, clie.getTelefono());
        ps.setString(7, clie.getCorreo());
        ps.setString(8, clie.getDireccion());
        ps.setDate(9, clie.getFechaIngreso());
        ps.setString(10, clie.getObjetivo());
        if (actualizarFoto) {
            ps.setString(11, clie.getFoto());
            ps.setInt(12, clie.getCliente_id());
        } else {
            ps.setInt(11, clie.getCliente_id());
        }
        ps.executeUpdate();
        return true;
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "NO SE PUDO ACTUALIZAR CLIENTE - CONSULTAS\n" + ex.getMessage());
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

    public boolean eliminarCliente(ClientesPOO c) {
        
        try {
            con = getConexion();
            con.setAutoCommit(false);
            if (c.getUsuario_id() != null) {
                sentenciaSQL = "UPDATE usuarios SET Estado = '0' WHERE Usuario_id = ?";
                ps = con.prepareStatement(sentenciaSQL);
                ps.setInt(1, c.getUsuario_id());
                ps.executeUpdate();
            }
            sentenciaSQL = "UPDATE clientes SET Estado = '0' WHERE Cliente_id = ?";
            ps = con.prepareStatement(sentenciaSQL);
            ps.setInt(1, c.getCliente_id());
            ps.executeUpdate();
            con.commit();
            return true;
        } catch (SQLException ex) {
            try {
                con.rollback();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
            JOptionPane.showMessageDialog(null, "NO SE PUDO ELIMINAR EL CLIENTE\n" + ex.getMessage());
            return false;
        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public ArrayList<Detalle_rutinaPOO> leerTodosDetallesRutina(int usuario_id) {

        ArrayList<Detalle_rutinaPOO> detalles = new ArrayList<>();

        sentenciaSQL = "SELECT "
                + "dr.DetalleRutina_id, "
                + "dr.Rutina_id, "
                + "r.Nombre AS RutinaNombre, "
                + "dr.Ejercicio_id, "
                + "e.Nombre AS EjercicioNombre, "
                + "e.GrupoMuscular, "
                + "dr.DiaSemana, "
                + "dr.Series, "
                + "dr.Repeticiones, "
                + "dr.Peso, "
                + "dr.TiempoDescanso, "
                + "dr.Observaciones "
                + "FROM [dbo].[DetalleRutina] dr "
                + "INNER JOIN [dbo].[Rutinas] r "
                + "ON dr.Rutina_id = r.Rutina_id "
                + "INNER JOIN [dbo].[Ejercicios] e "
                + "ON dr.Ejercicio_id = e.Ejercicio_id "
                + "INNER JOIN [dbo].[Clientes] c "
                + "ON r.Cliente_id = c.Cliente_id "
                + "WHERE c.Usuario_id = ? "
                + "AND r.Estado = 'Activa' "
                + "ORDER BY r.Nombre, dr.DetalleRutina_id";

        
        try {
            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(1, usuario_id);

            rs = ps.executeQuery();

            while (rs.next()) {

                Detalle_rutinaPOO detalle
                        = new Detalle_rutinaPOO();

                detalle.setDetalleRutina_id(
                        rs.getInt("DetalleRutina_id")
                );

                detalle.setRutina_id(
                        rs.getInt("Rutina_id")
                );

                detalle.setRutinaNombre(
                        rs.getString("RutinaNombre")
                );

                detalle.setEjercicio_id(
                        rs.getInt("Ejercicio_id")
                );

                detalle.setEjercicioNombre(
                        rs.getString("EjercicioNombre")
                );

                detalle.setGrupoMuscular(
                        rs.getString("GrupoMuscular")
                );

                detalle.setDiaSemana(
                        rs.getString("DiaSemana")
                );

                detalle.setSeries(
                        rs.getInt("Series")
                );

                detalle.setRepeticiones(
                        rs.getInt("Repeticiones")
                );

                detalle.setPeso(
                        rs.getDouble("Peso")
                );

                detalle.setTiempoDescanso(
                        rs.getInt("TiempoDescanso")
                );

                detalle.setObservaciones(
                        rs.getString("Observaciones")
                );

                detalles.add(detalle);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO LEER LOS DETALLES DE LAS RUTINAS "
                    + ex.getMessage()
            );

        } finally {

            try {

                if (con != null) {
                    con.close();
                }

            } catch (SQLException ex) {

                System.out.println(ex.getMessage());
            }
        }
        return detalles;
    }

    public ArrayList<MembresiasPOO> leerMembresiasCliente(int usuario_id) {
        ArrayList<MembresiasPOO> membresias = new ArrayList<>();
        sentenciaSQL = """
            SELECT p.Nombre AS NombrePlan,
                   m.FechaInicio,
                   m.FechaVencimiento,
                   m.Estado
            FROM [dbo].[Membresias] m
            INNER JOIN [dbo].[PlanesMembresia] p
                ON m.Plan_id = p.Plan_id
            INNER JOIN [dbo].[Clientes] c
                ON m.Cliente_id = c.Cliente_id
            WHERE c.Usuario_id = ?
            ORDER BY m.FechaInicio DESC
            """;
        
        try {
            con = getConexion();
            ps = con.prepareStatement(sentenciaSQL);
            ps.setInt(1, usuario_id);
            rs = ps.executeQuery();
            while (rs.next()) {
                MembresiasPOO membresia = new MembresiasPOO();
                membresia.setNombrePlan(rs.getString("NombrePlan"));
                membresia.setFechaInicio(rs.getDate("FechaInicio"));
                membresia.setFechaVencimiento(rs.getDate("FechaVencimiento"));
                membresia.setEstado(rs.getString("Estado"));
                membresias.add(membresia);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "NO SE PUDIERON LEER LAS MEMBRESÍAS: " + ex.getMessage());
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

}
