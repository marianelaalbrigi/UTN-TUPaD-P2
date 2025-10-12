
import java.util.ArrayList;
import java.util.List;

public abstract class Empleado {
    private String nombre;
    private final static int sueldoMinimo = 300000;
    private static List<Empleado> listEmpleados=new ArrayList<>();
    private static  List<Empleado> ePlanta = new ArrayList<>();
    private static List<Empleado> eTempo = new ArrayList<>();

         
    public Empleado(String nombre) {
        this.nombre=nombre;
        listEmpleados.add(this);
    }

    public String getNombre() {
        return this.nombre;
    }
        
    public static int getSueldoMinimo() {
        return sueldoMinimo;
    }

    public static void mostrarListaPlanta() {
        System.out.println("***** Listado de Empleados de Planta *****");
        clasificarEmpleados();
        imprimirLista(ePlanta);
        System.out.println("-------------------------------------------");
    }

    public static void mostrarListaTempo() {
        System.out.println("***** Listado de Empleados Temporales *****");
        clasificarEmpleados();
        imprimirLista(eTempo);
        System.out.println("-------------------------------------------");
    }
    
    private static void clasificarEmpleados(){
        for (Empleado e:listEmpleados) {
            if( e instanceof EmpleadoPlanta ){
                if(!ePlanta.contains(e)){
                    ePlanta.add(e);
                }
            } else
                if(!eTempo.contains(e)){
                     eTempo.add(e);               
                }
            }
    }
    
    private static void imprimirLista(List<Empleado> lista){
        for (Empleado e : lista) {
            System.out.println("Nombre: " + e.getNombre()+
                            "\nSueldo: "+ e.calcularSueldo());
        }
    } 
    
    public abstract double calcularSueldo();
}
