
import java.util.Scanner;

public class Main02 {

    public static void main(String[] args) {
        Metodo metodos = new Metodo();
                   
        /*
        Sugerencia de visualización: se recomienda ir descomentando metodo a metodo.
        */
        
        //Método División segura 
        //metodos.dividirSegura();
        
        //Método convertir números a cadena
        //metodos.convertirCadena();
              
        //Método 1 leer archivos - ruta correcta 
        //metodos.leerArchivoPri("src/archivo.txt");
       
        //Método 1 leer archivos -ruta incorrecta 
        //metodos.leerArchivoPri(""); 
       
        //Excepcion Validación de edad 
        Scanner input = new Scanner(System.in);
        System.out.println("Ingrese su edad: ");
        int edad = input.nextInt();
        if (edad<=0 || edad>=120){
            throw new EdadInvalidaException("Debe ingresar una edad mayor a cero y menor a 120años.");
        } 
        else {
            System.out.println("La edad ingresada es: "+ edad);        
        }
    
        
        //metodos.validarEdad(120);
       
        //Método leer archivos -ruta incorrecta
        //metodos.leerArchivoSec(""); 
        
    }
    
}
