package Funciones.Banco;

public class Funcion {
    public static String Saludo(String nombre){
        return  "Hola " + nombre + "bienvenido al Banco Papitas, por favor espere unos minutos para poder atenderlo.";
    }
    public static double Intereses(double monto, double interes, double tiempo){
    double interesTotal = monto * interes * tiempo;
    return interesTotal;
    }
}
