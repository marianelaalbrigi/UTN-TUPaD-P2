
public class Rectangulo extends Figura{
    double base;
    double altura;
        
    public Rectangulo(double base, double altura) {
        super("Rectangulo");
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }
    
}
