package FlujoDeControl;

import java.util.Scanner;

public class Switch {
    //    public static void teoria() {
    //        switch (variable){
    //            case valor1:
    //                System.out.println("entro al caso 1");
    //                break;
    //            case valor2:
    //                System.out.println("entro al caso 2");
    //                break;
    //            default:
    //                System.out.println("Si nada de arriba fue, entro acá");
    //        }
    //    }
    public static void notas (){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese su calificacion: ");
        String nota = scanner.nextLine();
            switch (nota.toLowerCase()){
                case "a":
                    System.out.println("Excelente");
                    break;
                case "b":
                    System.out.println("Paso raspando");
                    break;
                case "c":
                    System.out.println("Perdió");
                    break;
                default:
                    System.out.println("Nota no valida");
            }
    }
}
