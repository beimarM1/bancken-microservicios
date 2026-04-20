package ServicioUsuario.datos;

import ServicioUsuario.datos.entidades.Estudiante;
import java.sql.*;

public class EstudianteDao {
    public void insertar(Estudiante e, Connection conn) throws SQLException {
        String sql = "INSERT INTO estudiantes (id_usuario, carrera, semestre) VALUES (?, ?, ?)";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setInt(1, e.getId()); // Usa el ID heredado del padre
            st.setString(2, e.getCarrera());
            st.setInt(3, e.getSemestre());
            st.executeUpdate();
        }
    }

    public void actualizar(Estudiante e, Connection conn) throws SQLException {
        String sql = "UPDATE estudiantes SET carrera=?, semestre=? WHERE id_usuario=?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, e.getCarrera());
            st.setInt(2, e.getSemestre());
            st.setInt(3, e.getId());
            st.executeUpdate();
        }
    }
}