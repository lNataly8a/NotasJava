package TallerJavaBucles;

import java.util.ArrayList;
import java.util.Scanner;

public class AsistenciaClase {
    public static void asistencia(){
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> presentes = new ArrayList<>();
        ArrayList<String> ausentes = new ArrayList<>();
        System.out.print("Ingrese el número total de estudiantes: ");
        int totalEstudiantes = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        for (int i = 1; i <= totalEstudiantes; i++) {
            System.out.print("Ingrese el nombre del estudiante " + i + ": ");
            String nombre = scanner.nextLine();

            System.out.print("¿Está presente? (S/N): ");
            String respuesta = scanner.nextLine().trim().toUpperCase();

            if (respuesta.equals("S")) {
                presentes.add(nombre);
            } else {
                ausentes.add(nombre);
            }
        }

        System.out.println("\n===== Lista de Asistencia =====");
        System.out.println("Presentes (" + presentes.size() + "):");
        for (String p : presentes) {
            System.out.println("- " + p);
        }
        System.out.println("\nAusentes (" + ausentes.size() + "):");
        for (String a : ausentes) {
            System.out.println("- " + a);
        }
    }
}
