package ServicioReserva.negocio;

import ServicioReserva.datos.*;
import ServicioReserva.datos.entidades.Reserva;
import java.sql.Connection;
import java.util.List;

public class ReservaN {
    private ReservaDao reservaDao = new ReservaDao();
    private DetalleReservaDao detalleDao = new DetalleReservaDao();

    public List<Reserva> listar() throws Exception {
        return reservaDao.listar();
    }

    public boolean borrar(int id) throws Exception {
        return reservaDao.eliminar(id);
    }

    public boolean guardar(Reserva r) throws Exception {
        try (Connection conn = Conexion.getConnection()) {
            conn.setAutoCommit(false);
            try {
                int idReserva = reservaDao.insertar(r, conn);
                
                if (idReserva != -1 && r.getCasillerosIds() != null) {
                    for (int idCas : r.getCasillerosIds()) {
                        detalleDao.insertar(idReserva, idCas, conn);
                    }
                }
                conn.commit();
                return true;
            } catch (Exception e) { conn.rollback(); throw e; }
        }
    }

    public boolean editar(Reserva r) throws Exception {
        try (Connection conn = Conexion.getConnection()) {
            conn.setAutoCommit(false);
            try {
                reservaDao.actualizar(r, conn);
                detalleDao.eliminarPorReserva(r.getId(), conn); // Borra casilleros viejos

                if (r.getCasillerosIds() != null) {
                    for (int idCas : r.getCasillerosIds()) {
                        detalleDao.insertar(r.getId(), idCas, conn); // Inserta los nuevos
                    }
                }
                conn.commit();
                return true;
            } catch (Exception e) { conn.rollback(); throw e; }
        }
    }
}