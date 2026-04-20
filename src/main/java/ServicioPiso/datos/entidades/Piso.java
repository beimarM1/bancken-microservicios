package ServicioPiso.datos.entidades;

public class Piso {
    private int id;
    private int idModulo;
    private int nroPiso;

    // Constructor vacío (obligatorio para frameworks y librerías)
    public Piso() {
    }

    // Constructor con parámetros (útil para tu DAO)
    public Piso(int id, int idModulo, int nroPiso) {
        this.id = id;
        this.idModulo = idModulo;
        this.nroPiso = nroPiso;
    }

    // --- GETTERS Y SETTERS ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdModulo() {
        return idModulo;
    }

    public void setIdModulo(int idModulo) {
        this.idModulo = idModulo;
    }

    public int getNroPiso() {
        return nroPiso;
    }

    public void setNroPiso(int nroPiso) {
        this.nroPiso = nroPiso;
    }
}