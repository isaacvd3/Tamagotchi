package org.example;

import java.util.Scanner;

public class Main {

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        menuPrincipal();
    }

    private static int menuPrincipal() {
        int opcion;

        do {
            System.out.println("1. Estado");
            System.out.println("2. Comer");
            System.out.println("3. Jugar");
            System.out.println("4. Dormir");
            System.out.println("----------------");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción del menú: ");

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
            } else {
                teclado.next();
                opcion = -1;
            }

            if (opcion < 0 || opcion > 4) {
                System.out.println("Opción no válida.");
            }

        } while (opcion < 0 || opcion > 4);

        return opcion;
    }
}