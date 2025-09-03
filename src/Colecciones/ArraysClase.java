package Colecciones;

import java.util.Arrays;

public class ArraysClase {
    //! Estructura fija
    public static void arrayEj1(){
        int[] numeros = new int[5];
        numeros[0] = 1;
        numeros[1] = 2;
        numeros[2] = 3;
        numeros[3] = 4;
        numeros[4] = 5;
        //numeros[5] = 5;

        String[] comida = {"papitas", "Hamburguesa"};

        //! Acceder a la info
        int primerNumero = numeros[0];
        System.out.println(primerNumero);
        String segundaComida = comida[1];
        System.out.println(segundaComida);

        //! Modificar los elementos
        numeros[2] = 10;
        comida[1] = "Pollo";

        System.out.println(Arrays.toString(numeros));
        System.out.println(Arrays.toString(comida));

        //! Recorriendo el Array
        for(int i = 0; i < numeros.length; i++){
            System.out.println("Desde el for tradicional: " + numeros[i]);
        }
        for(int numero : numeros){
            System.out.println("Desde el for: " + numero);
        }
        //for (String comida : comidas){
        //    System.out.println(comida);
        //}
    }
}
