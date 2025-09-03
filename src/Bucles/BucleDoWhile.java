package Bucles;

import java.util.Scanner;

public class BucleDoWhile {
    //do{
        // codigo que se ejecuta
    //} while (condicion);
    public static  void revisionDoWhile(){
        int num = 11;
        do{
            System.out.println(num);
            num++;
        }while (num<=10);
    }
    public static void menuPapitas(){
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do{
            System.out.println("Menú Papitas");
            System.out.println("1. Papitas doradas");
            System.out.println("2. Papitas con queso");
            System.out.println("3. Papitas fritas");
            System.out.println("4. salir");
            System.out.println("Elige una opción");
            opcion = scanner.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("Tu eleccion fue papitas doradas");
                    break;
                case 2:
                    System.out.println("Tu eleccion fue papitas con queso");
                    break;
                case 3:
                    System.out.println("Tu opcion fue papitas fritas");
                    break;
                case 4:
                    System.out.println("Gracias por visitarnos");
                    break;
                default:
                    System.out.println("Esa opción no está");
            }
        }while (opcion !=4);
    }

    public static void validacionUsuarioDo() {
        Scanner scanner = new Scanner(System.in);
        String usuario = "admin";
        String contraseña = "1234";
        boolean autenticacion = false;
        int intentos = 3;

        do{
        System.out.println("Usuario:");
        String usuarioR = scanner.nextLine();
        System.out.println("Contraseña: ");
        String contra = scanner.nextLine();

        if (usuarioR.equals(usuario) && contra.equals(contraseña)) {
            autenticacion = true;
            System.out.println("Login correcto");
        } else {
            intentos--;
            if (intentos > 0) {
                System.out.println("Intentos restantes: " + intentos);
            } else {
                System.out.println("Se te acabaron los intentos, cuenta bloqueada");
                break;
            }
        }
        if (autenticacion) {
            System.out.println("Accediendo a tu cuenta");
        }
        }while(intentos > 0 && !autenticacion);
    }

}
