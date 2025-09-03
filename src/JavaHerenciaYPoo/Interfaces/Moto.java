package JavaHerenciaYPoo.Interfaces;

public class Moto implements Vehiculo, Trancon{

    @Override
    public void acelerar(int velocidad) {
        System.out.println("La moto acelera a " + velocidad + " Km");
    }

    @Override
    public void frenar() {
        System.out.println("La moto frenó");
    }

    @Override
    public void evitarTrancon() {
        System.out.println("lero lero soy moto y puedo evitar el trancon");
    }
}
