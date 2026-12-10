package bibliotecavideojuegos.dao;

import bibliotecavideojuegos.bd.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class VideojuegoDAO {
    
      public void listarVideojuegos() {

    String sql = """
        SELECT v.id,
               v.titulo,
               v.genero,
               v.estado,
               p.nombre AS plataforma,
               d.nombre AS desarrolladora
        FROM videojuego v
        LEFT JOIN plataforma p
            ON v.plataforma_id = p.id
        LEFT JOIN desarrolladora d
            ON v.desarrolladora_id = d.id
        """;

    try {

        Connection conexion = ConexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("id") + " - "
                    + rs.getString("titulo") + " - "
                    + rs.getString("genero") + " - "
                    + rs.getString("estado") + " - "
                    + rs.getString("plataforma") + " - "
                    + rs.getString("desarrolladora")
            );

        }

    } catch (SQLException e) {

        System.out.println("Error: " + e.getMessage());

    }

}

        public void actualizarEstadoVideojuego(int id, String nuevoEstado) {

        String sql = "UPDATE videojuego SET estado = ? WHERE id = ?";

        try {

            Connection conexion = ConexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, nuevoEstado);
            ps.setInt(2, id);

            int filasActualizadas = ps.executeUpdate();

if (filasActualizadas > 0) {

    System.out.println("Videojuego actualizado correctamente");

} else {

    System.out.println("No existe ningún videojuego con ese ID");

}

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());

        }

    }

 public void eliminarVideojuego(int id) {

    String sql = "DELETE FROM videojuego WHERE id = ?";

    try {

        Connection conexion = ConexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setInt(1, id);

        int filasEliminadas = ps.executeUpdate();

    if (filasEliminadas > 0) {

    System.out.println("Videojuego eliminado correctamente");

}   else {

    System.out.println("No existe ningún videojuego con ese ID");

}

    } catch (SQLException e) {

        System.out.println("Error: " + e.getMessage());

            }
}
        public void insertarVideojuego(
        String titulo,
        String genero,
        String estado,
        int plataformaId,
        int desarrolladoraId) {

    String sql = """
        INSERT INTO videojuego
        (titulo, genero, estado, plataforma_id, desarrolladora_id)
        VALUES (?, ?, ?, ?, ?)
        """;

    try {

        Connection conexion = ConexionBD.conectar();
        
        String comprobarSql = "SELECT * FROM videojuego WHERE titulo = ?";

        PreparedStatement comprobar = conexion.prepareStatement(comprobarSql);

        comprobar.setString(1, titulo);

        ResultSet resultado = comprobar.executeQuery();

    if (resultado.next()) {

    System.out.println("Error: ya existe un videojuego con ese título");

    return;

}

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setString(1, titulo);
        ps.setString(2, genero);
        ps.setString(3, estado);
        ps.setInt(4, plataformaId);
        ps.setInt(5, desarrolladoraId);

        ps.executeUpdate();

        System.out.println("Videojuego insertado correctamente");

    } catch (SQLException e) {

        System.out.println("Error: " + e.getMessage());

    }

}
public boolean existeVideojuego(String titulo) {

    String sql = "SELECT * FROM videojuego WHERE titulo = ?";

    try {

        Connection conexion = ConexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setString(1, titulo);

        ResultSet rs = ps.executeQuery();

        return rs.next();

    } catch (SQLException e) {

        System.out.println("Error: " + e.getMessage());

    }

    return false;

}
public boolean existeVideojuegoPorId(int id) {

    String sql = "SELECT * FROM videojuego WHERE id = ?";

    try {

        Connection conexion = ConexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        return rs.next();

    } catch (SQLException e) {

        System.out.println("Error: " + e.getMessage());

    }

    return false;

}


public void buscarVideojuegoPorTitulo(String titulo) {

    String sql = "SELECT * FROM videojuego WHERE titulo = ?";

    try {

        Connection conexion = ConexionBD.conectar();

        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setString(1, titulo);

        ResultSet rs = ps.executeQuery();

    boolean encontrado = false;

    while (rs.next()) {

    encontrado = true;

    System.out.println(
            rs.getInt("id") + " - "
            + rs.getString("titulo") + " - "
            + rs.getString("genero") + " - "
            + rs.getString("estado")
    );

}

    if (!encontrado) {

    System.out.println("No se ha encontrado ningun videojuego con ese titulo.");

}

    } catch (SQLException e) {

        System.out.println("Error: " + e.getMessage());

    }

}

}

