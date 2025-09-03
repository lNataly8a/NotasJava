package JavaPooAvanzado.Ejercicio2.model;

public class Producto {
    private String nombre;
    private int stock;
    private double precio;

    // Constructor
    public Producto(String nombre, int stock, double precio) {
        this.nombre = nombre;
        setStock(stock);   // uso los setters para validar
        setPrecio(precio);
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecio() {
        return precio;
    }

    // Setters privados → nadie fuera de la clase puede usarlos directamente
    private void setStock(int stock) {
        if (stock < 0) {
            this.stock = 0;
        } else {
            this.stock = stock;
        }
    }

    private void setPrecio(double precio) {
        if (precio <= 0) {
            this.precio = 1.0; // precio mínimo válido
        } else {
            this.precio = precio;
        }
    }

    // Métodos controlados
    public boolean vender(int cantidad) {
        if (cantidad > 0 && cantidad <= stock) {
            stock -= cantidad;
            return true;
        }
        return false; // venta fallida (cantidad inválida o no hay suficiente stock)
    }

    public void reponer(int cantidad) {
        if (cantidad > 0) {
            stock += cantidad;
        }
    }

    @Override
    public String toString() {
        return "Producto: " + nombre +
                " | Precio: $" + precio +
                " | Stock: " + stock;
    }
}
