package TallerJavaProgramaciónOr.Obj;

public class Coche {
    public String marca;
    public String modelo;
    public int anio;
    public int kilometraje = 0;

    public Coche() {
    }

    public Coche(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.kilometraje = 0;
    }

    public void mostrarInformacion(){
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Año: " + anio);
    }

    public void mostrarInformacionDetallada(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
        System.out.println("Kilometraje: " + kilometraje + " km");
    }

    public void actualizarKilometraje(int km){
        if (km > 0) {
            kilometraje += km;
            System.out.println("Ha añadido: " + km + " km. Kilometraje actual: " + kilometraje + " km");
        } else {
            System.out.println("El kilometraje que agregue debe ser positivo.");
        }
    }
}
