package ServicioReserva.datos.entidades;

import java.util.List;

public class Reserva {
        private int id;
        private int idEstudiante;
        private int idAdministrador;
        private String fecha;
        private String estado;
        private List<Integer> casillerosIds;

        public Reserva() {
        }

        public Reserva(int id, int idEstudiante, int idAdministrador, String fecha, String estado,
                        List<Integer> casillerosIds) {
                this.id = id;
                this.idEstudiante = idEstudiante;
                this.idAdministrador = idAdministrador;
                this.fecha = fecha;
                this.estado = estado;
                this.casillerosIds = casillerosIds;
        }

        public int getId() {
                return id;
        }

        public void setId(int id) {
                this.id = id;
        }

        public int getIdEstudiante() {
                return idEstudiante;
        }

        public void setIdEstudiante(int idEstudiante) {
                this.idEstudiante = idEstudiante;
        }

        public int getIdAdministrador() {
                return idAdministrador;
        }

        public void setIdAdministrador(int idAdministrador) {
                this.idAdministrador = idAdministrador;
        }

        public String getFecha() {
                return fecha;
        }

        public void setFecha(String fecha) {
                this.fecha = fecha;
        }

        public String getEstado() {
                return estado;
        }

        public void setEstado(String estado) {
                this.estado = estado;
        }

        public List<Integer> getCasillerosIds() {
                return casillerosIds;
        }

        public void setCasillerosIds(List<Integer> casillerosIds) {
                this.casillerosIds = casillerosIds;
        }
}