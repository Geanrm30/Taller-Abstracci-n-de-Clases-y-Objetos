package com.clinica.servicio;

import com.clinica.modelo.Mascota;

import java.time.LocalDate;

public class Cita {
        private int id;
        private LocalDate fecha;
        private String motivo;
        private String estado;
        private Mascota mascota;


    public Cita() {
    }

    public Cita(int id, LocalDate fecha, String motivo, Mascota mascota) {
            this.id = id;
            this.fecha = fecha;
            this.motivo = motivo;
            this.mascota = mascota;
            this.estado = "pendiente";
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public LocalDate getFecha() {
            return fecha;
        }

        public void setFecha(LocalDate fecha) {
            this.fecha = fecha;
        }

        public String getMotivo() {
            return motivo;
        }

        public void setMotivo(String motivo) {
            this.motivo = motivo;
        }

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }

        public Mascota getMascota() {
            return mascota;
        }

        public void setMascota(Mascota mascota) {
            this.mascota = mascota;
        }

        public void confirmarCita() {
            this.estado = "atendida";
        }

        public void cancelarCita() {
            this.estado = "cancelada";
        }

    @Override
    public String toString() {
        return String.format(
                "------------------------------------------\n" +
                        "DETALLE DE LA CITA #%d\n" +
                        "------------------------------------------\n" +
                        "Fecha:    %s\n" + // LocalDate se formatea automáticamente a YYYY-MM-DD
                        "Paciente: %s\n" +
                        "Motivo:   %s\n" +
                        "Estado:   [%s]\n" +
                        "------------------------------------------",
                id, fecha, (mascota != null ? mascota.getNombre() : "N/A"), motivo, estado.toUpperCase()
        );
    }
}