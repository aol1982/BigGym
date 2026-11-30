package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ConsultasCaja extends Conexion {

    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;
    private String sentenciaSQL;

    public CajaPOO buscarCajaAbierta() {

        CajaPOO caja = null;

        sentenciaSQL = "SELECT TOP 1 "
                + "Caja_id, "
                + "Usuario_id, "
                + "FechaApertura, "
                + "FechaCierre, "
                + "MontoInicial, "
                + "MontoFinal, "
                + "Estado, "
                + "Observaciones "
                + "FROM dbo.Cajas "
                + "WHERE Estado = 'Abierta' "
                + "ORDER BY Caja_id DESC";

        try {

            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);

            rs = ps.executeQuery();

            if (rs.next()) {

                caja = new CajaPOO();

                caja.setCaja_id(
                        rs.getInt("Caja_id")
                );

                caja.setUsuario_id(
                        rs.getInt("Usuario_id")
                );

                caja.setFechaApertura(
                        rs.getTimestamp("FechaApertura")
                );

                caja.setFechaCierre(
                        rs.getTimestamp("FechaCierre")
                );

                caja.setMontoInicial(
                        rs.getDouble("MontoInicial")
                );

                caja.setMontoFinal(
                        rs.getDouble("MontoFinal")
                );

                caja.setEstado(
                        rs.getString("Estado")
                );

                caja.setObservaciones(
                        rs.getString("Observaciones")
                );
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO CONSULTAR LA CAJA\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return caja;
    }

    public int abrirCaja(CajaPOO caja) {

        int cajaId = 0;

        sentenciaSQL = "INSERT INTO dbo.Cajas ("
                + "Usuario_id, "
                + "FechaApertura, "
                + "MontoInicial, "
                + "Estado, "
                + "Observaciones"
                + ") VALUES (?, GETDATE(), ?, 'Abierta', ?)";

        try {

            con = getConexion();

            ps = con.prepareStatement(
                    sentenciaSQL,
                    Statement.RETURN_GENERATED_KEYS
            );

            ps.setInt(
                    1,
                    caja.getUsuario_id()
            );

            ps.setDouble(
                    2,
                    caja.getMontoInicial()
            );

            ps.setString(
                    3,
                    caja.getObservaciones()
            );

            int registrado = ps.executeUpdate();

            if (registrado > 0) {

                rs = ps.getGeneratedKeys();

                if (rs.next()) {

                    cajaId = rs.getInt(1);

                    caja.setCaja_id(cajaId);
                }
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO ABRIR LA CAJA\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return cajaId;
    }

    public boolean cerrarCaja(
            int cajaId,
            double montoFinal,
            String observaciones) {

        sentenciaSQL = "UPDATE dbo.Cajas "
                + "SET FechaCierre = GETDATE(), "
                + "MontoFinal = ?, "
                + "Estado = 'Cerrada', "
                + "Observaciones = ? "
                + "WHERE Caja_id = ? "
                + "AND Estado = 'Abierta'";

        try {

            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);

            ps.setDouble(1, montoFinal);
            ps.setString(2, observaciones);
            ps.setInt(3, cajaId);

            int actualizado = ps.executeUpdate();

            return actualizado > 0;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO CERRAR LA CAJA\n"
                    + ex.getMessage()
            );

            return false;

        } finally {

            cerrarConexion();
        }
    }

    public boolean registrarMovimiento(
            MovimientosCajaPOO movimiento) {

        sentenciaSQL = "INSERT INTO dbo.MovimientosCaja("
                + "Caja_id, "
                + "Usuario_id, "
                + "Tipo, "
                + "Descripcion, "
                + "Monto, "
                + "Venta_id, "
                + "PagoMembresia_id"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {

            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(
                    1,
                    movimiento.getCaja_id()
            );

            ps.setInt(
                    2,
                    movimiento.getUsuario_id()
            );

            ps.setString(
                    3,
                    movimiento.getTipo()
            );

            ps.setString(
                    4,
                    movimiento.getDescripcion()
            );

            ps.setDouble(
                    5,
                    movimiento.getMonto()
            );

            if (movimiento.getVenta_id() == null) {

                ps.setNull(
                        6,
                        java.sql.Types.INTEGER
                );

            } else {

                ps.setInt(
                        6,
                        movimiento.getVenta_id()
                );
            }

            if (movimiento.getPagoMembresia_id() == null) {

                ps.setNull(
                        7,
                        java.sql.Types.INTEGER
                );

            } else {

                ps.setInt(
                        7,
                        movimiento.getPagoMembresia_id()
                );
            }

            int registrado = ps.executeUpdate();

            return registrado > 0;

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO REGISTRAR EL MOVIMIENTO\n"
                    + ex.getMessage()
            );

            return false;

        } finally {

            cerrarConexion();
        }
    }

    public double calcularIngresos(int cajaId) {

        double ingresos = 0;

        sentenciaSQL = "SELECT "
                + "COALESCE(SUM(Monto), 0) AS TotalIngresos "
                + "FROM dbo.MovimientosCaja "
                + "WHERE Caja_id = ? "
                + "AND Tipo IN ('Ingreso', 'Venta', 'Membresia')";

        try {

            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(1, cajaId);

            rs = ps.executeQuery();

            if (rs.next()) {

                ingresos = rs.getDouble("TotalIngresos");
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDIERON CALCULAR LOS INGRESOS\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return ingresos;
    }

    public double calcularEgresos(int cajaId) {

        double egresos = 0;

        sentenciaSQL = "SELECT "
                + "COALESCE(SUM(Monto), 0) AS TotalEgresos "
                + "FROM dbo.MovimientosCaja "
                + "WHERE Caja_id = ? "
                + "AND Tipo = 'Egreso'";

        try {

            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(
                    1,
                    cajaId
            );

            rs = ps.executeQuery();

            if (rs.next()) {

                egresos = rs.getDouble(
                        "TotalEgresos"
                );
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDIERON CALCULAR LOS EGRESOS\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return egresos;
    }

    public double calcularTotalCaja(int cajaId) {

        double total = 0;

        sentenciaSQL = "SELECT "
                + "C.MontoInicial "
                + "+ COALESCE(SUM("
                + "CASE "
                + "WHEN M.Tipo IN ('Ingreso', 'Venta', 'Membresia') "
                + "THEN M.Monto "
                + "WHEN M.Tipo = 'Egreso' "
                + "THEN -M.Monto "
                + "ELSE 0 "
                + "END"
                + "), 0) AS TotalCaja "
                + "FROM dbo.Cajas C "
                + "LEFT JOIN dbo.MovimientosCaja M "
                + "ON C.Caja_id = M.Caja_id "
                + "WHERE C.Caja_id = ? "
                + "GROUP BY C.Caja_id, C.MontoInicial";

        try {

            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(1, cajaId);

            rs = ps.executeQuery();

            if (rs.next()) {

                total = rs.getDouble("TotalCaja");
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDO CALCULAR EL TOTAL DE CAJA\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return total;
    }

    public ArrayList<MovimientosCajaPOO> listarMovimientos(
            int cajaId) {

        ArrayList<MovimientosCajaPOO> lista
                = new ArrayList<>();

        sentenciaSQL = "SELECT "
                + "M.Movimiento_id, "
                + "M.Caja_id, "
                + "M.Usuario_id, "
                + "M.Tipo, "
                + "M.Descripcion, "
                + "M.Monto, "
                + "M.FechaHora, "
                + "M.Venta_id, "
                + "M.PagoMembresia_id, "
                + "U.Usuario "
                + "FROM dbo.MovimientosCaja M "
                + "INNER JOIN dbo.Usuarios U "
                + "ON M.Usuario_id = U.Usuario_id "
                + "WHERE M.Caja_id = ? "
                + "ORDER BY M.FechaHora DESC";

        try {

            con = getConexion();

            ps = con.prepareStatement(sentenciaSQL);

            ps.setInt(
                    1,
                    cajaId
            );

            rs = ps.executeQuery();

            while (rs.next()) {

                MovimientosCajaPOO movimiento
                        = new MovimientosCajaPOO();

                movimiento.setMovimiento_id(
                        rs.getInt("Movimiento_id")
                );

                movimiento.setCaja_id(
                        rs.getInt("Caja_id")
                );

                movimiento.setUsuario_id(
                        rs.getInt("Usuario_id")
                );

                movimiento.setTipo(
                        rs.getString("Tipo")
                );

                movimiento.setDescripcion(
                        rs.getString("Descripcion")
                );

                movimiento.setMonto(
                        rs.getDouble("Monto")
                );

                movimiento.setFechaHora(
                        rs.getTimestamp("FechaHora")
                );

                int ventaId = rs.getInt(
                        "Venta_id"
                );

                if (rs.wasNull()) {

                    movimiento.setVenta_id(null);

                } else {

                    movimiento.setVenta_id(ventaId);
                }

                int pagoMembresiaId = rs.getInt(
                        "PagoMembresia_id"
                );

                if (rs.wasNull()) {

                    movimiento.setPagoMembresia_id(null);

                } else {

                    movimiento.setPagoMembresia_id(
                            pagoMembresiaId
                    );
                }

                movimiento.setUsuario(
                        rs.getString("Usuario")
                );

                lista.add(movimiento);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDIERON CARGAR LOS MOVIMIENTOS\n"
                    + ex.getMessage()
            );

        } finally {

            cerrarConexion();
        }

        return lista;
    }

    private void cerrarConexion() {

        try {

            if (rs != null && !rs.isClosed()) {
                rs.close();
            }

        } catch (SQLException ex) {

            System.out.println(
                    ex.getMessage()
            );
        }

        try {

            if (ps != null && !ps.isClosed()) {
                ps.close();
            }

        } catch (SQLException ex) {

            System.out.println(
                    ex.getMessage()
            );
        }

        try {

            if (con != null && !con.isClosed()) {
                con.close();
            }

        } catch (SQLException ex) {

            System.out.println(
                    ex.getMessage()
            );
        }

        rs = null;
        ps = null;
        con = null;
    }
}
