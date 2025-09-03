package TallerJavaProgramaciónOr.Obj;

public class CuentaBancaria{
    public String numeroCuenta;
    public String nombreTitular;
    public double saldo = 0;
    public String tipoCuenta;

    public CuentaBancaria(){
    }

    public CuentaBancaria(String numeroCuenta, String nombreTitular, String tipoCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.nombreTitular = nombreTitular;
        this.tipoCuenta = tipoCuenta;
    }

    public void mostrarDatos(){
        System.out.println("------ Información de la Cuenta ------");
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Titular: " + nombreTitular);
        System.out.println("Tipo de cuenta: " + tipoCuenta);
        System.out.println("Saldo actual: $" + saldo);
    }

    public void depositar(double monto){
        if (monto > 0) {
            saldo += monto;
            System.out.println("Usted depositó: $" + monto + " Su saldo es: $" + saldo);
        } else {
            System.out.println("El monto a depositar debe ser mayor que 0.");
        }
    }

    public void retirar(double monto){
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("Usted retiró: $" + monto + " Su saldo es: $" + saldo);
        } else {
            System.out.println("Fondos insuficientes o monto inválido.");
        }
    }
}
