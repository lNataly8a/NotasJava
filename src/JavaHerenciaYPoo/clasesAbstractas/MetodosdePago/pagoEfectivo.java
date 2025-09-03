package JavaHerenciaYPoo.clasesAbstractas.MetodosdePago;

public class pagoEfectivo extends MetodoPago {

    public pagoEfectivo(double monto){
        super(monto);
    }

    @Override
    public void procesarPago() {
        System.out.println("Debe pagar en efectivo la siguiente cantidad: $" + monto);
    }
}
