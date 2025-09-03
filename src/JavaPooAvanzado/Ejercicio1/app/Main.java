package JavaPooAvanzado.Ejercicio1.app;

import JavaPooAvanzado.Ejercicio1.model.Habitacion;
import JavaPooAvanzado.Ejercicio1.model.ReservaService;

public class Main {
    public static void main(String[] args){
        ReservaService service = new ReservaService();
        Habitacion habitacion1 = new Habitacion(10, 100);
        Habitacion habitacion2 = new Habitacion(12, 150);
        Habitacion habitacion3 = new Habitacion(14, 120);
        Habitacion habitacion4 = new Habitacion(16, 90);

        service.agregarHabitacion(habitacion1);
        service.agregarHabitacion(habitacion2);
        service.agregarHabitacion(habitacion3);
        service.agregarHabitacion(habitacion4);

        System.out.println("Estado inicial:");
        service.mostrarEstadoHabitaciones();

        System.out.println("\nReservar habitación 10");
        service.reservarHabitacion(10);
        service.mostrarEstadoHabitaciones(10);

        System.out.println("\nLiberando habitación");
        service.liberarHabitacion(10);
        service.mostrarEstadoHabitaciones();
    }
}
