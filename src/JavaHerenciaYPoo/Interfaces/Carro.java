package JavaHerenciaYPoo.Interfaces;

public class Carro implements Vehiculo{

    @Override
    public void acelerar(int velocidad) {
        System.out.println("Aceleró a " + velocidad);
    }

    @Override
    public void frenar() {
        System.out.println("Frenó");
    }
}
