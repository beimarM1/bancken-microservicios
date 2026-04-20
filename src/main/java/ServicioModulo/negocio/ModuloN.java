package ServicioModulo.negocio;

import ServicioModulo.datos.ModuloDao;
import ServicioModulo.datos.entidades.Modulo;
import java.util.List;

public class ModuloN {
    private ModuloDao dao = new ModuloDao();

    public List<Modulo> listar() throws Exception {
        return dao.listar();
    }

    public boolean guardar(Modulo m) throws Exception {
        return dao.insertar(m);
    }

    public boolean editar(Modulo m) throws Exception {
        return dao.actualizar(m);
    }

    public boolean borrar(int id) throws Exception {
        return dao.eliminar(id);
    }
}