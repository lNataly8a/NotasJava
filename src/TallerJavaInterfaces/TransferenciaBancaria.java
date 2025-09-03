package TallerJavaInterfaces;

public class TransferenciaBancaria extends MetodoPago {
    public TransferenciaBancaria(double saldoDisponible) {
        super(saldoDisponible);
    }

    @Override
    public void realizarPago(double monto) {
        double montoConComision = monto + 5.0;
        if (saldoDisponible >= montoConComision) {
            saldoDisponible -= montoConComision;
            System.out.println("Transferencia de $" + monto + " realizada (con comisión de $5). Saldo disponible: $" + saldoDisponible);
        } else {
            System.out.println("Error: Saldo insuficiente para Transferencia. Disponible: $" + saldoDisponible);
        }
    }
}
