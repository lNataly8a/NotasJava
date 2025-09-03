package JavaHerenciaYPoo.polimorfismo;

public class Main {
    public static void main(String[] args) {
        Empleado empleado1 = new Empleado();
        Empleado vendedor1 = new Vendedor("Pepitu", 2000);
        SuperVisor supervisor1 = new SuperVisor("Pepito", 5000);
        Empleado[] empleados = {
                new SuperVisor("Migue", 5000),
                new Vendedor("Pepita", 5000)
        };

        for(Empleado empled : empleados){
            empled.trabajar();
        }
    }
}
