package FlujoDeControl.DiasDeLaSemana;

import java.util.Scanner;

public class Switch {
    public static void diaSemana() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese su el número del día de la semana que desea conocer (1-7): ");
        String dia = scanner.nextLine();
        switch (dia) {
            case "1":
                System.out.println("Es Lunes!");
                break;
            case "2":
                System.out.println("Es Martes!");
                break;
            case "3":
                System.out.println("Es Miercoles!");
                break;
            case "4":
                System.out.println("Es Jueves!");
                break;
            case "5":
                System.out.println("Es Viernes!");
                break;
            case "6":
                System.out.println("Es Sabado!");
                break;
            case "7":
                System.out.println("Es Domingo!");
                break;
            default:
                System.out.println("Ingrese un numero de 1 a 7");
        }
    }
}
