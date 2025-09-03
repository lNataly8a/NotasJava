package FundamentosPo.Biblioteca;

public class Main {
    public static void main(String[] args) {
        Biblioteca libro1 = new Biblioteca();
        libro1.tituloLibro = "Origen";
        libro1.autorLibro = "Dan Brown";
        libro1.fechaLibro = 2017;
        libro1.libroPrestado = false;
        libro1.mostrarInfo();
        libro1.prestar();
        libro1.mostrarInfo();
        libro1.devolver();

        Biblioteca libro2 = new Biblioteca("El Psicoanalista", "John Katzenbach\n", 2002);
        libro2.mostrarInfo();
        libro2.prestar();
        libro2.mostrarInfo();
        libro2.devolver();
        libro2.mostrarInfo();
    }
}
