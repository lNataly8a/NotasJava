package JavaPooAvanzado.primeraParte.ejemplo1.paquete2;

import JavaPooAvanzado.primeraParte.ejemplo1.paquete1.ClaseA;

public class ClaseB {
    public static void main(String[] args){

        ClaseA objeto1 = new ClaseA();
        System.out.println(objeto1.esPublico);
        objeto1.esPublico = "Hola";
        //System.out.println(objeto1.privado);
        //objeto1.privado = "Hola";
    }
}
