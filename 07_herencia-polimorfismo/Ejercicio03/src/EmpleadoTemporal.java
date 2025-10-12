
public class EmpleadoTemporal extends Empleado {
    private final double aumento = 1.5;
      
    public EmpleadoTemporal(String nombre) {
        super(nombre);
    }
        
    @Override
    public double calcularSueldo() {
        return this.getSueldoMinimo()*aumento;
    }
}
