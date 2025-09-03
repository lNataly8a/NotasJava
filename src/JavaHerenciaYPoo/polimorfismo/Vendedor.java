package JavaHerenciaYPoo.polimorfismo;

import java.sql.SQLOutput;

public class Vendedor extends Empleado{

    public Vendedor(String nombre, double salario) {
        super(nombre, salario);
    }

    @Override
    public void trabajar() {
        System.out.println("El vendedor está cerrando la venta!!");
    }
}
