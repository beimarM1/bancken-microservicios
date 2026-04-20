package ServicioPiso.negocio;

import ServicioPiso.datos.PisoDao;
import ServicioPiso.datos.entidades.Piso;
import java.util.List;

public class PisoN {
    private PisoDao dao = new PisoDao();

    public List<Piso> listar() throws Exception {
        return dao.listar();
    }

    public boolean guardar(Piso p) throws Exception {
        return dao.insertar(p);
    }

    public boolean editar(Piso p) throws Exception {
        return dao.actualizar(p);
    }

    public boolean borrar(int id) throws Exception {
        return dao.eliminar(id);
    }
}