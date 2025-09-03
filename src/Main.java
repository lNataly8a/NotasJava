import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /// ! Variables espacio de memoria que tiene asociado un nombre

        ///  * Declaración = tipo de dato y nombre de la variable
        /// * Definición = tipo de dato y nombre de la variable, darle o no valor a la variable
        ///  * Asignación = Dando valor a la variable que ya fue declarada

        //! TipoDeDato nombreDeVariable;
        int numeroUno = 1;
        int numeroDos;
        numeroDos = 2;

        //! Error, necesita que le diga que tipo de dato es esa variable
        // numeroTres = 0;

        //? Tipos de datos primitivos:

        //* Tipos de datos enteros (byte, short, int, Long)

        byte numByte = 127;
        final short numShort = 32767;
        final int numInt = 2147483647;
        long numLog = 922372036775808L;

        System.out.println("NumByte" + numByte);
        System.out.println("numShort" + numShort);
        System.out.println("numInt" + numInt);
        System.out.println("Numlong" + numLog);

        //! Float y double
        double numDouble = 0.123456789012345;
        float numFloat = 0.123456789012345f;
        System.out.println("numDouble" + numDouble);
        System.out.println("numFloat" + numFloat);

        //! Tipo de dato Booleano
        boolean t = true;
        boolean f = false;

        System.out.println("True" + t);
        System.out.println("False" + f);

        //! String
        String cadenaTexto ="abcd";
        System.out.println("Cadena de Texto" + cadenaTexto);
        System.out.println(cadenaTexto.length());
        System.out.println(cadenaTexto.toLowerCase());
        System.out.println(cadenaTexto.toUpperCase());
        char letra = 'A';

        //? Inferencia

        var numEntero = 10;
        System.out.println("Num entero" + numEntero);

        var nombre = "Andres";
        System.out.println("Nombre" + nombre);

        //* Casteo
        //! Implicita
        int numEntero1 = 8;
        System.out.println("Como entero: " + numEntero1);
        double miDouble = numEntero1;
        System.out.println("Como double: " + miDouble);

        //! Explicito
        double miOtroDouble = 10.5;
        System.out.println("Mi otro double: " + miOtroDouble);
        int numeroEntero2 = (int) miOtroDouble;
        System.out.println("Numero Entero: " + numeroEntero2);

        // le quita los decimales
        double precio = 9.99;
        int precioInt = (int) precio;
        System.out.println("Precio: " + precioInt);

        int a = 5;
        int b = 2;
        double division = (double) a/b;
        System.out.println("Resultado Division: " + division);

        //! Operadores aritmetricos

        System.out.println("suma"+(2+2));
        System.out.println("resta"+(2-2));
        System.out.println("multi"+(2*2));
        System.out.println("division"+(2/2));
        System.out.println("modulo"+(2%2));

        int entero2 = 100;
        entero2++;
        System.out.println(entero2);
        entero2--;
        System.out.println(entero2);

        //asignacion
        int entero3 = 200;
        System.out.println(entero3 += 10);
        System.out.println(entero3 -= 10);
        System.out.println(entero3 *= 10);
        System.out.println(entero3 /= 10);
        System.out.println(entero3 %= 10);


        // Interaccion
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa tu nombre aqui: ");
        String valorIngresado = scanner.nextLine();
        System.out.println("Tu nombre es: " + valorIngresado);
        //System.out.print("Tu nombre es: " + valorIngresado);


        System.out.println("Ingrese su edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine(); //Limpiar el buffer
        System.out.println("Tu edad es: " + edad);

        System.out.printf("Precio: %.2f$", 9.99);

        scanner.close();
    }
}