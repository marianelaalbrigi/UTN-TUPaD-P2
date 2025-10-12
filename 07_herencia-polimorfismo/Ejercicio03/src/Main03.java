
import java.util.ArrayList;
import java.util.List;


public class Main03 {

    public static void main(String[] args) {
        Empleado ep1 = new EmpleadoPlanta("Roberto");       
        Empleado ep2 = new EmpleadoPlanta("Andrea");
        
        System.out.println(ep1.calcularSueldo());
        
        Empleado et1 = new EmpleadoTemporal("Gabriela");
        Empleado e21 = new EmpleadoTemporal("Hector");
                
        Empleado.mostrarListaPlanta();
        Empleado.mostrarListaTempo();
    }
    
}
