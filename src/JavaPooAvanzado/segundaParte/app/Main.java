package JavaPooAvanzado.segundaParte.app;

import JavaPooAvanzado.segundaParte.modal.Estudiante;

public class Main {
    public static void main(String[] args){
        Estudiante estudiante1 = new Estudiante();
        Estudiante estudiante2 = new Estudiante("Syndy", "Suarez", 123);

        //estudiante2.nombre

        System.out.println(estudiante2.nombre);
        //System.out.println(estudiante2.apellido);
        System.out.println("El nombre del estudiante2 es: " + estudiante2.nombre);
        System.out.println("El nombre del estudiante2 es: " + estudiante2.getNombre());
        System.out.println("El apellido del estudiante2 es: " + estudiante2.getApellido());
        System.out.println("El codigo del estudiante2 es: " + estudiante2.getCodigo());

        estudiante1.setNombre("Johana");
        estudiante1.setApellido("Correa");
        estudiante1.setCodigo(1234);

        System.out.println("El nombre del estudiante 1 : " + estudiante1.nombre);
        System.out.println("El apellido del estudiante 1 es: " + estudiante1.getApellido());
        System.out.println("El codigo del estudiante 2 es: " + estudiante1.getCodigo());
    }
}
