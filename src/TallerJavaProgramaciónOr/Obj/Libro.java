package TallerJavaProgramaciónOr.Obj;

public class Libro {
    public String titulo;
    public String autor;
    public int anioPublicacion;
    public boolean disponible = true;

    public Libro(){
    }

    public Libro(String titulo, String autor, int anioPublicacion){
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.disponible = true;
    }

    public void mostrarDetalles(){
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año de publicación: " + anioPublicacion);
        System.out.println("Estado: " + (disponible ? "Disponible" : "Prestado"));
    }

    public void prestar(){
        if (disponible) {
            disponible = false;
            System.out.println("Has prestado el libro: " + titulo);
        } else {
            System.out.println("El libro '" + titulo + "' ya está prestado.");
        }
    }

    public void devolver(){
        if (!disponible) {
            disponible = true;
            System.out.println("Has devuelto el libro: " + titulo);
        } else {
            System.out.println("El libro '" + titulo + "' ya estaba disponible.");
        }
    }
}
