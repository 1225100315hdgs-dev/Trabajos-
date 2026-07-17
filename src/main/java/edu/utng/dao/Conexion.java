package edu.utng.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {
    private static final String URL = "jdbc:sqlite:biblioteca.db";
    
    public static Connection getConexion() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC"); 
        } catch (ClassNotFoundException e) {
            System.err.println("Driver no encontrado: " + e.getMessage());
        }
        return DriverManager.getConnection(URL);
    }
    
    public static void inicializarBaseDatos() {
        String sql = "CREATE TABLE IF NOT EXISTS libros ("
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + " titulo TEXT NOT NULL,"
                + " autor TEXT NOT NULL,"
                + " anio INTEGER NOT NULL"
                + ");";
        try (Connection conn = getConexion(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Base de datos y tabla 'libros' verificadas/creadas con éxito.");
        } catch (SQLException e) {
            System.err.println("Error al inicializar la base de datos: " + e.getMessage());
        }
    }
}
