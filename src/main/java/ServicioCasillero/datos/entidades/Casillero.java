package ServicioCasillero.datos.entidades;

public class Casillero {
    private int id;
    private int idPiso;
    private String numero;
    private String estado;

    // Constructor vacío
    public Casillero() {
    }

    // Constructor con parámetros
    public Casillero(int id, int idPiso, String numero, String estado) {
        this.id = id;
        this.idPiso = idPiso;
        this.numero = numero;
        this.estado = estado;
    }

    // --- GETTERS Y SETTERS ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPiso() {
        return idPiso;
    }

    public void setIdPiso(int idPiso) {
        this.idPiso = idPiso;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}