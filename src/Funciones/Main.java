package Funciones;

import static Funciones.Funciones.*;
import static java.lang.Math.*;

public class Main {
    public static void main(String[] args){
        Funciones.SaludarSinArg();
        Funciones.Saludar("Andres");
        Funciones.SaludarConEdad("Pedro", 100);

        String saludo = generarSaludo("Ana");
        System.out.println(saludo.toUpperCase());

        int sumas = Sumar(2, 28);
        System.out.println(sumas);
        System.out.println(sumas * 5);
        System.out.println(sumas * 10);

        //! String
        String email = "micorreo@papitas.com";
        String password = "Hola123";

        System.out.println("Longitud del email: " + email.length());
        System.out.println("Es valido el email si tiene un @ : " + email.contains("@"));
        System.out.println("El primer caracter es: " + email.charAt(0));
        System.out.println("Contraseña sin espacios: " + password.trim());

        //! Math
        System.out.println("Potencia " + Math.pow(2,3));
        System.out.println("Raiz " + sqrt(16));
        System.out.println("Redonderar " + round(19.66));
        System.out.println("Aleatorio " + random()); // 0 - 1

        // ID de Usuario
        int id = (int)(random() * 1000);
        System.out.println("id: " + id);
    }
}
