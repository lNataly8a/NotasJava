package TallerJavaBucles;
import java.util.Scanner;

public class CajaRegistradora {
    public static void caja(){
    Scanner scanner = new Scanner(System.in);
    int opcion;
    double total = 0;
    do {
        // Mostrar menú
        System.out.println("\n=== Menú Comida Rápida ===");
        System.out.println("1. Hamburguesa - $20");
        System.out.println("2. Papas - $10");
        System.out.println("3. Refresco - $5");
        System.out.println("4. Salir y pagar");
        System.out.print("Seleccione una opción: ");
        opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                total += 50;
                System.out.println("Agregaste una Hamburguesa.");
                break;
            case 2:
                total += 30;
                System.out.println("Agregaste unas Papas.");
                break;
            case 3:
                total += 20;
                System.out.println("Agregaste un Refresco.");
                break;
            case 4:
                System.out.println("Finalizando pedido...");
                break;
            default:
                System.out.println("Opción inválida, intenta de nuevo.");
        }
    } while (opcion != 4);
    System.out.println("\nTotal a pagar: $"+total);
    System.out.print("Ingrese el monto con el que va a pagar: $");
    double pago = scanner.nextDouble();

    if(pago >=total){
        double cambio = pago - total;
        System.out.println("Pago recibido. Su cambio es: $" + cambio);
    }else{
        System.out.println("Monto insuficiente. Faltan: $" + (total - pago));
    }
        System.out.println("¡Gracias por su compra!");
    }
}
