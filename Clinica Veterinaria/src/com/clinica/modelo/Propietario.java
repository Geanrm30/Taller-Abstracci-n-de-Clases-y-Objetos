package com.clinica.modelo;

import java.util.ArrayList;
import java.util.List;

public class Propietario {
    private int id;
    private String nombre;
    private String telefono;
    private List<Mascota> mascotas = new ArrayList<>();

    public Propietario() {
    }

    public Propietario(int id, String nombre, String telefono, List<Mascota> mascotas) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.mascotas = mascotas;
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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Mascota> getMascotas() {
        return mascotas;
    }

    public void setMascotas(List<Mascota> mascotas) {
        this.mascotas = mascotas;
    }

    public void agregarMascota(Mascota mascota) {
        this.mascotas.add(mascota);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("==========================================\n");
        sb.append("REPORTE DE PROPIETARIO\n");
        sb.append("==========================================\n");
        sb.append(String.format("ID: %d\nNombre: %s\nTeléfono: %s\n", id, nombre, telefono));
        sb.append("------------------------------------------\n");
        sb.append("Mascotas registradas:\n");
        if (mascotas.isEmpty()) {
            sb.append("  (No tiene mascotas asociadas)\n");
        } else {
            for (Mascota m : mascotas) {
                sb.append(m.toString()).append("\n");
            }
        }
        sb.append("==========================================");
        return sb.toString();
    }
}
