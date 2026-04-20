package ServicioReserva.datos;
import java.sql.*;

public class DetalleReservaDao {
    
    public void insertar(int idReserva, int idCasillero, Connection conn) throws SQLException {
        String sql = "INSERT INTO detalle_reserva (id_reserva, id_casillero) VALUES (?, ?)";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, idReserva);
            st.setInt(2, idCasillero);
            st.executeUpdate();
        }
    }

    public void eliminarPorReserva(int idReserva, Connection conn) throws SQLException {
        String sql = "DELETE FROM detalle_reserva WHERE id_reserva = ?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, idReserva);
            st.executeUpdate();
        }
    }
}