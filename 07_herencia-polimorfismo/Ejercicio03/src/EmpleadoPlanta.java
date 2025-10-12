
public class EmpleadoPlanta extends Empleado {
    private final double aumento = 3;
      
    public EmpleadoPlanta(String nombre) {
        super(nombre);
    }
   
    @Override
    public double calcularSueldo() {
        return this.getSueldoMinimo()*aumento;
    }
    
}
