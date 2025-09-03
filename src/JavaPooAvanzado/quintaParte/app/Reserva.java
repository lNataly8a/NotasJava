package JavaPooAvanzado.quintaParte.app;

public class Reserva {
    private int pasajeros;
    public void setPasajeros(int pasajeros){
        if(pasajeros <= 0){
            throw new IllegalArgumentException("Debe haber almenos 1 pasajero");
        }
        this.pasajeros = pasajeros;
    }
}
