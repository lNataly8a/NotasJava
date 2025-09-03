package JavaPooAvanzado.primeraParte.model;

public class Empleado {
    public static String nombre;
    private double salario;
    protected  String area;
    int edad;

    public Empleado(String nombre, double salario, String area, int edad) {
        this.nombre = nombre;
        this.salario = salario;
        this.area = area;
        this.edad = edad;
    }

    public void mostrarDatos(){
        System.out.println("Nombre: " + nombre);
        System.out.println("salario: " + salario);
        System.out.println("area: " + area);
        System.out.println("edad: " + edad);
    }
}
