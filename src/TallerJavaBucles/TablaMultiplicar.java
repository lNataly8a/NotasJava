package TallerJavaBucles;

import java.util.Scanner;

public class TablaMultiplicar {
    public static void multiplicar() {
        Scanner scanner = new Scanner(System.in);
        int numero;
        System.out.print("Ingrese un número del 1 al 10: ");
        numero = scanner.nextInt();

        while (numero < 1 || numero > 10) {
            System.out.println("Número inválido. Debe estar entre 1 y 10.");
            System.out.print("Ingrese un número del 1 al 10: ");
            numero = scanner.nextInt();
        }
        System.out.println("\nTabla de multiplicar del " + numero + ":");
        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }
    }
}
