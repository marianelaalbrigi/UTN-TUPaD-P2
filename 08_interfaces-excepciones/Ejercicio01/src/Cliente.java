
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Cliente implements Notificable {
    private String nombreCompleto;
    private Pedido pedido;
   

    public Cliente(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

   /*public void agregarPedido(Pedido pedido){
        this.pedido=pedido;
    }*/
    
     public void agregarPedido(Pedido pedido){
        if (!pedido.getCliente().equalsIgnoreCase(nombreCompleto)){
            System.out.println("El pedido corresponde a otro cliente.");
        }if(this.getPedido()==pedido){
             System.out.println("El pedido ya fue agregado anteriormente.");
        }else {
            this.pedido=pedido;
        }
    }
    
    
    
    public Pedido getPedido() {
        return this.pedido;
    }
     
    @Override
    public void notificarEstado() {
        System.out.println("El estado del pedido es: "+pedido.getEstado());
    }

    @Override
    public String toString() {
        if(pedido == null){
            return "Cliente {" + "nombreCompleto= " + nombreCompleto + ", pedido= no tiene productos elegidos.";
        }else {
            return "Cliente {" + "nombreCompleto= " + nombreCompleto +", "+ pedido + '}';
        }
    }

   
    
    
    
}
