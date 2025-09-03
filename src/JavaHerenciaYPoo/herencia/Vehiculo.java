package JavaHerenciaYPoo.herencia;

//! Clase Padre
public class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int anio;

    public Vehiculo() {
    }

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    //! Metodos
    public void arrancar(){
        System.out.println("El vehículo arrancó");
    }

    public void mostrarInfo(){
        System.out.println("El vehículo de Marca: " + marca + " modelo: " + modelo + " año: " + anio);
    }
}
