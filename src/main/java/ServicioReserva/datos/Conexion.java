package ServicioReserva.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // Datos de la base de datos creada anteriormente
    private static final String URL = "jdbc:postgresql://localhost:5432/reserva_db";
    private static final String USER = "postgres";
    private static final String PASS = "1234"; // Cambiar por tu contraseña real

    public static Connection getConnection() throws SQLException {
        try {
            // Asegurarse de tener el driver de PostgreSQL en el classpath
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver no encontrado: " + e.getMessage());
        }
    }
}