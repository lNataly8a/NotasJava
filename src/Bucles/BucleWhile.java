package Bucles;

import java.util.Scanner;

public class BucleWhile {
    //while --> "Mientras"
    // Inicializacion
    // While (condicion){
        //cuerpo del bucle
        //actualizacion
    //}
    public static void porContador(){
        int contador = 0;
        while (contador<10){
            System.out.println("Estoy en la vuelta: " + contador);
            contador ++;
        }
        System.out.println(contador);
    }

    public static void pasarOno(){
        boolean bandera = true;
        Scanner scanner = new Scanner(System.in);
        String respuesta;

        while (bandera){
            System.out.println("¿Quieres pasar el curso? (Si/No)");
            respuesta = scanner.nextLine();

            if(respuesta.equalsIgnoreCase("si")){
                System.out.println("Genial");
                bandera = false;
            } else {
                System.out.println("¿segurx?");
            }
        }
    }

    public static void validacionUsuario(){
        Scanner scanner = new Scanner(System.in);
        String usuario = "admin";
        String contraseña = "1234";
        boolean autenticacion = false;
        int intentos = 3;

        while(intentos > 0 && !autenticacion){
            System.out.println("Usuario:" );
            String usuarioR = scanner.nextLine();
            System.out.println("Contraseña: ");
            String contra = scanner.nextLine();

            if (usuarioR.equals(usuario) && contra.equals(contraseña)){
                autenticacion = true;
                System.out.println("Login correcto");
            } else {
                intentos--;
                if(intentos>0){
                    System.out.println("Intentos restantes: " + intentos);
                } else {
                    System.out.println("Se te acabaron los intentos, cuenta bloqueada");
                    break;
                }
            }
            if (autenticacion){
                System.out.println("Accediendo a tu cuenta");
            }
        }
    }

}
