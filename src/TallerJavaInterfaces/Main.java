package TallerJavaInterfaces;

public class Main {
    public static void main(String[] args) {
        // Crear instancias de los métodos de pago
        MetodoPago tarjeta = new TarjetaCredito(500.0);
        MetodoPago paypal = new PayPal(300.0);
        MetodoPago transferencia = new TransferenciaBancaria(1000.0);

        // Pruebas de pagos y reembolsos
        tarjeta.realizarPago(200);       // éxito
        tarjeta.realizarPago(400);       // error por saldo insuficiente
        tarjeta.reembolsarPago(100);     // reembolso

        System.out.println("----------------------");

        paypal.realizarPago(100);        // aplica 2% de comisión
        paypal.reembolsarPago(50);       // reembolso

        System.out.println("----------------------");

        transferencia.realizarPago(300); // aplica comisión fija de $5
        transferencia.realizarPago(800); // error si no alcanza
        transferencia.reembolsarPago(200); // reembolso
    }
}
