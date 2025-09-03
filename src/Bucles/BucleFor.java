package Bucles;

import java.util.Random;
import java.util.Scanner;

public class BucleFor {
    // for (inicio; condicion; actualizacion){
    //
    // }

    public static void contador1a5() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Numero: " + i);
        }
    }

    public static void cuentacd() {
        for (int i = 0; i <= 10; i++) {
            System.out.println("Vuelta #" + i);
        }
    }

    public static void contarDsc() {
        for (int i = 10; i >= 0; i--) {
            System.out.println("Vuelta #" + i);
        }
    }

    public static void numPare() {
        for (int i = 1; i <= 20; i += 2) {
            System.out.println("Los pares son: " + i);
        }
    }

    public class PiedraPapelTijera {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Random rand = new Random();

            int puntosJugador = 0;
            int puntosComputadora = 0;

            System.out.println("🎮 Bienvenido a Piedra, Papel o Tijera - Mejor de 3");
            System.out.println("Primero en llegar a 3 puntos gana.\n");

            // Mientras nadie llegue a 3 puntos
            while (puntosJugador < 3 && puntosComputadora < 3) {
                // Elección del jugador
                System.out.print("Elige (PIEDRA, PAPEL, TIJERA): ");
                String eleccionJugador = sc.nextLine().trim().toUpperCase();

                // Validar entrada
                if (!eleccionJugador.equals("PIEDRA") &&
                        !eleccionJugador.equals("PAPEL") &&
                        !eleccionJugador.equals("TIJERA")) {
                    System.out.println("❌ Opción inválida. Intente de nuevo.\n");
                    continue;
                }

                // Elección aleatoria de la computadora
                String[] opciones = {"PIEDRA", "PAPEL", "TIJERA"};
                String eleccionComputadora = opciones[rand.nextInt(3)];

                System.out.println("💻 La computadora eligió: " + eleccionComputadora);

                // Determinar el ganador de la ronda
                if (eleccionJugador.equals(eleccionComputadora)) {
                    System.out.println("🤝 ¡Empate! No se suman puntos.");
                } else if (
                        (eleccionJugador.equals("PIEDRA") && eleccionComputadora.equals("TIJERA")) ||
                                (eleccionJugador.equals("TIJERA") && eleccionComputadora.equals("PAPEL")) ||
                                (eleccionJugador.equals("PAPEL") && eleccionComputadora.equals("PIEDRA"))
                ) {
                    System.out.println("✅ Ganaste esta ronda.");
                    puntosJugador++;
                } else {
                    System.out.println("❌ La computadora gana esta ronda.");
                    puntosComputadora++;
                }

                // Mostrar marcador
                System.out.println("Marcador: Jugador " + puntosJugador + " - Computadora " + puntosComputadora + "\n");
            }

            // Anunciar ganador final
            if (puntosJugador == 3) {
                System.out.println("🎉 ¡Felicidades! Ganaste la partida.");
            } else {
                System.out.println("💻 La computadora ganó la partida. ¡Suerte para la próxima!");
            }

            sc.close();
        }

        public class TotalCompra {

            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                double total = 0;

                System.out.print("Ingrese la cantidad de productos: ");
                int cantidadProductos = sc.nextInt();

                for (int i = 1; i <= cantidadProductos; i++) {
                    System.out.print("Ingrese el precio del producto " + i + ": ");
                    double precio = sc.nextDouble();
                    total += precio;
                }

                System.out.println("El total de la compra es: $" + total);

                sc.close();
            }
        }

        public static void notas() {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Ingresa la cantidad de notas a promediar: ");
            int cantidad = scanner.nextInt();
            scanner.nextLine();
            double suma = 0;
            for (int i = 1; i <= cantidad; i++) {
                System.out.print("Ingrese la nota " + i + ": ");
                double nota = scanner.nextDouble();
                suma += nota;
            }
            double promedio = suma / cantidad;
            System.out.printf("\nPromedio final: %.2f%n", promedio);
            if (promedio >= 6.0) {
                System.out.println("El estudiante aprobó.");
            } else {
                System.out.println("El estudiante necesita mejorar.");
            }
        }
    }
}
