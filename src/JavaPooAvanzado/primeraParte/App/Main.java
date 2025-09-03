package JavaPooAvanzado.primeraParte.App;

import JavaPooAvanzado.primeraParte.model.Empleado;

public class Main {
    public static void main(String[] args){
        Empleado nuevoEmpleado = new Empleado("johana",5000000,"desarrollo",25);
        System.out.println(nuevoEmpleado.nombre);
    }
}
