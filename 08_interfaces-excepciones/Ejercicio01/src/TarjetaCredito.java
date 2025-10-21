public class TarjetaCredito implements PagoConDescuento{

    @Override
    public double aplicarDescuento(double monto) {
        return monto - monto*0.30;
    }

    @Override
    public void procesarPago(double monto) {
        double totalConDesc = aplicarDescuento(monto);
        System.out.println("****** El pago se ha realizado exitosamente. ******"
                           + "\nMonto abonado con descuento: $"+ totalConDesc);
    }

    
}
