package TallerJavaBucles;

import java.util.Scanner;

public class CalcularDescuento {
    public static void descuento(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el precio del producto: $");
        double precio = scanner.nextDouble();

        System.out.println("\n--- Descuentos disponibles ---");
        for (int descuento = 10; descuento <= 50; descuento += 10) {
            double precioConDescuento = precio - (precio * descuento / 100);
            System.out.println(descuento + "% de descuento: $" + precioConDescuento);
        }
    }
}
