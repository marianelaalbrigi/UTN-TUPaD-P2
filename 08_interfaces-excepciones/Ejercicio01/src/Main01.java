
public class Main01 {

    public static void main(String[] args) {
        //Se crean las instancias de los metodos de pago
        PagoPayPal pagoPayPal = new PagoPayPal();
        TarjetaCredito pagoCredito = new TarjetaCredito();
        
        //Se crean los productos
        Producto p1 = new Producto("Cuaderno A4", 3000);
        Producto p2 = new Producto("Set Lapiceras", 4000);
        Producto p3 = new Producto("Set Resaltadores", 2000);
        
        //Se crea al cliente
        Cliente cliente1 = new Cliente("María Perez");
        
        // Se crea al pedido y debe obligatoriamente asociarse el pedido con un cliente.
        Pedido pedido1 = new Pedido(cliente1);
        
        //Se agregan los productos disponibles al pedido
        pedido1.agregarProducto(p3);
        pedido1.agregarProducto(p2);
        pedido1.agregarProducto(p1);
        
        //Se le agrega al cliente el pedido
        cliente1.agregarPedido(pedido1);
        
        //Se imprime info del cliente para combrobar que el pedido el cliente este asociados.
        System.out.println("***** INFO DEL CLIENTE *****");
        System.out.println(cliente1);
        System.out.println("-----------------------------------------------------");
        
        //Se calcula el total y procesa el pago 
        pagoCredito.procesarPago(pedido1.calcularTotal());
        System.out.println("-----------------------------------------------------");
        
        //Se actualiza el estado pendiente por abonado
        pedido1.setEstado(EstadoPedido.ABONADO);
          
        //Se informa al cliente la actualizacion del estado de su pedido
        cliente1.notificarEstado();
        System.out.println("-----------------------------------------------------");
        
        //Se intenta asignar por segunda vez al cliente1 nuevamente el pedido (pedido que anteriormente se le habia asignado)
        cliente1.agregarPedido(pedido1);
           System.out.println("-----------------------------------------------------");
        
        //Se crea un nuevo cliente
        Cliente cliente2 = new Cliente("ROBERTO");
        
        //Se le intenta asignar el pedido del cliente anterior
        cliente2.agregarPedido(pedido1);
        System.out.println("-----------------------------------------------------");
        
        
        
        
               
    }
    
}
