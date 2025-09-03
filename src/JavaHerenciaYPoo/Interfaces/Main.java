package JavaHerenciaYPoo.Interfaces;

public class Main {
    public static void main(String[] args) {
        Vehiculo carro = new Carro();
        carro.acelerar(100);
        carro.frenar();

        Vehiculo moto = new Moto();
        moto.acelerar(100);
        moto.frenar();
        //! ???
        //! moto.evitarTrancon(); ???

        Moto moto2 = new Moto();
        moto2.evitarTrancon();
    }
}
