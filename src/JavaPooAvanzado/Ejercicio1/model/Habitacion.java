package JavaPooAvanzado.Ejercicio1.model;

import java.sql.SQLOutput;

public class Habitacion {
    public int numero;
    private double precio;
    private boolean disponibilidad;

    public Habitacion(int numero, double precio){
        this.numero = numero;
        this.precio = precio;
        this.disponibilidad = true;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public boolean getDisponibilidad() {
        return disponibilidad;
    }


    public void reservar(){
        if (disponibilidad){
            System.out.println("Ha reservado la habitación");
            setDisponibilidad(false);
        } else{
            System.out.println("La habitación ya está reservada");
        }
    }
    public void liberar(){
        if (!disponibilidad){
            System.out.println("Ha liberado la habitación");
            setDisponibilidad(true);
        } else{
            System.out.println("Error: La habitación se encuentra disponible");
        }
    }

}
