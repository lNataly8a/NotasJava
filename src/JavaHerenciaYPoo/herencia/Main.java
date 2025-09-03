package JavaHerenciaYPoo.herencia;

//Sintaxis
//! extends
//! Super()
//! class padre { }
//! Class Hijo extends Padre{ }
public class Main {
    public static void main(String[] args){

        Carro miCarro = new Carro("Renault", "Twingo", 2025, 3);

        miCarro.mostrarInfo();
        miCarro.descapotable();

        Moto miMoto = new Moto("Yamaha R1", "Yamaha", 2025, 2);

        miMoto.mostrarInfo();
        miMoto.lucecitasLed();
    }
}
