package JavaHerenciaYPoo.clasesAbstractas.MetodosdePago;

public class Main {
    public static void main(String[] args) {
        MetodoPago tarjeta = new pagoTarjeta(20000);
        MetodoPago efectivo = new pagoEfectivo(2000);
        tarjeta.procesarPago();
        efectivo.procesarPago();
    }
}
