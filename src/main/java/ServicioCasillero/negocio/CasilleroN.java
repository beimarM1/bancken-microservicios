package ServicioCasillero.negocio;

import ServicioCasillero.datos.CasilleroDao;
import ServicioCasillero.datos.entidades.Casillero;
import java.util.List;

public class CasilleroN {
    private CasilleroDao dao = new CasilleroDao();

    // Devuelve solo los casilleros, sin datos de pisos o módulos
    public List<Casillero> listar() throws Exception {
        return dao.listar();
    }

    public boolean guardar(Casillero c) throws Exception {
        return dao.insertar(c);
    }

    public boolean editar(Casillero c) throws Exception {
        return dao.actualizar(c);
    }

    public boolean borrar(int id) throws Exception {
        return dao.eliminar(id);
    }

    public boolean cambiarEstado(int id, String estado) throws Exception {
        return dao.actualizarEstado(id, estado);
    }

}