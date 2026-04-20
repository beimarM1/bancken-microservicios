package ServicioModulo.datos.entidades;

public class Modulo {
    private int id;
    private String nombre;

    // Constructor vacío (necesario para Gson)
    public Modulo() {
    }

    // Constructor con parámetros
    public Modulo(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}