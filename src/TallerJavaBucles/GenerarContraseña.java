package TallerJavaBucles;

import java.util.Random;
import java.util.Scanner;

public class GenerarContraseña {
    public static void contraseña(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la longitud de la contraseña: ");
        int longitud = scanner.nextInt();
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()_-+=<>?/{}[]";
        Random random = new Random();
        StringBuilder contrasena = new StringBuilder();

        for (int i = 0; i < longitud; i++) {
            int indice = random.nextInt(caracteres.length());
            contrasena.append(caracteres.charAt(indice));
        }
        System.out.println("Contraseña generada: " + contrasena);

    }
}
