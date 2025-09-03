package TallerJavaBucles;

import java.util.Scanner;

public class CajeroAutomatico {
    public static void menu(){
        Scanner scanner = new Scanner(System.in);
        double saldo = 1000.0; // saldo inicial
        int opcion;
        do {
            System.out.println("\n===== Cajero Automático =====");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            if (opcion == 1) {
                System.out.println("Su saldo actual es: $" + saldo);

            } else if (opcion == 2) {
                System.out.print("Ingrese la cantidad a retirar: $");
                double retiro = scanner.nextDouble();
                if (retiro > saldo) {
                    System.out.println("Fondos insuficientes.");
                } else if (retiro <= 0) {
                    System.out.println("Cantidad inválida.");
                } else {
                    saldo -= retiro;
                    System.out.println("Retiro exitoso. Su nuevo saldo es: $" + saldo);
                }
            } else if (opcion == 3) {
                System.out.print("Ingrese la cantidad a depositar: $");
                double deposito = scanner.nextDouble();
                if (deposito <= 0) {
                    System.out.println("Cantidad inválida.");
                } else {
                    saldo += deposito;
                    System.out.println("Depósito exitoso. Su nuevo saldo es: $" + saldo);
                }
            } else if (opcion == 4) {
                System.out.println("Gracias por usar el cajero. ¡Hasta pronto!");

            } else {
                System.out.println("Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 4);
    }
}
