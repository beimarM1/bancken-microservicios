package ServicioUsuario.datos.entidades;

public class Administrador extends Usuario {
    private String cargo;

    public Administrador() {
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}