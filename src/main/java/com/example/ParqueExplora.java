package com.example;

public class ParqueExplora  implements EspacioCultural {

    @Override
    public void mostrarHorario() {
        System.out.println("8:30 a.m. a 5:00 p.m.");
    }

    @Override
    public String obtenerRequisitoEntrada() {
        return "Boleta Pagada";
    }

    @Override
    public void realizarActividadPrincipal() {
        System.out.println("Actividad: Interactuar con experimentos");
    }

}
