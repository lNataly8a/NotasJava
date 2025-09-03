package Funciones;

public class Funciones {
    // tipoDeRetorno nombreFuncion (parametros){
    // codigo a realizar
    //return valor; "Opcional"
    //}

    public static void SaludarSinArg(){
        System.out.println("Hola a todos");
    }

    public static void Saludar(String nombre){
        System.out.println("Hola " + nombre);
    }

    public static void SaludarConEdad(String nombre, int edad){
        System.out.println("Hola " + nombre + "tienes " + edad);
    }

    public static String generarSaludo(String nombre){
        return "Hola " + nombre;
    }

    public static int Sumar(int a, int b){
        return a+b;
    }

    public static void Sumar2(int a, int b){
        int suma = a + b;
        System.out.println(suma);
    }




}
