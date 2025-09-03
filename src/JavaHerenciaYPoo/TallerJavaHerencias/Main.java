package JavaHerenciaYPoo.TallerJavaHerencias;

public class Main {
    public static void main(String[] args) {

        Empleado empleado1 = new EmpleadoSueldoFijo("Juan", 10, 1000.0, 3);
        //Constructor sobrecargado
        Empleado empleado2 = new EmpleadoSueldoFijo("Andrea", 11, 1200.0);
        Empleado empleado3 = new EmpleadoPorHoras("Pepe", 12, 10.0, 120);

        //Arreglo polimorfismo
        Empleado[] empleados = {empleado1, empleado2, empleado3};
        for (Empleado emp : empleados) {
            System.out.println("Empleado: " + emp.getNombre());
            System.out.println("Código: " + emp.getCodigo());
            System.out.println("Tipo: " + emp.getTipo());
            System.out.println("Salario: $" + emp.calcularSalario());
        }
    }
}
