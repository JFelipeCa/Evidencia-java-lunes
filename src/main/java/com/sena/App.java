package com.sena;

import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        Aprendiz a1 = new Aprendiz("Daniel Rojas", "1098765432", 27, "danielr@gmail.com");
        Aprendiz a2 = new Aprendiz("Camila Torres", "1032456789", 21, "camila.t@gmail.com");
        Aprendiz a3 = new Aprendiz("Luis Herrera", "1012345678", 29, "luis.h@gmail.com");
        Aprendiz a4 = new Aprendiz("Valentina Cruz", "1029384756", 24, "valen.cruz@gmail.com");

        ArrayList<Aprendiz> aprendices = new ArrayList<>();

        aprendices.add(a1);
        aprendices.add(a2);
        aprendices.add(a3);
        aprendices.add(a4);

        System.out.println("=== LISTA DE APRENDICES ===");

        for (Aprendiz a : aprendices) {
            System.out.println(a.presentarse());
        }

        a1.setCorreo("daniel.rojas@outlook.com");

        System.out.println("\nDatos actualizados de Daniel:");
        System.out.println(a1.presentarse());

        try {
            a2.setCorreo("camila.tgmail.com");
        } catch (IllegalArgumentException e) {
            System.out.println("\nError detectado: " + e.getMessage());
        }

    }
}