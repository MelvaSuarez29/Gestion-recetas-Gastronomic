package ec.edu.epn.recetas.conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String url = "jdbc:mysql://localhost/repaso_recetas";
    private static final String usuario = System.getenv("MYSQL_USERNAME");
    private static final String contrasena = System.getenv("MYSQL_PASSWORD");

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(url, usuario, contrasena);
    }

    public static void main(String[] args) {
        try (Connection cn = conectar()){
            System.out.println("Conexión establecida");
            System.out.println("Conexion: "+url);
            System.out.println("Usuario: "+usuario);
            System.out.println("Catálogo actual: "+cn.getCatalog());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
