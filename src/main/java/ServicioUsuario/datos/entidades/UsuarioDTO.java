package ServicioUsuario.datos.entidades;

public class UsuarioDTO {
        private Integer id;
        private String registro;
        private String nombre;
        private String password;
        private String tipoUsuario;
        private String carrera;
        private Integer semestre;
        private String cargo;

        public UsuarioDTO() {
        }

        // GETTERS
        public Integer getId() {
                return id;
        }

        public String getRegistro() {
                return registro;
        }

        public String getNombre() {
                return nombre;
        }

        public String getPassword() {
                return password;
        }

        public String getTipoUsuario() {
                return tipoUsuario;
        }

        public String getCarrera() {
                return carrera;
        }

        public Integer getSemestre() {
                return semestre;
        }

        public String getCargo() {
                return cargo;
        }

        // SETTERS
        public void setId(Integer id) {
                this.id = id;
        }

        public void setRegistro(String registro) {
                this.registro = registro;
        }

        public void setNombre(String nombre) {
                this.nombre = nombre;
        }

        public void setPassword(String password) {
                this.password = password;
        }

        public void setTipoUsuario(String tipoUsuario) {
                this.tipoUsuario = tipoUsuario;
        }

        public void setCarrera(String carrera) {
                this.carrera = carrera;
        }

        public void setSemestre(Integer semestre) {
                this.semestre = semestre;
        }

        public void setCargo(String cargo) {
                this.cargo = cargo;
        }
}