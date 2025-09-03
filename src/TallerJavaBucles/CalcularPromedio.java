package TallerJavaBucles;

import java.util.Scanner;

public class CalcularPromedio {
    public static void promedio(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de calificaciones: ");
        int cantidad = scanner.nextInt();
        double suma = 0;

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingrese la calificación " + i + ": ");
            double nota = scanner.nextDouble();
            suma += nota;
        }

        double promedio = suma / cantidad;
        System.out.printf("\nPromedio final: %.2f\n", promedio);
        if (promedio < 6) {
            System.out.println("Resultado: Reprobado");
        } else if (promedio < 8) { // equivale a 6 <= promedio < 8
            System.out.println("Resultado: Aprobado");
        } else {
            System.out.println("Resultado: Excelente");
        }
    }
}
