package JavaPooAvanzado.Ejercicio2.app;

import JavaPooAvanzado.Ejercicio2.model.InventarioService;
import JavaPooAvanzado.Ejercicio2.model.Producto;

public class Main {
    public static void main(String[] args) {
        InventarioService inventario = new InventarioService();

        // Crear productos
        Producto p1 = new Producto("Laptop", 5, 2500);
        Producto p2 = new Producto("Mouse", 10, 25);
        Producto p3 = new Producto("Teclado", 8, 45);

        // Agregar al inventario
        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);

        // Mostrar estado inicial
        inventario.mostrarInventario();

        // Vender productos
        System.out.println("\n--- Venta ---");
        inventario.venderProducto("Laptop", 2);
        inventario.venderProducto("Mouse", 15); // stock insuficiente
        inventario.mostrarInventario();

        // Reponer productos
        System.out.println("\n--- Reposición ---");
        inventario.reponerProducto("Mouse", 20);
        inventario.mostrarInventario();

        // Intentar modificar directamente (esto genera error de compilación si lo descomentas)
        // p1.stock = -10;   // ❌ stock es privado
        // p2.precio = 0;    // ❌ precio es privado
    }
}
