package JavaPooAvanzado.Ejercicio1.model;

import java.util.ArrayList;
import java.util.List;

public class ReservaService {
    private List<Habitacion> habitaciones;

    public ReservaService() {
        habitaciones = new ArrayList<>();
    }

    public void agregarHabitacion(Habitacion habitacion) {
        habitaciones.add(habitacion);
    }

    public void eliminarHabitaciones(Habitacion habitacion) {
        habitaciones.remove(habitacion);
    }

    public void reservarHabitacion(int numero) {
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numero) {
                System.out.println("Ha reservado la habitación");
                h.setDisponibilidad(false);
            } else {
                System.out.println("La habitación ya está reservada");
                break;
            }
        }
    }

    public void liberarHabitacion (int numero){
        for (Habitacion h : habitaciones) {
            if (h.getNumero() == numero) {
                System.out.println("Ha liberado la habitación");
                h.setDisponibilidad(true);
            } else {
                System.out.println("Error: La habitación se encuentra disponible");
                break;
            }
        }

    }
    public void mostrarEstadoHabitaciones() {

        for (Habitacion h : habitaciones) {
            String mensaje = h.getDisponibilidad() ? "Disponible" : "No Disponible";
            System.out.println("La habitación: " + h.getNumero() + " | Se encuentra: " + mensaje);
        }
    }

    public void mostrarEstadoHabitaciones(int numero) {
        for (Habitacion h : habitaciones) {
            if(h.getNumero() == numero) {
                String mensaje = h.getDisponibilidad() ? "Disponible" : "No Disponible";
                System.out.println("La habitación: " + h.getNumero() + " | Se encuentra: " + mensaje);
            } else {
                System.out.println("Error: No se encuentra la habitación");
                break;
            }
        }
    }
}
