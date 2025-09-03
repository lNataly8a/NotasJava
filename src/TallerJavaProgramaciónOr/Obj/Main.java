package TallerJavaProgramaciónOr.Obj;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Cuenta Bancaria

        CuentaBancaria cuenta1 = new CuentaBancaria();
        cuenta1.numeroCuenta = "1234";
        cuenta1.nombreTitular = "Nataly";
        cuenta1.tipoCuenta = "Ahorros";

        cuenta1.depositar(450);
        cuenta1.depositar(-10);
        cuenta1.retirar(100);
        cuenta1.retirar(8000);
        cuenta1.mostrarDatos();

        CuentaBancaria cuenta2 = new CuentaBancaria("1234567", "Pepito", "Corriente");

        cuenta2.depositar(600);
        cuenta2.retirar(300);
        cuenta2.retirar(900);
        cuenta2.mostrarDatos();

        // Libro

        Libro libro1 = new Libro();
        libro1.titulo = "Origen";
        libro1.autor = "Dan Brown";
        libro1.anioPublicacion = 2017;

        libro1.mostrarDetalles();
        libro1.prestar();
        libro1.mostrarDetalles();
        libro1.prestar();
        libro1.devolver();
        libro1.mostrarDetalles();

        Libro libro2 = new Libro("El Psicoanalista", "John Katzenbach", 2002);

        libro2.mostrarDetalles();
        libro2.prestar();
        libro2.prestar();
        libro2.devolver();
        libro2.prestar();
        libro2.mostrarDetalles();

        // Coche

        Coche coche1 = new Coche();
        coche1.marca = "Toyota";
        coche1.modelo = "Corolla";
        coche1.anio = 2020;

        coche1.mostrarInformacionDetallada();

        coche1.actualizarKilometraje(1000);
        coche1.actualizarKilometraje(-50);
        coche1.mostrarInformacionDetallada();

        Coche coche2 = new Coche("BMW", "X5", 2023);

        coche2.mostrarInformacion();
        coche2.mostrarInformacionDetallada();

        coche2.actualizarKilometraje(10000);
        coche2.mostrarInformacionDetallada();

        // Estudiante

        Estudiante estudiante1 = new Estudiante();
        estudiante1.nombre = "Santiago Londres";
        estudiante1.edad = 16;
        estudiante1.grado = "9°";

        estudiante1.mostrarDatos();
        estudiante1.actualizarPromedio(4.2);
        estudiante1.mostrarDatos();
        estudiante1.actualizarPromedio(6.0);
        estudiante1.mostrarDatos();

        Estudiante estudiante2 = new Estudiante("Laura Torres", 15, "10°");

        estudiante2.mostrarDatos();
        estudiante2.actualizarPromedio(2.5);
        estudiante2.mostrarDatos();
        estudiante2.actualizarPromedio(3.8);
        estudiante2.mostrarDatos();
}   }
