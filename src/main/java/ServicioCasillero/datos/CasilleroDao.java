package ServicioCasillero.datos;

import ServicioCasillero.datos.entidades.Casillero;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CasilleroDao {
    public List<Casillero> listar() throws SQLException {
        List<Casillero> lista = new ArrayList<>();
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn
                        .prepareStatement("SELECT id, id_piso, numero, estado FROM casilleros ORDER BY id")) {
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Casillero c = new Casillero();
                c.setId(rs.getInt("id"));
                c.setIdPiso(rs.getInt("id_piso"));
                c.setNumero(rs.getString("numero"));
                c.setEstado(rs.getString("estado"));
                lista.add(c);
            }
        }
        return lista;
    }

    public boolean insertar(Casillero c) throws SQLException {
        String sql = "INSERT INTO casilleros (id_piso, numero, estado) VALUES (?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, c.getIdPiso());
            st.setString(2, c.getNumero());
            st.setString(3, c.getEstado());
            return st.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Casillero c) throws SQLException {
        String sql = "UPDATE casilleros SET id_piso = ?, numero = ?, estado = ? WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, c.getIdPiso());
            st.setString(2, c.getNumero());
            st.setString(3, c.getEstado());
            st.setInt(4, c.getId());
            return st.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement("DELETE FROM casilleros WHERE id = ?")) {
            st.setInt(1, id);
            return st.executeUpdate() > 0;
        }
    }

// Nuevo método para actualizar SOLO el estado sin borrar el piso ni el número
public boolean actualizarEstado(int id, String nuevoEstado) throws SQLException {
    String sql = "UPDATE casilleros SET estado = ? WHERE id = ?";
    try (Connection conn = Conexion.getConnection();
         PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, nuevoEstado);
        st.setInt(2, id);
        int filas = st.executeUpdate();
        System.out.println("DEBUG DAO: Casillero - CasilleroDao.java:66" + id + " afectado: " + filas);
        return filas > 0;
    }
}



}