package com.example;

public class Main {
    public static void main(String[] args) {

        JardinBotanico jardin = new JardinBotanico();
        MuseoDeAntioquia museo = new MuseoDeAntioquia();
        ParqueExplora parque = new ParqueExplora();

        System.out.println("Lugar: Jardin Botanico");
        jardin.mostrarHorario();
        System.out.println("Requisito: " + jardin.obtenerRequisitoEntrada());
        jardin.realizarActividadPrincipal();
        System.out.println("----------------------------");

        System.out.println("Lugar: Museo De Antioquia");
        museo.mostrarHorario();
        System.out.println("Requisito: " + museo.obtenerRequisitoEntrada());
        museo.realizarActividadPrincipal();
        System.out.println("----------------------------");

        System.out.println("Lugar: Parque Explora");
        parque.mostrarHorario();
        System.out.println("Requisito: " + parque.obtenerRequisitoEntrada());
        parque.realizarActividadPrincipal();
        System.out.println("----------------------------");
    }
}