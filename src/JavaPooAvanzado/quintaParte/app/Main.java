package JavaPooAvanzado.quintaParte.app;

public class Main {
    public static void main(String[] args){

//        try {
//            int x = 10 / 0;
//        } catch (ArithmeticException e) {
//            System.out.println("No se puede dividir entre cero");
//        }
//        System.out.println("Esto se imprime?");

        Reserva reserva1 = new Reserva();
        try {
            reserva1.setPasajeros(0);
        } catch (IllegalArgumentException e){
            System.out.println("Error al crear la reserva, " + e.getMessage());
        }
        System.out.println("Esto debería seguir sirviendo");
    }
}
