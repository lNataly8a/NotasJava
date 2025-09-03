package JavaHerenciaYPoo.herencia;

public class Moto extends Vehiculo{
    private int numLlantas;

    public Moto(String marca, String modelo, int anio, int numLlantas) {
        super(marca, modelo, anio);
        this.numLlantas = numLlantas;
    }

    public void lucecitasLed(){
        System.out.println("Encendió las luces led de la moto");
    }

    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Número de lantas: " + numLlantas);
    }
}
