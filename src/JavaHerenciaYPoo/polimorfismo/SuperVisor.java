package JavaHerenciaYPoo.polimorfismo;

public class SuperVisor extends Empleado{
    private int personasAcargo;

    public SuperVisor(String nombre, double salario) {
        super(nombre, salario);
    }

    public void trabajar(){
        System.out.println("Esta revisando la última entrega");
    }

}
