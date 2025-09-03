package FundamentosPo.cuentaBancaria;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //! Instancio el objeto usando constructor vacío
        cuentaBancaria cuenta1 = new cuentaBancaria();
        cuenta1.titular = "David";
        cuenta1.numeroCuenta = 1234567;
        cuenta1.saldo = 500000;
        System.out.println("Titular: " + cuenta1.titular);
        System.out.println("Titular: " + cuenta1.numeroCuenta);
        System.out.println("Titular: " + cuenta1.saldo);

        //! Instancio el objeto usando constructor con parametros
        cuentaBancaria cuenta2 = new cuentaBancaria("Ana", 123, 600000);
        System.out.println("Titular: " + cuenta2.titular);
        System.out.println("# Cuenta: " + cuenta2.numeroCuenta);
        System.out.println("Saldo: " + cuenta2.saldo);

        cuentaBancaria cuenta3 = new cuentaBancaria("Nata", 12345);
        System.out.println("Titular: " + cuenta3.titular);
        System.out.println("# Cuenta: " + cuenta3.numeroCuenta);
        System.out.println("Saldo: " + cuenta3.saldo);



    }
}
