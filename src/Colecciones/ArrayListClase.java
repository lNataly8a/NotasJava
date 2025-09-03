package Colecciones;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArrayListClase {
    //! Implementar la interfaz  List
    public static void arrayListCla(){
        ArrayList<String> frutas = new ArrayList<>();

        frutas.add("Manzana");
        frutas.add("Banano");
        frutas.add("Uvas");
        frutas.add("Uvas");

        //! Mostrar ArrayList
        System.out.println("Mi lista inicial es: " + frutas);

        //! Insertar elementos en una posición especifica
        frutas.add(1, "Sandia");
        System.out.println("Mi lista inicial es: " + frutas);

        //! Eliminar
        frutas.remove("Uvas");
        System.out.println("Mi lista inicial es: " + frutas);

        //! Traer por indice
        String frutaTraida = frutas.get(2);
        System.out.println("El elemento traido es: " + frutaTraida);

        //! Buscar un elemento en lista:
        boolean tieneOno = frutas.contains("Kiwi");
        System.out.println("Tienne este elemento si o no? " + tieneOno);
    }

    //! Lista

    public static void ejercicioProductos(){
        ArrayList<String> productos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do{
            System.out.println("Menú");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Eliminar Producto");
            System.out.println("3. Mostrar Producto");
            System.out.println("4. Buscar Producto");
            System.out.println("5. Salir");
            System.out.println("Ingrese su elección: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion){
                case 1:
                    System.out.println("Ingrese el Producto: ");
                    String producto = scanner.nextLine();
                    productos.add(producto);
                    break;
                case 2:
                    System.out.println("Ingrese el producto que desea eliminar: ");
                    String productoEliminar = scanner.nextLine();
                    if (productos.remove(productoEliminar)) {
                        System.out.println("Producto eliminado");
                    } else {
                        System.out.println("Producto no encontrado");
                    }
                    break;
                case 3:
                    System.out.println("Lista de productos:");
                    for (int i = 0; i < productos.size(); i++) {
                        System.out.println(i + ". " + productos.get(i));
                    }
                    break;
                case 4:
                    System.out.print("Ingrese el índice del producto que desea buscar: ");
                    int buscarProducto = scanner.nextInt();
                    scanner.nextLine();
                    if (buscarProducto >= 0 && buscarProducto < productos.size()) {
                        String productoEncontrado = productos.get(buscarProducto);
                        System.out.println("El producto es: " + productoEncontrado);
                    } else {
                        System.out.println("Índice inválido.");
                    }
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }while (opcion != 5);
    }
}
