
import java.util.ArrayList;
import java.util.List;


public class Main04 {

    public static void main(String[] args) {
        Animal peludo= new Perro("peludo", "Golden", 4);
        peludo.setColor(Colores.NEGRO);
        //peludo.describirAnimal();
        
        List <Animal> animales = new ArrayList<>();
        animales.add(new Gato("Gatuno", "Siames", 4));
        animales.add(new Perro("Ulises", "Golden", 4));
        animales.add(new Vaca("Charolais", 4));
        
        for(Animal a:animales){
            a.tipoDeClase();
            System.out.println(": "+a.hacerSonido()); 
        }
            
    }
}
