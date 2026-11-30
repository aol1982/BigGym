
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.security.spec.KeySpec;
import java.util.ArrayList;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class ConsultasUsuarios extends Conexion {

    private static final int ITERACIONES = 600000;
    private static final int LONGITUD_HASH = 256;
    private static final int LONGITUD_SALT = 16;
    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";

    private String generarHash(String contrasena) throws Exception {

        byte[] salt = new byte[LONGITUD_SALT];
        new SecureRandom().nextBytes(salt);

        byte[] hash = derivarClave(contrasena, salt, ITERACIONES);

        return "PBKDF2$" + ITERACIONES + "$"
                + Base64.getEncoder().encodeToString(salt)
                + "$"
                + Base64.getEncoder().encodeToString(hash);
    }

    private byte[] derivarClave(
            String contrasena, byte[] salt, int iteraciones)
            throws Exception {

        KeySpec spec = new PBEKeySpec(
                contrasena.toCharArray(),
                salt,
                iteraciones,
                LONGITUD_HASH
        );

        return SecretKeyFactory.getInstance(ALGORITMO)
                .generateSecret(spec)
                .getEncoded();
    }

    private boolean verificarContrasena(
            String contrasena, String hashGuardado) {

        try {
            if (contrasena == null || hashGuardado == null) {
                return false;
            }

            String[] partes = hashGuardado.split("\\$");

            if (partes.length != 4
                    || !partes[0].equals("PBKDF2")) {
                return false;
            }

            int iteraciones = Integer.parseInt(partes[1]);

            if (iteraciones < 10000 || iteraciones > 2000000) {
                return false;
            }

            byte[] salt = Base64.getDecoder().decode(partes[2]);
            byte[] hashOriginal =
                    Base64.getDecoder().decode(partes[3]);

            byte[] hashCalculado =
                    derivarClave(contrasena, salt, iteraciones);

            return MessageDigest.isEqual(
                    hashOriginal, hashCalculado
            );

        } catch (Exception e) {
            return false;
        }
    }

    private boolean estadoActivo(String estado) {
        return estado != null
                && (estado.equalsIgnoreCase("Activo")
                || estado.equalsIgnoreCase("Activa")
                || estado.equalsIgnoreCase("true")
                || estado.equals("1"));
    }

    private UsuariosPOO mapearUsuario(ResultSet rs)
            throws SQLException {

        UsuariosPOO usuario = new UsuariosPOO();

        usuario.setUsuario_id(rs.getInt("Usuario_id"));
        usuario.setUsuario(rs.getString("Usuario"));
        usuario.setRol_id(rs.getInt("Rol_id"));
        usuario.setRol(rs.getString("Rol"));
        usuario.setEstado(
                rs.getBoolean("Estado") ? "Activo" : "Inactivo"
        );

        return usuario;
    }

    public UsuariosPOO iniciarsesion(
            String usuario, String contraseña) {

        String sql = """
            SELECT u.Usuario_id, u.Usuario,
                   u.ContrasenaHash, u.Rol_id,
                   u.Estado, r.Nombre AS Rol
            FROM Usuarios u
            INNER JOIN Roles r ON u.Rol_id = r.Rol_id
            WHERE u.Usuario = ? AND u.Estado = 1
            """;

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()
                        && verificarContrasena(
                                contraseña,
                                rs.getString("ContrasenaHash"))) {

                    return mapearUsuario(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al iniciar sesión: "
                    + e.getMessage());
        }

        return null;
    }

    public boolean crearUsuario(UsuariosPOO usu) {
        return crearUsuario(usu, null);
    }

    public boolean crearUsuario(UsuariosPOO usu, Integer clienteId) {
        if ((usu.getRol_id() == 3 && clienteId == null)
                || (usu.getRol_id() != 3 && clienteId != null)) {
            System.err.println(
                    "El rol Cliente requiere un cliente sin usuario asociado."
            );
            return false;
        }

        String insertarUsuario = """
            INSERT INTO Usuarios
                (Usuario, ContrasenaHash, Rol_id, Estado)
            OUTPUT INSERTED.Usuario_id
            VALUES (?, ?, ?, ?)
            """;
        String asociarCliente = """
            UPDATE Clientes
            SET Usuario_id = ?
            WHERE Cliente_id = ?
              AND Estado = 1
              AND Usuario_id IS NULL
            """;

        try {
            String hash = generarHash(usu.getContrasenia());

            try (Connection con = Conexion.getConexion()) {
                con.setAutoCommit(false);

                try {
                    int usuarioId;
                    try (PreparedStatement ps =
                            con.prepareStatement(insertarUsuario)) {
                        ps.setString(1, usu.getUsuario());
                        ps.setString(2, hash);
                        ps.setInt(3, usu.getRol_id());
                        ps.setBoolean(4, estadoActivo(usu.getEstado()));

                        try (ResultSet rs = ps.executeQuery()) {
                            if (!rs.next()) {
                                throw new SQLException(
                                        "No se pudo obtener el ID del usuario creado."
                                );
                            }
                            usuarioId = rs.getInt(1);
                        }
                    }

                    if (clienteId != null) {
                        try (PreparedStatement ps =
                                con.prepareStatement(asociarCliente)) {
                            ps.setInt(1, usuarioId);
                            ps.setInt(2, clienteId);
                            if (ps.executeUpdate() != 1) {
                                throw new SQLException(
                                        "El cliente ya tiene un usuario asociado "
                                        + "o dejó de estar activo."
                                );
                            }
                        }
                    }

                    con.commit();
                    return true;
                } catch (Exception e) {
                    try {
                        con.rollback();
                    } catch (SQLException errorRollback) {
                        e.addSuppressed(errorRollback);
                    }
                    throw e;
                }
            }
        } catch (Exception e) {
            System.err.println("Error al crear usuario: "
                    + e.getMessage());
            return false;
        }
    }

    private ArrayList<UsuariosPOO> consultarUsuarios(
            String condicion, Integer rolId, String busqueda) {

        ArrayList<UsuariosPOO> lista = new ArrayList<>();

        String sql = """
            SELECT u.Usuario_id, u.Usuario,
                   u.Rol_id, u.Estado,
                   r.Nombre AS Rol
            FROM Usuarios u
            INNER JOIN Roles r ON u.Rol_id = r.Rol_id
            WHERE 1 = 1
            """ + condicion + " ORDER BY u.Usuario_id";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            int parametro = 1;

            if (rolId != null) {
                ps.setInt(parametro++, rolId);
            }

            if (busqueda != null) {
                ps.setString(parametro, "%" + busqueda + "%");
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapearUsuario(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar usuarios: "
                    + e.getMessage());
        }

        return lista;
    }

    public ArrayList<UsuariosPOO> leerTodosusuarios() {
        return consultarUsuarios("", null, null);
    }

    public ArrayList<UsuariosPOO> leerTodosusuariosClientes() {
        return leerUsuariosPorRol(3);
    }

    public ArrayList<UsuariosPOO> leerTodosusuariosEntrenadores() {
        return leerUsuariosPorRol(2);
    }

    public ArrayList<UsuariosPOO> leerTodosusuariosAdmins() {
        return leerUsuariosPorRol(1);
    }

    public int obtenerIdRol(String nombreRol) {

        String sql = """
            SELECT Rol_id
            FROM Roles
            WHERE Nombre = ?
            """;

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombreRol);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("Rol_id");
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener rol: "
                    + e.getMessage());
        }

        return -1;
    }

    public boolean modificarUsuario(UsuariosPOO usu) {

        boolean cambiarContrasena =
                usu.getContrasenia() != null
                && !usu.getContrasenia().isBlank();

        String sql = cambiarContrasena
                ? """
                  UPDATE Usuarios
                  SET Usuario = ?, ContrasenaHash = ?,
                      Rol_id = ?, Estado = ?
                  WHERE Usuario_id = ?
                  """
                : """
                  UPDATE Usuarios
                  SET Usuario = ?, Rol_id = ?, Estado = ?
                  WHERE Usuario_id = ?
                  """;

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            int parametro = 1;

            ps.setString(parametro++, usu.getUsuario());

            if (cambiarContrasena) {
                ps.setString(
                        parametro++,
                        generarHash(usu.getContrasenia())
                );
            }

            ps.setInt(parametro++, usu.getRol_id());
            ps.setBoolean(
                    parametro++,
                    estadoActivo(usu.getEstado())
            );
            ps.setInt(parametro, usu.getUsuario_id());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Error al modificar usuario: "
                    + e.getMessage());
            return false;
        }
    }

    public boolean eliminarUsuario(int usuarioId) {

        String sql = """
            UPDATE Usuarios
            SET Estado = 0
            WHERE Usuario_id = ?
            """;

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, usuarioId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al desactivar usuario: "
                    + e.getMessage());
            return false;
        }
    }

    public ArrayList<UsuariosPOO> buscarUsuario(
            String nombreUsuario) {

        return consultarUsuarios(
                " AND u.Usuario LIKE ?",
                null,
                nombreUsuario
        );
    }

    public ArrayList<UsuariosPOO> leerUsuariosPorRol(int rol_id) {

        return consultarUsuarios(
                " AND u.Rol_id = ?",
                rol_id,
                null
        );
    }
}
