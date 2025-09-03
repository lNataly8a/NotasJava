package JavaPooAvanzado.terceraParte.app;

import JavaPooAvanzado.terceraParte.modal.Cuenta;

public class Main {
    public static void main(String[] args){

        Cuenta cuenta1 = new Cuenta("Daniel", 1000);
        System.out.println(cuenta1.titular + " " + cuenta1.getSaldo());
        //cuenta1.titular = "papitas";
        //System.out.println(cuenta1.titular);
        cuenta1.setSaldo(1500);
        System.out.println(cuenta1.getSaldo());
        cuenta1.titular = "";
        System.out.println(cuenta1.titular);
        //cuenta1.saldo = 1000;
        //cuenta1.depositar(-1500);
        cuenta1.depositar(1500);
        System.out.println(cuenta1.getSaldo());

    }
}
