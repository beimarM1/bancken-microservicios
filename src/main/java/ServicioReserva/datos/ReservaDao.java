package ServicioReserva.datos;

import ServicioReserva.datos.entidades.Reserva;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDao {

    public List<Reserva> listar() throws SQLException {
        List<Reserva> lista = new ArrayList<>();
        String sql = "SELECT r.*, array_agg(dr.id_casillero) as casilleros " +
                "FROM reserva r LEFT JOIN detalle_reserva dr ON r.id = dr.id_reserva " +
                "GROUP BY r.id ORDER BY r.id";

        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement(sql);
                ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                Array arr = rs.getArray("casilleros");
                List<Integer> ids = new ArrayList<>();
                if (arr != null) {
                    Integer[] array = (Integer[]) arr.getArray();
                    for (Integer i : array) {
                        if (i != null)
                            ids.add(i);
                    }
                }

                lista.add(new Reserva(
                        rs.getInt("id"), rs.getInt("id_estudiante"), rs.getInt("id_administrador"),
                        rs.getString("fecha"), rs.getString("estado"), ids));
            }
        }
        return lista;
    }

    // En ReservaDao.java
    public int insertar(Reserva r, Connection conn) throws SQLException {
        String sql = "INSERT INTO reserva (id_estudiante, id_administrador, estado) VALUES (?, ?, ?) RETURNING id";

        // 🚩 LOG DEFINITIVO:
        System.out.println("DAO EJECUTANDO SQL CON ADMIN ID: - ReservaDao.java:44" + r.getIdAdministrador());

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, r.getIdEstudiante());
            st.setInt(2, r.getIdAdministrador()); // <--- REVISA ESTA LÍNEA
            st.setString(3, r.getEstado());

            ResultSet rs = st.executeQuery();
            return rs.next() ? rs.getInt(1) : -1;
        }
    }

    public boolean actualizar(Reserva r, Connection conn) throws SQLException {
        String sql = "UPDATE reserva SET id_estudiante=?, id_administrador=?, estado=? WHERE id=?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, r.getIdEstudiante());
            st.setInt(2, r.getIdAdministrador());
            st.setString(3, r.getEstado());
            st.setInt(4, r.getId());
            return st.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM reserva WHERE id=?";
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, id);
            return st.executeUpdate() > 0;
        }
    }
}