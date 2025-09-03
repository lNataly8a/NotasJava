package TallerJavaInterfaces;

public class TarjetaCredito extends MetodoPago{
    public TarjetaCredito(double saldoDisponible) {
        super(saldoDisponible);
    }

    @Override
    public void realizarPago(double monto) {
        if (saldoDisponible >= monto) {
            saldoDisponible -= monto;
            System.out.println("Pago con Tarjeta de $" + monto + " realizado. Saldo disponible: $" + saldoDisponible);
        } else {
            System.out.println("Error: Saldo insuficiente en la Tarjeta. Disponible: $" + saldoDisponible);
        }
    }
}
