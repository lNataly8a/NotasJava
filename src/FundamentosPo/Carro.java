package FundamentosPo;
//! Aqui estoy definiendo una clase
//! Con sus respectivos atributos
public class Carro {
    //! Aqui van los atributos
    String marca;
    String color;
    int modelo;
    int kilometraje;

    public Carro(){
    }

    public Carro(String marca, String color, int modelo, int kilometraje){
        this.marca = marca;
        this.color = color;
        this.kilometraje = kilometraje;
    }

    //! Metodos
    public void acelerar(){
        System.out.println("El carro de marca " + marca + " está arrancando");
    }

    public void frenar(){
        System.out.println("El carro de marca " + marca + " está frenando");
    }

    public void mostrarInfo(){
        System.out.println("El carro de marca " + marca + " de color " + color + " modelo " + modelo + " tiene " + kilometraje + "Km");
    }
}
