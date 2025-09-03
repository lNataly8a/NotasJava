package FundamentosPo.cuentaBancaria;

import java.util.Scanner;

public class cuentaBancaria {
    String titular;
    int numeroCuenta;
    double saldo;

    public cuentaBancaria(){
    }

    public cuentaBancaria(String titular, int numeroCuenta, double saldo){
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public cuentaBancaria(String titular, int numeroCuenta){
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = 0;
    }

    //! Metodos
//    Scanner scanner = new Scanner(System.in);
//    System.out.println("Bienvenido, seleccione una opción");
//    System.out.println("__________________________________________");
//    System.out.println("///////////////////MENÚ/////////////////");
//    System.out.println("1.Mostrar Información");
//    System.out.println("2.Depositar");
//    System.out.println("3.Retirar");
//    int opcion = scanner.nextInt();
//
//    public void mostrarInfo(String titular, int saldo, int cuenta){
//        System.out.println("Nombre del titular: " + saldo + " #Cuenta: " + cuenta + " Su saldo es: " + saldo);
//    }
//    public void depositar(){
//        int saldo = 0;
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Ingrese el valor a depositar");
//        int valor = scanner.nextInt();
//        int suma = saldo+valor;
//    }
//    public void retirar(){
//    }


}
