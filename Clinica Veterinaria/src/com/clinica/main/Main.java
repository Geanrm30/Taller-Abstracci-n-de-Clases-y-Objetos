package com.clinica.main;

import com.clinica.modelo.Mascota;
import com.clinica.modelo.Propietario;
import com.clinica.servicio.Cita;
import java.util.ArrayList;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // 1. Registro de datos
        Propietario prop = new Propietario(1, "Carlos Alberto Ruiz", "555-0123", new ArrayList<>());

        Mascota m1 = new Mascota(10, "Boby", "Perro", 5);
        Mascota m2 = new Mascota(11, "Luna", "Gato", 2);

        prop.agregarMascota(m1);
        prop.agregarMascota(m2);

        // 2. Gestión de citas
        Cita citaMedica = new Cita(500, LocalDate.of(2026, 4, 20), "Chequeo general", m1);

        // 3. Impresión organizada
        System.out.println("\n*** SISTEMA DE GESTIÓN VETERINARIA***\n");

        // Imprimir información del dueño y sus mascotas
        System.out.println(prop);
        System.out.println();

        // Imprimir estado de la cita
        System.out.println("ESTADO ACTUAL DE LA CITA:");
        System.out.println(citaMedica);

        // Simular atención de la cita
        System.out.println("\n... Procesando atención médica ...\n");
        citaMedica.confirmarCita();

        System.out.println("CITA ACTUALIZADA:");
        System.out.println(citaMedica);
    }
}

