package FlujoDeControl;

import java.util.Scanner;


public class ifElse {
    public static void teoria(){

        //! Una estructura que controla el flujo
        //* Sintaxis básico
        boolean condicion = true;
        if(condicion){
            //Código si la condición es true
        } else{
            //Si la condición fue false
        }

    }

    public static void soloIf(){
        int edad = 50;
        if(edad >= 18){
            System.out.println("Genial! Puedes ingresar!");
        }
        System.out.println("Hola");
    }

    public static void ifConElse(int edad){
        if(edad>=18){
            System.out.println("Genial! Puedes ingresar!");
        } else{
            System.out.println("Upss no puedes ingresar!");
        }
    }

    public static void ifAnidados(){
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa tu edad: ");
        int edad = entrada.nextInt();
        entrada.nextLine();
        System.out.println("¿Tienes cédula? (true/false)");
        boolean cedula = entrada.nextBoolean();
        if (edad >= 18){
            if (cedula){
                System.out.println("Genial! Puedes ingresar!");
            } else {
                System.out.println("Necesita Cédula!");
            }
        }else {
            System.out.println("Upss eres menor de edad");
        }
    }

    public  static void notas(int nota){
        if (nota >= 50){
            System.out.println("Pasaste, muy bien");
        } else if (nota >= 35) {
            System.out.println("Pasaste, PERO RASPANDO");
        }else {
            System.out.println("Perdiste, a recuperar");
        }
    }

    public  static void parImpar(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese un número: ");
        int numero = scanner.nextInt();
        if (numero % 2 == 0){
            System.out.println("El número es Par: ");
        }else {
            System.out.println("El numero es Impar: ");
        }
    }
    public  static void Casino(){
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa tu edad: ");
        int edad = entrada.nextInt();
        entrada.nextLine();
        System.out.println("¿Con cuánto dinero ingresa: ?)");
        float dinero = entrada.nextFloat();
        if (edad >= 18)
            if (dinero >=100 ){
                System.out.println("Puede Ingresar");
            }else {
                System.out.println("No tiene dinero suficiente");
            }else {
            System.out.println("Usted es menor de edad");
        }
    }
}