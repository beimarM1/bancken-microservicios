package ServicioUsuario.datos;

import ServicioUsuario.datos.entidades.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDao {

    // CAMBIO 1: Ahora devuelve List<Usuario>
    public List<Usuario> listar() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT u.id, u.registro, u.nombre, u.password, u.tipo_usuario, e.carrera, e.semestre, a.cargo " +
                     "FROM usuarios u " +
                     "LEFT JOIN estudiantes e ON u.id = e.id_usuario " +
                     "LEFT JOIN administradores a ON u.id = a.id_usuario";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement st = conn.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
             
            while (rs.next()) {
                String tipo = rs.getString("tipo_usuario");

                // CREAMOS EL HIJO CORRESPONDIENTE EN VEZ DEL DTO
                if ("ESTUDIANTE".equals(tipo)) {
                    Estudiante est = new Estudiante();
                    est.setId(rs.getInt("id"));
                    est.setRegistro(rs.getString("registro"));
                    est.setNombre(rs.getString("nombre"));
                    est.setPassword(rs.getString("password"));
                    est.setTipoUsuario(tipo);
                    est.setCarrera(rs.getString("carrera"));
                    est.setSemestre(rs.getInt("semestre"));
                    lista.add(est); 
                } 
                else if ("ADMINISTRADOR".equals(tipo)) {
                    Administrador adm = new Administrador();
                    adm.setId(rs.getInt("id"));
                    adm.setRegistro(rs.getString("registro"));
                    adm.setNombre(rs.getString("nombre"));
                    adm.setPassword(rs.getString("password"));
                    adm.setTipoUsuario(tipo);
                    adm.setCargo(rs.getString("cargo"));
                    lista.add(adm);
                }
            }
        }
        return lista;
    }

    public int insertarPadre(Usuario u, Connection conn) throws SQLException {
        String sql = "INSERT INTO usuarios (registro, nombre, password, tipo_usuario) VALUES (?, ?, ?, ?) RETURNING id";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, u.getRegistro());
            st.setString(2, u.getNombre());
            st.setString(3, u.getPassword());
            st.setString(4, u.getTipoUsuario());

            try (ResultSet rs = st.executeQuery()) {
                return rs.next() ? rs.getInt(1) : -1;
            }
        }
    }

    public boolean actualizarPadre(Usuario u, Connection conn) throws SQLException {
        String sql = "UPDATE usuarios SET registro=?, nombre=?, password=? WHERE id=?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, u.getRegistro());
            st.setString(2, u.getNombre());
            st.setString(3, u.getPassword());
            st.setInt(4, u.getId());
            return st.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        try (Connection conn = Conexion.getConnection();
             PreparedStatement st = conn.prepareStatement("DELETE FROM usuarios WHERE id=?")) {
            st.setInt(1, id);
            return st.executeUpdate() > 0;
        }
    }

    // CAMBIO 2: Ahora devuelve un objeto Usuario puro
    public Usuario login(String registro, String password) throws SQLException {
        String sql = "SELECT u.id, u.registro, u.nombre, u.password, u.tipo_usuario, e.carrera, e.semestre, a.cargo " +
                     "FROM usuarios u " +
                     "LEFT JOIN estudiantes e ON u.id = e.id_usuario " +
                     "LEFT JOIN administradores a ON u.id = a.id_usuario " +
                     "WHERE u.registro = ? AND u.password = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, registro);
            st.setString(2, password);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    String tipo = rs.getString("tipo_usuario");
                    
                    // CREAMOS EL HIJO CORRESPONDIENTE EN VEZ DEL DTO
                    if ("ESTUDIANTE".equals(tipo)) {
                        Estudiante est = new Estudiante();
                        est.setId(rs.getInt("id"));
                        est.setRegistro(rs.getString("registro"));
                        est.setNombre(rs.getString("nombre"));
                        est.setPassword(rs.getString("password"));
                        est.setTipoUsuario(tipo);
                        est.setCarrera(rs.getString("carrera"));
                        est.setSemestre(rs.getInt("semestre"));
                        return est;
                    } 
                    else if ("ADMINISTRADOR".equals(tipo)) {
                        Administrador adm = new Administrador();
                        adm.setId(rs.getInt("id"));
                        adm.setRegistro(rs.getString("registro"));
                        adm.setNombre(rs.getString("nombre"));
                        adm.setPassword(rs.getString("password"));
                        adm.setTipoUsuario(tipo);
                        adm.setCargo(rs.getString("cargo"));
                        return adm;
                    }
                }
            }
        }
        return null;
    }
}