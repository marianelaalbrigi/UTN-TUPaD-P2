
import java.util.ArrayList;
import java.util.List;


public class Perro extends Animal {
  
    private String nombre;
         
    public Perro(String nombre, String raza, int cantidadPatas) {
        super(raza, cantidadPatas);
        this.nombre = nombre;
    }

    @Override
    public String hacerSonido() {
        return "Guau Guau!";
    }

    @Override
    public void tipoDeClase() {
        System.out.print("Perro");
    }
    
    @Override
    public String toString() {
        return "Perro {"+
                "\nNombre= " + nombre +
                "\nRaza= " + this.getRaza()+
                "\nCantidad de patas= "+ this.getCantidadPatas()+
                "\nColores= "+ this.getColor()+
                "\nSonido= "+this.hacerSonido()+" }";
    }
}
