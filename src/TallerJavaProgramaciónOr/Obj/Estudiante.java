package TallerJavaProgramaciónOr.Obj;

public class Estudiante {
    public String nombre;
    public int edad;
    public String grado;
    public double promedio = 0;

    public Estudiante(){
    }

    public Estudiante(String nombre, int edad, String grado){
        this.nombre = nombre;
        this.edad = edad;
        this.grado = grado;
        this.promedio = 0;
    }

    public void mostrarDatos(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Grado: " + grado);
        System.out.println("Promedio: " + promedio);
        System.out.println("¿Aprobó? " + (aprobo() ? "Sí" : "No"));
    }

    public void actualizarPromedio(double nuevoPromedio){
        if (nuevoPromedio >= 0 && nuevoPromedio <= 5) {
            promedio = nuevoPromedio;
            System.out.println("Promedio actualizado: " + promedio);
        } else {
            System.out.println("El promedio debe estar entre 0 y 5.");
        }
    }

    public boolean aprobo(){
        return promedio >= 3;
    }
}
