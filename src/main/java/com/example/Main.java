package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
    ArrayList<EspacioCultural> Lugares = new ArrayList<>();
    
    Lugares.add(new JardinBotanico());
    Lugares.add(new MuseoDeAntioquia());
    Lugares.add(new ParqueExplora());

    for (EspacioCultural lugar : Lugares) {
        System.out.println("Información del " + lugar.getClass().getSimpleName() + ":");
        lugar.mostrarHorario();
        System.out.println(lugar.obtenerRequisitoEntrada());
        lugar.realizarActividadPrincipal();
        System.out.println();
        System.out.println("-----------------------------------");
    }
}
}