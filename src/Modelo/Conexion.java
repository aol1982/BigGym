
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String SERVIDOR =
            System.getenv().getOrDefault("BIGGYM_DB_SERVER", "localhost");
    private static final String SERVIDOR_ALTERNATIVO =
            System.getenv().getOrDefault(
                    "BIGGYM_DB_FALLBACK_SERVER",
                    ""
            );
    private static final String PUERTO =
            System.getenv().getOrDefault("BIGGYM_DB_PORT", "1433");
    private static final String BASE_DATOS =
            System.getenv().getOrDefault("BIGGYM_DB_NAME", "BigGymDB");
    private static final String USUARIO =
            System.getenv().getOrDefault("BIGGYM_DB_USER", "sa");
    private static final String CONTRASENA =
            System.getenv().getOrDefault("BIGGYM_DB_PASSWORD", "");

    public static Connection getConexion() throws SQLException {
        if (CONTRASENA.isBlank()) {
            throw new SQLException(
                    "Define la variable de entorno BIGGYM_DB_PASSWORD."
            );
        }

        try {
            return conectar(SERVIDOR);
        } catch (SQLException errorPrincipal) {
            if (SERVIDOR_ALTERNATIVO.isBlank()
                    || SERVIDOR_ALTERNATIVO.equalsIgnoreCase(SERVIDOR)
                    || !esErrorDeConexion(errorPrincipal)) {
                throw errorPrincipal;
            }

            try {
                return conectar(SERVIDOR_ALTERNATIVO);
            } catch (SQLException errorAlternativo) {
                SQLException error = new SQLException(
                        "No se pudo conectar al servidor local ni al alternativo "
                        + SERVIDOR_ALTERNATIVO + "."
                );
                error.addSuppressed(errorPrincipal);
                error.addSuppressed(errorAlternativo);
                throw error;
            }
        }
    }

    private static Connection conectar(String servidor) throws SQLException {
        String url = "jdbc:sqlserver://" + servidor + ":" + PUERTO
                + ";databaseName=" + BASE_DATOS
                + ";encrypt=true;trustServerCertificate=true";
        return DriverManager.getConnection(url, USUARIO, CONTRASENA);
    }

    private static boolean esErrorDeConexion(SQLException error) {
        for (SQLException actual = error;
                actual != null;
                actual = actual.getNextException()) {
            String estadoSql = actual.getSQLState();
            if (estadoSql != null && estadoSql.startsWith("08")) {
                return true;
            }
        }
        return false;
    }
}
