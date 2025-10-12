
import java.util.ArrayList;
import java.util.List;


public class Gato extends Animal{
    private String nombre;
    
    public Gato(String nombre, String raza, int cantidadPatas) {
        super(raza, cantidadPatas);
        this.nombre = nombre;
    }
    
    @Override
    public String hacerSonido() {
        return"Miauu Miauu!";
    }
    
     @Override
    public void tipoDeClase() {
        System.out.print("Gato");
    }
        
    @Override
    public String toString() {
        return "Gato {"+
                "\nNombre= " + nombre +
                "\nRaza= " + this.getRaza()+
                "\nCantidad de patas= "+ this.getCantidadPatas()+
                "\nColores= "+ this.getColor()+
                "\nSonido= "+this.hacerSonido()+" }";
    }
}
