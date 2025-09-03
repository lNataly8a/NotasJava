package TallerJavaInterfaces;

public class PayPal extends MetodoPago {
    public PayPal(double saldoDisponible) {
        super(saldoDisponible);
    }

    @Override
    public void realizarPago(double monto) {
        double montoConComision = monto * 1.02; // 2% extra
        if (saldoDisponible >= montoConComision) {
            saldoDisponible -= montoConComision;
            System.out.println("Pago con PayPal de $" + monto + " realizado (con 2% de comisión). Saldo disponible: $" + saldoDisponible);
        } else {
            System.out.println("Error: Saldo insuficiente en PayPal. Disponible: $" + saldoDisponible);
        }
    }
}
