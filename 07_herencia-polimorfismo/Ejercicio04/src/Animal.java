
import java.util.ArrayList;
import java.util.List;

public abstract class Animal {
    private String raza;    
    private Colores color;
  
    private int cantidadPatas;

    public Animal(String raza, int cantidadPatas) {
        this.raza = raza;
        this.cantidadPatas = cantidadPatas;
    }
   
    public void setColor(Colores color){
        this.color=color;        
    }
   
    public String getRaza() {
        return raza;
    }
    
    public Colores getColor() {
        return this.color;
    }
    

    public int getCantidadPatas() {
        return cantidadPatas;
    }
            
    public void describirAnimal(){
        System.out.println("***** Descripción del Animal *****"
                        + "\nTipo de animal:"+this.toString());
    }
    
    public abstract void tipoDeClase();
     
    
    public abstract String hacerSonido();
    
   
}
