package TallerJavaMetodos;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Metodo {

    // Ejercicio 1 Sistema de Conversión de Unidades
    public static void Conversion(double metros, double kilogramos, double celsius){
        double centimetros = metros * 100;
        double libras = kilogramos * 2.20462;
        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("=== SISTEMA DE CONVERSIÓN ===");
        System.out.printf("%.2f metros = %.2f centímetros%n", metros, centimetros);
        System.out.printf("%.2f kilogramos = %.2f libras%n", kilogramos, libras);
        System.out.printf("%.2f°C = %.2f°F%n", celsius, fahrenheit);
    }

    //Ejercicio 2 Sistema de Calificaciones
    public static void Calificacion(String nombre, String apellido, String usuario){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese las 3 calificaciones: ");
        System.out.println("1:");
        double calificacion1 = scanner.nextDouble();
        System.out.println("2:");
        double calificacion2 = scanner.nextDouble();
        System.out.println("3:");
        double calificacion3 = scanner.nextDouble();
        double promedio = (calificacion1+calificacion2+calificacion3) / 3;
        String letra;
        String estado = (promedio>=70) ? "APROBADO" : "REPROBADO";
        if (promedio >= 90) letra = "A";
        else if (promedio >= 80) letra = "B";
        else if (promedio >= 70) letra = "C";
        else if (promedio >= 60) letra = "D";
        else letra = "F";
        System.out.println("=== REPORTE DE ESTUDIANTE ===");
        System.out.println("Estudiante: " + apellido.toUpperCase() + ", " + nombre);
        System.out.println("Usuario: " + usuario);
        System.out.printf("Calificaciones: %.1f, %.1f, %.1f%n", calificacion1, calificacion2, calificacion3);
        System.out.printf("Promedio: %.2f%n", promedio);
        System.out.println("Calificación: " + letra);
        System.out.println("Estado: " + estado);
    }

    //Ejercicio 3 Calculadora Avanzada
    public static void Calculadora(){
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        do {
            try {
                System.out.println("=== CALCULADORA CIENTÍFICA ===");
                System.out.println("1. Suma");
                System.out.println("2. Resta");
                System.out.println("3. Multiplicación");
                System.out.println("4. División");
                System.out.println("5. Potencia");
                System.out.println("6. Porcentaje");
                System.out.println("7. Raíz cuadrada");
                System.out.println("8. Salir");
                System.out.println("===============================");
                System.out.println("Seleccione la opción");
                opcion = scanner.nextInt();

                double num1, num2;
                switch (opcion) {
                    case 1:
                        System.out.println("Ingrese el primer valor: ");
                        num1 = scanner.nextDouble();
                        System.out.println("Ingrese el segundo valor: ");
                        num2 = scanner.nextDouble();
                        System.out.println("La suma es: " + (num1 + num2));
                        break;
                    case 2:
                        System.out.println("Ingrese el primer valor: ");
                        num1 = scanner.nextDouble();
                        System.out.println("Ingrese el segundo valor: ");
                        num2 = scanner.nextDouble();
                        System.out.println("La resta es: " + (num1 - num2));
                        break;
                    case 3:
                        System.out.println("Ingrese el primer valor: ");
                        num1 = scanner.nextDouble();
                        System.out.println("Ingrese el segundo valor: ");
                        num2 = scanner.nextDouble();
                        System.out.println("La multiplicación es: " + (num1 * num2));
                        break;
                    case 4:
                        System.out.println("Ingrese el dividendo: ");
                        num1 = scanner.nextDouble();
                        System.out.println("Ingrese el divisor: ");
                        num2 = scanner.nextDouble();
                        if (num2 == 0) {
                            System.out.println("Error: La división entre cero no es valida");
                        } else {
                            System.out.println("La división es: " + (num1 / num2));
                        }
                        break;
                    case 5:
                        System.out.println("Ingrese la base: ");
                        num1 = scanner.nextDouble();
                        System.out.println("Ingrese el exponente: ");
                        num2 = scanner.nextDouble();
                        System.out.println("La potencia es: " + Math.pow(num1, num2));
                        break;
                    case 6:
                        System.out.println("Ingrese el valor: ");
                        num1 = scanner.nextDouble();
                        System.out.println("Ingrese el porcentaje: ");
                        num2 = scanner.nextDouble();
                        System.out.println("El porcentaje es: " + (num1 * num2 / 100));
                        break;
                    case 7:
                        System.out.println("Ingrese el valor: ");
                        num1 = scanner.nextDouble();
                        if (num1 < 0) {
                            System.out.println("Error: no se puede calcular raíz cuadrada de un número negativo.");
                        } else {
                            System.out.println("La raiz cuadrada es: " + Math.sqrt(num1));
                        }
                        break;
                    case 8:
                        System.out.println("Saliendo de la calculadora...");
                        break;
                    default:
                        System.out.println("Opción invalida");
                }
            }   catch (java.util.InputMismatchException e) {
                System.out.println("Error: debe ingresar un número válido.");
                scanner.nextLine();
            }

        } while (opcion != 8);
    }
}
