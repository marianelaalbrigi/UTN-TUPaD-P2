
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Figura {
    private String nombre;
    private static List<Figura> listFiguras=new ArrayList<>();;

    public Figura(String nombre) {
        this.nombre = nombre;
        listFiguras.add(this);
    }
    
    public String getNombre() {
        return nombre;
    }

    public static void mostrarListFiguras() {
        for (Figura f : listFiguras) {
            System.out.println("Figura: " + f.getNombre());
            System.out.println("Area: " + f.calcularArea());
            System.out.println("-----------------------");
        }         
    }
        
    public abstract double calcularArea();            
        
}
