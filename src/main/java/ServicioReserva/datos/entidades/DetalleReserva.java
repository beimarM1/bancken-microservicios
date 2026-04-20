package ServicioReserva.datos.entidades;

public class DetalleReserva {
    private int idReserva;
    private int idCasillero;

    public DetalleReserva() {
    }

    public DetalleReserva(int idReserva, int idCasillero) {
        this.idReserva = idReserva;
        this.idCasillero = idCasillero;
    }

    // --- GETTERS Y SETTERS ---
    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public int getIdCasillero() {
        return idCasillero;
    }

    public void setIdCasillero(int idCasillero) {
        this.idCasillero = idCasillero;
    }
}