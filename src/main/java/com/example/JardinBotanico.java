package com.example;

public class JardinBotanico implements EspacioCultural {

    @Override
    public void mostrarHorarios() {
        System.out.println("8:00 a.m. a 5:00 p.m.");
    }

    @Override
    public String obtenerRequisitoDeEntrada() {
        return "Entrada libre (algunos eventos requieren registro)";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Caminando por el Bosque Tropical");
    }

}
