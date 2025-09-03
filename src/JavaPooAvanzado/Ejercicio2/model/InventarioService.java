package JavaPooAvanzado.Ejercicio2.model;

import java.util.ArrayList;
import java.util.List;

public class InventarioService {
    private List<Producto> productos;

    public InventarioService() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void mostrarInventario() {
        System.out.println("📦 Estado del inventario:");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    public void venderProducto(String nombre, int cantidad) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                if (p.vender(cantidad)) {
                    System.out.println("✅ Venta realizada: " + cantidad + " de " + nombre);
                } else {
                    System.out.println("❌ No se pudo vender " + cantidad + " de " + nombre);
                }
                return;
            }
        }
        System.out.println("❌ El producto " + nombre + " no existe.");
    }

    public void reponerProducto(String nombre, int cantidad) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                p.reponer(cantidad);
                System.out.println("🔄 Reposición realizada: +" + cantidad + " de " + nombre);
                return;
            }
        }
        System.out.println("❌ El producto " + nombre + " no existe.");
    }
}
