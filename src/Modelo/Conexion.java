
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String SERVIDOR =
            System.getenv().getOrDefault("BIGGYM_DB_SERVER", "192.168.50.14");
    private static final String PUERTO =
            System.getenv().getOrDefault("BIGGYM_DB_PORT", "1433");
    private static final String BASE_DATOS =
            System.getenv().getOrDefault("BIGGYM_DB_NAME", "BigGymDB");
    private static final String USUARIO =
            System.getenv().getOrDefault("BIGGYM_DB_USER", "sa");
    private static final String CONTRASENA =
            System.getenv().getOrDefault("BIGGYM_DB_PASSWORD", "Samh2011*");

    private static final String URL =
            "jdbc:sqlserver://" + SERVIDOR + ":" + PUERTO
            + ";databaseName=" + BASE_DATOS
            + ";encrypt=true;trustServerCertificate=true";

    public static Connection getConexion() throws SQLException {
        if (CONTRASENA.isBlank()) {
            throw new SQLException(
                    "Define la variable de entorno BIGGYM_DB_PASSWORD."
            );
        }
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}
