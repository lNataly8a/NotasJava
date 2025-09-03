package FundamentosPo.Biblioteca;

public class Biblioteca {
    String tituloLibro;
    String autorLibro;
    int fechaLibro;

    public Biblioteca() {
    }

    boolean libroPrestado;
    public Biblioteca(String titulo, String autor, int fechaLibro){
        this.tituloLibro = titulo;
        this.autorLibro = autor;
        this.fechaLibro = fechaLibro;
        this.libroPrestado = false;
    }

    public void mostrarInfo() {
        System.out.println("Título: " + tituloLibro);
        System.out.println("Autor: " + autorLibro);
        System.out.println("Año: " + fechaLibro);
        System.out.println("Estado: " + (libroPrestado ? "Prestado" : "Disponible"));
    }

    public void prestar() {
        if (libroPrestado) {
            System.out.println("El libro ya está prestado.");
        } else {
            libroPrestado = true;
            System.out.println("Has prestado el libro: " + tituloLibro);
        }
    }

    public void devolver() {
        if (!libroPrestado) {
            System.out.println("El libro ya está disponible.");
        } else {
            libroPrestado = false;
            System.out.println("Has devuelto el libro: " + tituloLibro);
        }
    }
}
