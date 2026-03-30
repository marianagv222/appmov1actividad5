package com.example;

public class JardinBotanico implements EspacioCultural {

    @Override
    public void mostrarHorario() {
        System.out.println("8:00 a.m. a 5:00 p.m.");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return "Entrada libre (algunos eventos requieren registro)";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Caminando por el Bosque Tropical");
    }

}
