package ServicioUsuario.datos;

import ServicioUsuario.datos.entidades.Administrador;
import java.sql.*;

public class AdministradorDao {
    public void insertar(Administrador a, Connection conn) throws SQLException {
        String sql = "INSERT INTO administradores (id_usuario, cargo) VALUES (?, ?)";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, a.getId());
            st.setString(2, a.getCargo());
            st.executeUpdate();
        }
    }

    public void actualizar(Administrador a, Connection conn) throws SQLException {
        String sql = "UPDATE administradores SET cargo=? WHERE id_usuario=?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, a.getCargo());
            st.setInt(2, a.getId());
            st.executeUpdate();
        }
    }
}