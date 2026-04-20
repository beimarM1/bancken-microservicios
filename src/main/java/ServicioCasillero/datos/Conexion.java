package ServicioCasillero.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // IMPORTANTE: Este microservicio apunta a su propia base de datos
    private static final String URL = "jdbc:postgresql://localhost:5432/casilleros_db";
    private static final String USER = "postgres";
    private static final String PASS = "1234"; // Tu contraseña de Postgres

    public static Connection getConnection() throws SQLException {
        try {
            // Cargamos el driver de PostgreSQL
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver no encontrado: " + e.getMessage());
        }
    }
}