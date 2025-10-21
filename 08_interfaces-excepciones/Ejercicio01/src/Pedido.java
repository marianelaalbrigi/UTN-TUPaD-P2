
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Pedido implements Pagable{
    private List<Producto>listaProductos;
    private EstadoPedido estado;
    private Cliente cliente;

    public Pedido(Cliente cliente) {
        this.listaProductos = new ArrayList<>();
        this.cliente = cliente;
        this.estado= EstadoPedido.PENDIENTE;
    }

    public List<Producto> getListaProductos() {
        return Collections.unmodifiableList(listaProductos);
    }

    public EstadoPedido getEstado() {
        return estado;
    }
    
    public String getCliente() {
        return this.cliente.getNombreCompleto();
    }
    
    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }
       
    public void agregarProducto(Producto producto){
        listaProductos.add(producto);        
    }
    
    @Override
    public double calcularTotal() {
        double totalPedido=0;     
        for(Producto p: listaProductos){
           totalPedido+=p.getPrecio();        
        }
        return totalPedido;
    }

    @Override
    public String toString() {
        return "Pedido:" + this.estado + "\nLista de Productos= " + this.getListaProductos();
    }
    
}
