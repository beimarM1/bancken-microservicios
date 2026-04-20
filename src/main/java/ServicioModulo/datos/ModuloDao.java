package ServicioModulo.datos;

import ServicioModulo.datos.entidades.Modulo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ModuloDao {
    
    public List<Modulo> listar() throws SQLException {
        List<Modulo> lista = new ArrayList<>();
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement("SELECT * FROM modulos ORDER BY id")) {
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                // Esto sigue funcionando igual asumiendo que le pusiste 
                // el constructor public Modulo(int id, String nombre) a tu clase.
                lista.add(new Modulo(rs.getInt("id"), rs.getString("nombre")));
            }
        }
        return lista;
    }

    public boolean insertar(Modulo m) throws SQLException {
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement("INSERT INTO modulos (nombre) VALUES (?)")) {
            
            // CAMBIO AQUÍ: Usamos getNombre() en lugar de nombre()
            st.setString(1, m.getNombre()); 
            
            return st.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Modulo m) throws SQLException {
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement("UPDATE modulos SET nombre = ? WHERE id = ?")) {
            
            // CAMBIO AQUÍ: Usamos getNombre() y getId()
            st.setString(1, m.getNombre());
            st.setInt(2, m.getId());
            
            return st.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        try (Connection conn = Conexion.getConnection();
                PreparedStatement st = conn.prepareStatement("DELETE FROM modulos WHERE id = ?")) {
            st.setInt(1, id);
            return st.executeUpdate() > 0;
        }
    }
}