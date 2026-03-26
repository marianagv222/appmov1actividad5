package com.example;

public class MuseoDeAntioquia implements EspacioCultural {

    @Override
    public void mostrarHorarios() {
        System.out.println(" 10:00 a.m. a 5:30 p.m.");
    }

    @Override
    public String obtenerRequisitoDeEntrada() {
        return "Boleta Pagada";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Ver exposiciones de arte");
    }

}
