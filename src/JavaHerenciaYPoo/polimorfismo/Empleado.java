package JavaHerenciaYPoo.polimorfismo;

public class Empleado {
    protected String nombre;
    protected double salario;

    public Empleado() {
    }

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    //! Metodos que luego serán usados para sobreescribirlos

    public void trabajar(){
        System.out.println(nombre + " Está trabajando");
    }
}
