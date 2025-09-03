package JavaPooAvanzado.terceraParte.modal;

public class Cuenta {
    public String titular;
    private double saldo;

    public Cuenta(){
    }

    public Cuenta(String titular, double saldo){
        if(titular == null || titular.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no debería estar vacio");
        }
        this.titular = titular;
        this.setSaldo(saldo);
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if(saldo < 0){
            throw new IllegalArgumentException("Saldo invalido");
        }
        this.saldo = saldo;
    }

    //! Que puedo hacer en una cuenta
    //! Depositar

    public void depositar(double monto){
        if (monto <= 0){
            throw new IllegalArgumentException("El deposito debe ser positivo");
        }
            this.saldo += monto;
    }

    public void retirar(double monto){
        if(monto <= 0 || monto > saldo){
            throw new IllegalArgumentException("Monto invalido");
        }
        this.saldo -= monto;
    }
}
