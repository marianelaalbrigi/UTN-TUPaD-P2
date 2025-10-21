
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;


public class Metodo {
    public void dividirSegura(){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Ingrese el primer número:");
        double a = scan.nextDouble();
        
        System.out.println("Ingrese el segundo número:");
        double b = scan.nextDouble();
        
        if (b==0){
            throw new ArithmeticException("No se puede dividir por cero.");
        } else {
            System.out.println("Resultado de la división: "+ (a/b));        
        }
        scan.close();  
    }    
        
    public void convertirCadena(){
        System.out.println("------- Método convertir números a cadena ------");
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Ingrese su dni: ");
        String text = scan.nextLine();
        
        try {
            int num = Integer.parseInt(text);
            System.out.println("El dni ingresado es: "+num);
        } catch(NumberFormatException e){
            System.out.println("Su dni solo puede contener números");
            System.out.println(e.getMessage());
        }       
    }
    
    public void leerArchivoPri(String ruta){
        System.out.println("------- Método leer archivos - ruta correcta ------");
        File archivo = new File(ruta);
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))){
            System.out.println(br.readLine());
        } catch(FileNotFoundException fe){
            System.out.println("No se encontro el archivo" + fe.getMessage());
        } catch(IOException ie){
            System.out.println("Error de E/S" + ie.getMessage());
        }            
    }
    
    public void validarEdad(int edad){
        if (edad<=0 || edad>=120){
            throw new IllegalArgumentException("Debe ingresar una edad mayor a cero y menor a 120años.");
        } 
        else {
            System.out.println("La edad ingresada es: "+ edad);        
        }
    }
        
    public void leerArchivoSec(String ruta){
        File archivo = new File(ruta);
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))){
            System.out.println(br.readLine());
        } catch(IOException e){
            System.out.println("Error de E/S" + e.getMessage());
        } 
        
    }
    
    
}
