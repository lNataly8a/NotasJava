package JavaHerenciaYPoo.herencia;

//! Clase hija
public class Carro extends Vehiculo{
    private int numPuertas;

    public Carro(String marca, String modelo, int anio, int numPuertas) {
        super(marca, modelo, anio);
        this.numPuertas = numPuertas;
    }

    public void descapotable(){
        System.out.println("Al carro se le quitó el techo");
    }

    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Número de puertas: " + numPuertas);
    }
}
