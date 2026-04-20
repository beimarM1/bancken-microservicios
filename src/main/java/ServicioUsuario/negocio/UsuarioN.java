package ServicioUsuario.negocio;

import ServicioUsuario.datos.*;
import ServicioUsuario.datos.entidades.*;
import java.sql.Connection;
import java.util.List;

public class UsuarioN {
    private UsuarioDao usuarioDao = new UsuarioDao();
    private EstudianteDao estDao = new EstudianteDao();
    private AdministradorDao admDao = new AdministradorDao();

    public List<Usuario> listar() throws Exception {
        return usuarioDao.listar();
    }

    public boolean borrar(int id) throws Exception {
        return usuarioDao.eliminar(id);
    }

    public Usuario login(String reg, String pass) throws Exception {
        return usuarioDao.login(reg, pass);
    }

    public boolean guardarConHerencia(Usuario u) throws Exception {
        try (Connection conn = Conexion.getConnection()) {
            conn.setAutoCommit(false);

            // 1. Guardar Padre y obtener el ID generado
            int idGen = usuarioDao.insertarPadre(u, conn);
            u.setId(idGen); // Le pasamos el ID al hijo

            // 2. Guardar Hijo usando Polimorfismo
            if (u instanceof Estudiante)
                estDao.insertar((Estudiante) u, conn);
            else if (u instanceof Administrador)
                admDao.insertar((Administrador) u, conn);

            conn.commit();
            return true;
        } catch (Exception e) {
            throw e;
        }
    }

    public boolean editarConHerencia(Usuario u) throws Exception {
        try (Connection conn = Conexion.getConnection()) {
            conn.setAutoCommit(false);

            usuarioDao.actualizarPadre(u, conn);

            if (u instanceof Estudiante)
                estDao.actualizar((Estudiante) u, conn);
            else if (u instanceof Administrador)
                admDao.actualizar((Administrador) u, conn);

            conn.commit();
            return true;
        } catch (Exception e) {
            throw e;
        }
    }
}