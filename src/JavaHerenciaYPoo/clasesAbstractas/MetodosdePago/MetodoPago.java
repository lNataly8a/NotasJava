package JavaHerenciaYPoo.clasesAbstractas.MetodosdePago;

abstract class MetodoPago {
    protected double monto;

    public MetodoPago(double monto) {
        this.monto = monto;
    }

    MetodoPago() {
    }

    //! Metodo abstracto
    public abstract void procesarPago();

    public void mostrarMonto(){
        System.out.println("El valor a pagar es: $" + monto);
    }
}
