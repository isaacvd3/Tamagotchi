package org.example;

import java.util.Scanner;

public class Main {

    private static final Scanner teclado = new Scanner(System.in);
    private static int saciedad = 6;
    private static int energia = 6;
    private static int diversion = 6;
    public static void main(String[] args) {
        int opcion;

        do {
            opcion = menuPrincipal();

            if (opcion == 1) {
                mostrarEstado();
            } else if (opcion == 2) {
                comer();
            } else if (opcion == 3) {
                jugar();
            } else if (opcion == 4) {
                dormir();
            } else if (opcion == 5) {
                acariciar();
            }

        } while (opcion != 0 && saciedad > 0
                && energia > 0 && diversion > 0);
    }

    private static int menuPrincipal() {
        int opcion;

        do {
            System.out.println("1. Estado");
            System.out.println("2. Comer");
            System.out.println("3. Jugar");
            System.out.println("4. Dormir");
            System.out.println("5. Acariciar");
            System.out.println("----------------");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción del menú: ");

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
            } else {
                teclado.next();
                opcion = -1;
            }

            if (opcion < 0 || opcion > 5) {
                System.out.println("Opción no válida.");
            }

        } while (opcion < 0 || opcion > 5);

        return opcion;
    }
    private static void mostrarEstado() {
        if (saciedad <= 0 || energia <= 0 || diversion <= 0) {
            System.out.println("(x_x) :( Game Over ):");
            System.out.println(" /|_|\\");
            System.out.println("  | |");
        } else if (saciedad <= 4) {
            System.out.println("(•︵•) ¡Tengo hambre!");
            System.out.println(" /|x|\\");
            System.out.println("  | |");
        } else if (energia <= 4) {
            System.out.println("(-_-) Zzz");
            System.out.println(" /|_|\\");
            System.out.println("  | |");
        } else if (diversion <= 4) {
            System.out.println("(-︵-) Estoy aburrido");
            System.out.println(" /|_|\\ ¡Juega conmigo!");
            System.out.println("  / \\");
        } else if (saciedad > 5 && energia > 5 && diversion > 5) {
            System.out.println("(•‿•) ¡Estoy feliz!");
            System.out.println(" /|_|\\");
            System.out.println("  | |");
        } else {
            System.out.println("(^_^) Estoy bien");
            System.out.println(" /|_|\\");
            System.out.println("  | |");
        }

    }
    private static void comer() {
        if (saciedad < 10) {
            saciedad = Math.min(10, saciedad + 4);
            diversion = Math.max(0, diversion - 1);
            mostrarEstado();
        } else {
            System.out.println("No tengo hambre");
        }
    }

    private static void jugar() {
        if (diversion < 10) {
            diversion = Math.min(10, diversion + 4);
            saciedad = Math.max(0, saciedad - 1);
            energia = Math.max(0, energia - 2);
            mostrarEstado();
        } else {
            System.out.println("Ahora no me apetece jugar");
        }
    }

    private static void dormir() {
        if (energia < 10) {
            energia = Math.min(10, energia + 4);
            saciedad = Math.max(0, saciedad - 2);
            diversion = Math.max(0, diversion - 1);
            mostrarEstado();
        } else {
            System.out.println("No tengo sueño");
        }
    }
    private static void acariciar() {
        if (diversion < 10) {
            diversion = Math.min(10, diversion + 1);
            energia = Math.max(0, energia - 1);
            System.out.println("¡Gracias por acariciarme!");
            mostrarEstado();
        } else {
            System.out.println("¡Ya estoy muy contento!");
        }
    }
}