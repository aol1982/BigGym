package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ConsultasRutinas extends Conexion {

    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;

    public ArrayList<RutinasPOO> listarRutinas() {

        ArrayList<RutinasPOO> lista = new ArrayList<>();

        String sql = "SELECT * FROM rutinas ORDER BY Rutina_id DESC";

        try {

            con = getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {

                RutinasPOO rutina = new RutinasPOO();

                rutina.setRutina_id(rs.getInt("Rutina_id"));
                rutina.setCliente_id(rs.getInt("Cliente_id"));
                rutina.setEntrenador_id(rs.getInt("Entrenador_id"));
                rutina.setNombre(rs.getString("Nombre"));
                rutina.setObjetivo(rs.getString("Objetivo"));
                rutina.setDiasEntrenamiento(rs.getString("DiasEntrenamiento"));
                rutina.setFechaCreacion(rs.getDate("FechaCreacion"));
                rutina.setFechaFinalizacion(rs.getDate("FechaFinalizacion"));
                rutina.setObservaciones(rs.getString("Observaciones"));
                rutina.setEstado(rs.getString("Estado"));

                lista.add(rutina);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL LISTAR RUTINAS:\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return lista;
    }

    public DefaultTableModel cargarTablaRutinas() {

        String[] columnas = {
            "ID",
            "Cliente",
            "Entrenador",
            "Nombre",
            "Objetivo",
            "Fecha creación",
            "Estado"
        };

        DefaultTableModel modelo = new DefaultTableModel(
                null,
                columnas
        ) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column) {

                return false;
            }
        };

        String sql
                = "SELECT "
                + "r.Rutina_id, "
                + "CONCAT(c.Nombre, ' ', c.Apellido) AS Cliente, "
                + "CONCAT(e.Nombre, ' ', e.Apellido) AS Entrenador, "
                + "r.Nombre, "
                + "r.Objetivo, "
                + "r.FechaCreacion, "
                + "r.Estado "
                + "FROM rutinas r "
                + "INNER JOIN clientes c "
                + "ON r.Cliente_id = c.Cliente_id "
                + "INNER JOIN entrenadores e "
                + "ON r.Entrenador_id = e.Entrenador_id "
                + "ORDER BY r.Rutina_id DESC";

        try {

            con = getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {

                Object[] fila = {
                    rs.getInt("Rutina_id"),
                    rs.getString("Cliente"),
                    rs.getString("Entrenador"),
                    rs.getString("Nombre"),
                    rs.getString("Objetivo"),
                    rs.getDate("FechaCreacion"),
                    rs.getString("Estado")
                };

                modelo.addRow(fila);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL CARGAR LAS RUTINAS:\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return modelo;
    }

    public DefaultTableModel buscarRutinas(
            String buscar,
            String estado) {

        String[] columnas = {
            "ID",
            "Cliente",
            "Entrenador",
            "Nombre",
            "Objetivo",
            "Fecha creación",
            "Estado"
        };

        DefaultTableModel modelo = new DefaultTableModel(
                null,
                columnas
        ) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column) {

                return false;
            }
        };

        StringBuilder sql = new StringBuilder();

        sql.append("SELECT ");
        sql.append("r.Rutina_id, ");
        sql.append("CONCAT(c.Nombre, ' ', c.Apellido) AS Cliente, ");
        sql.append("CONCAT(e.Nombre, ' ', e.Apellido) AS Entrenador, ");
        sql.append("r.Nombre, ");
        sql.append("r.Objetivo, ");
        sql.append("r.FechaCreacion, ");
        sql.append("r.Estado ");
        sql.append("FROM rutinas r ");
        sql.append("INNER JOIN clientes c ");
        sql.append("ON r.Cliente_id = c.Cliente_id ");
        sql.append("INNER JOIN entrenadores e ");
        sql.append("ON r.Entrenador_id = e.Entrenador_id ");
        sql.append("WHERE (");
        sql.append("r.Nombre LIKE ? ");
        sql.append("OR r.Objetivo LIKE ? ");
        sql.append("OR CONCAT(c.Nombre, ' ', c.Apellido) LIKE ? ");
        sql.append("OR CONCAT(e.Nombre, ' ', e.Apellido) LIKE ?");
        sql.append(") ");

        boolean filtrarEstado
                = estado != null
                && !estado.equalsIgnoreCase("Todas")
                && !estado.equalsIgnoreCase("Todos");

        if (filtrarEstado) {
            sql.append("AND r.Estado = ? ");
        }

        sql.append("ORDER BY r.Rutina_id DESC");

        try {

            con = getConexion();
            ps = con.prepareStatement(sql.toString());

            String textoBusqueda
                    = "%"
                    + (buscar == null
                            ? ""
                            : buscar.trim())
                    + "%";

            ps.setString(1, textoBusqueda);
            ps.setString(2, textoBusqueda);
            ps.setString(3, textoBusqueda);
            ps.setString(4, textoBusqueda);

            if (filtrarEstado) {
                ps.setString(5, estado);
            }

            rs = ps.executeQuery();

            while (rs.next()) {

                Object[] fila = {
                    rs.getInt("Rutina_id"),
                    rs.getString("Cliente"),
                    rs.getString("Entrenador"),
                    rs.getString("Nombre"),
                    rs.getString("Objetivo"),
                    rs.getDate("FechaCreacion"),
                    rs.getString("Estado")
                };

                modelo.addRow(fila);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL BUSCAR RUTINAS:\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return modelo;
    }

    public int insertarRutina(
            RutinasPOO rutina) {

        String sql
                = "INSERT INTO rutinas "
                + "(Cliente_id, Entrenador_id, Nombre, Objetivo, "
                + "DiasEntrenamiento, FechaCreacion, "
                + "FechaFinalizacion, Observaciones, Estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            con = getConexion();

            ps = con.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            );

            ps.setInt(
                    1,
                    rutina.getCliente_id()
            );

            ps.setInt(
                    2,
                    rutina.getEntrenador_id()
            );

            ps.setString(
                    3,
                    rutina.getNombre()
            );

            ps.setString(
                    4,
                    rutina.getObjetivo()
            );

            ps.setString(
                    5,
                    rutina.getDiasEntrenamiento()
            );

            ps.setDate(
                    6,
                    rutina.getFechaCreacion()
            );

            if (rutina.getFechaFinalizacion() != null) {

                ps.setDate(
                        7,
                        rutina.getFechaFinalizacion()
                );

            } else {

                ps.setNull(
                        7,
                        java.sql.Types.DATE
                );
            }

            ps.setString(
                    8,
                    rutina.getObservaciones()
            );

            ps.setString(
                    9,
                    rutina.getEstado()
            );

            int filas
                    = ps.executeUpdate();

            if (filas > 0) {

                rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL CREAR LA RUTINA:\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return -1;
    }

    public boolean modificarRutina(
            RutinasPOO rutina) {

        String sql
                = "UPDATE rutinas SET "
                + "Cliente_id = ?, "
                + "Entrenador_id = ?, "
                + "Nombre = ?, "
                + "Objetivo = ?, "
                + "DiasEntrenamiento = ?, "
                + "FechaCreacion = ?, "
                + "FechaFinalizacion = ?, "
                + "Observaciones = ?, "
                + "Estado = ? "
                + "WHERE Rutina_id = ?";

        try {

            con = getConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(
                    1,
                    rutina.getCliente_id()
            );

            ps.setInt(
                    2,
                    rutina.getEntrenador_id()
            );

            ps.setString(
                    3,
                    rutina.getNombre()
            );

            ps.setString(
                    4,
                    rutina.getObjetivo()
            );

            ps.setString(
                    5,
                    rutina.getDiasEntrenamiento()
            );

            ps.setDate(
                    6,
                    rutina.getFechaCreacion()
            );

            if (rutina.getFechaFinalizacion() != null) {

                ps.setDate(
                        7,
                        rutina.getFechaFinalizacion()
                );

            } else {

                ps.setNull(
                        7,
                        java.sql.Types.DATE
                );
            }

            ps.setString(
                    8,
                    rutina.getObservaciones()
            );

            ps.setString(
                    9,
                    rutina.getEstado()
            );

            ps.setInt(
                    10,
                    rutina.getRutina_id()
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL MODIFICAR LA RUTINA:\n"
                    + ex.getMessage()
            );

            return false;

        } finally {

            cerrarConexion();
        }
    }

    public RutinasPOO buscarPorId(
            int rutinaId) {

        RutinasPOO rutina = null;

        String sql
                = "SELECT * FROM rutinas "
                + "WHERE Rutina_id = ?";

        try {

            con = getConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(
                    1,
                    rutinaId
            );

            rs = ps.executeQuery();

            if (rs.next()) {

                rutina = new RutinasPOO();

                rutina.setRutina_id(
                        rs.getInt("Rutina_id")
                );

                rutina.setCliente_id(
                        rs.getInt("Cliente_id")
                );

                rutina.setEntrenador_id(
                        rs.getInt("Entrenador_id")
                );

                rutina.setNombre(
                        rs.getString("Nombre")
                );

                rutina.setObjetivo(
                        rs.getString("Objetivo")
                );

                rutina.setDiasEntrenamiento(
                        rs.getString("DiasEntrenamiento")
                );

                rutina.setFechaCreacion(
                        rs.getDate("FechaCreacion")
                );

                rutina.setFechaFinalizacion(
                        rs.getDate("FechaFinalizacion")
                );

                rutina.setObservaciones(
                        rs.getString("Observaciones")
                );

                rutina.setEstado(
                        rs.getString("Estado")
                );
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL BUSCAR LA RUTINA:\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return rutina;
    }

    public boolean eliminarRutina(
            int rutinaId) {

        String sql
                = "DELETE FROM rutinas "
                + "WHERE Rutina_id = ?";

        try {

            con = getConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(
                    1,
                    rutinaId
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL ELIMINAR LA RUTINA:\n"
                    + ex.getMessage()
            );

            return false;

        } finally {

            cerrarConexion();
        }
    }

    
public ArrayList<EjerciciosPOO> listarEjerciciosActivos() {

    ArrayList<EjerciciosPOO> lista = new ArrayList<>();

    String sql = "SELECT "
            + "Ejercicio_id, "
            + "Nombre, "
            + "GrupoMuscular, "
            + "Descripcion, "
            + "Estado "
            + "FROM ejercicios "
            + "WHERE Estado = 1 "
            + "ORDER BY Nombre";

    try {

        con = getConexion();
        ps = con.prepareStatement(sql);
        rs = ps.executeQuery();

        while (rs.next()) {

            EjerciciosPOO ejercicio = new EjerciciosPOO();

            ejercicio.setEjercicio_id(
                    rs.getInt("Ejercicio_id")
            );

            ejercicio.setNombre(
                    rs.getString("Nombre")
            );

            ejercicio.setGrupoMuscular(
                    rs.getString("GrupoMuscular")
            );

            ejercicio.setDescripcion(
                    rs.getString("Descripcion")
            );

            ejercicio.setEstado(
                    rs.getBoolean("Estado") ? "Activo" : "Inactivo"
            );

            lista.add(ejercicio);
        }

    } catch (SQLException ex) {

        JOptionPane.showMessageDialog(
                null,
                "ERROR AL LISTAR EJERCICIOS:\n"
                + ex.getMessage()
        );

    } finally {

        cerrarConexion();
    }

    return lista;
}

    public int insertarEjercicio(
            String nombre,
            String grupoMuscular,
            String descripcion,
            String estado) {

        String sql
                = "INSERT INTO ejercicios "
                + "(Nombre, GrupoMuscular, Descripcion, Estado) "
                + "VALUES (?, ?, ?, ?)";

        try {

            con = getConexion();

            ps = con.prepareStatement(
                    sql,
                    Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(
                    1,
                    nombre
            );

            ps.setString(
                    2,
                    grupoMuscular
            );

            ps.setString(
                    3,
                    descripcion
            );

            ps.setString(
                    4,
                    estado
            );

            int filas
                    = ps.executeUpdate();

            if (filas > 0) {

                rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL CREAR EJERCICIO:\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return -1;
    }

    public boolean insertarDetalleRutina(
            int rutinaId,
            int ejercicioId,
            String diaSemana,
            int series,
            int repeticiones,
            double peso,
            int tiempoDescanso,
            String observaciones) {

        String sql
                = "INSERT INTO DetalleRutina "
                + "(Rutina_id, Ejercicio_id, DiaSemana, "
                + "Series, Repeticiones, Peso, "
                + "TiempoDescanso, Observaciones) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            con = getConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(
                    1,
                    rutinaId
            );

            ps.setInt(
                    2,
                    ejercicioId
            );

            ps.setString(
                    3,
                    diaSemana
            );

            ps.setInt(
                    4,
                    series
            );

            ps.setInt(
                    5,
                    repeticiones
            );

            ps.setDouble(
                    6,
                    peso
            );

            ps.setInt(
                    7,
                    tiempoDescanso
            );

            ps.setString(
                    8,
                    observaciones
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL GUARDAR DETALLE DE RUTINA:\n"
                    + ex.getMessage()
            );

            return false;

        } finally {

            cerrarConexion();
        }
    }

    public boolean eliminarDetallesRutina(
            int rutinaId) {

        String sql
                = "DELETE FROM DetalleRutina "
                + "WHERE Rutina_id = ?";

        try {

            con = getConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(
                    1,
                    rutinaId
            );

            ps.executeUpdate();

            return true;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL ELIMINAR DETALLES DE LA RUTINA:\n"
                    + ex.getMessage()
            );

            return false;

        } finally {

            cerrarConexion();
        }
    }

    public DefaultTableModel cargarDetallesRutina(
            int rutinaId) {

        String[] columnas = {
            "ID",
            "Ejercicio",
            "Día",
            "Series",
            "Repeticiones",
            "Peso (kg)",
            "Descanso (seg)",
            "Observaciones"
        };

        DefaultTableModel modelo
                = new DefaultTableModel(
                        null,
                        columnas
                ) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column) {

                return false;
            }
        };

        String sql
                = "SELECT "
                + "dr.Ejercicio_id, "
                + "e.Nombre AS Ejercicio, "
                + "dr.DiaSemana, "
                + "dr.Series, "
                + "dr.Repeticiones, "
                + "dr.Peso, "
                + "dr.TiempoDescanso, "
                + "dr.Observaciones "
                + "FROM DetalleRutina dr "
                + "INNER JOIN ejercicios e "
                + "ON dr.Ejercicio_id = e.Ejercicio_id "
                + "WHERE dr.Rutina_id = ? "
                + "ORDER BY dr.DetalleRutina_id";

        try {

            con = getConexion();
            ps = con.prepareStatement(sql);

            ps.setInt(
                    1,
                    rutinaId
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                Object[] fila = {
                    rs.getInt("Ejercicio_id"),
                    rs.getString("Ejercicio"),
                    rs.getString("DiaSemana"),
                    rs.getInt("Series"),
                    rs.getInt("Repeticiones"),
                    rs.getDouble("Peso"),
                    rs.getInt("TiempoDescanso"),
                    rs.getString("Observaciones")
                };

                modelo.addRow(fila);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "ERROR AL CARGAR EJERCICIOS DE LA RUTINA:\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return modelo;
    }

    private void cerrarConexion() {

        try {

            if (rs != null) {
                rs.close();
                rs = null;
            }

            if (ps != null) {
                ps.close();
                ps = null;
            }

            if (con != null) {
                con.close();
                con = null;
            }

        } catch (SQLException ex) {

            System.out.println(
                    "ERROR AL CERRAR LA CONEXIÓN: "
                    + ex.getMessage()
            );
        }
    }
}
