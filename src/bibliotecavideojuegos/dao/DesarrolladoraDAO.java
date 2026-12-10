package bibliotecavideojuegos.dao;

import bibliotecavideojuegos.bd.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class DesarrolladoraDAO {

    public void insertarDesarrolladora(String nombre) {

        String sql = "INSERT INTO desarrolladora (nombre) VALUES (?)";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, nombre);

            ps.executeUpdate();

            System.out.println("Desarrolladora insertada correctamente");

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }

    public void listarDesarrolladoras() {

        String sql = "SELECT * FROM desarrolladora";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " - "
                        + rs.getString("nombre")
                );

            }

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }

}