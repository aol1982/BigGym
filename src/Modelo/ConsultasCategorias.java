
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ConsultasCategorias extends Conexion {

    public ArrayList<CategoriasPOO> leerCategorias() {

        ArrayList<CategoriasPOO> listaCategorias = new ArrayList<>();

        String sentenciaSQL = """
            SELECT Categoria_id, Nombre
            FROM Categorias
            ORDER BY Nombre
            """;

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sentenciaSQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                CategoriasPOO cat = new CategoriasPOO();

                cat.setCategoria_id(rs.getInt("Categoria_id"));
                cat.setNombre(rs.getString("Nombre"));

                listaCategorias.add(cat);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "NO SE PUDIERON LEER LAS CATEGORÍAS\n"
                    + ex.getMessage(),
                    "Error de base de datos",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        return listaCategorias;
    }
}
