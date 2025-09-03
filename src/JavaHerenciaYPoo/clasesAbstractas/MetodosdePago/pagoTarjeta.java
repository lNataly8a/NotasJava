package JavaHerenciaYPoo.clasesAbstractas.MetodosdePago;

public class pagoTarjeta extends MetodoPago{

    public pagoTarjeta(double monto){
        super(monto);
    }

    @Override
    public void procesarPago() {
        System.out.println("Debe pagar con tarjeta esta cantidad: $" + monto);
    }

}
