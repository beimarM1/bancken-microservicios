package ServicioPiso.datos;

import ServicioPiso.datos.entidades.Piso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PisoDao {

    public List<Piso> listar() throws SQLException {
        List<Piso> lista = new ArrayList<>();
        String sql = "SELECT id, id_modulo, nro_piso FROM pisos ORDER BY id";

        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement(sql);
                ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                // Creamos el objeto usando el constructor vacío
                Piso p = new Piso();
                // Usamos SETTERS para cargar la información (Encapsulamiento)
                p.setId(rs.getInt("id"));
                p.setIdModulo(rs.getInt("id_modulo"));
                p.setNroPiso(rs.getInt("nro_piso"));

                lista.add(p);
            }
        }
        return lista;
    }

    public boolean insertar(Piso p) throws SQLException {
        String sql = "INSERT INTO pisos (id_modulo, nro_piso) VALUES (?, ?)";
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement(sql)) {

            // Usamos GETTERS para sacar la información del objeto
            st.setInt(1, p.getIdModulo());
            st.setInt(2, p.getNroPiso());

            return st.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Piso p) throws SQLException {
        String sql = "UPDATE pisos SET id_modulo=?, nro_piso=? WHERE id=?";
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, p.getIdModulo());
            st.setInt(2, p.getNroPiso());
            st.setInt(3, p.getId()); // Usamos el Getter del ID para el WHERE

            return st.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM pisos WHERE id=?";
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement(sql)) {

            st.setInt(1, id);
            return st.executeUpdate() > 0;
        }
    }
}