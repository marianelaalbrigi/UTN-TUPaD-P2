
public class Vaca extends Animal{

    public Vaca(String raza, int cantidadPatas) {
        super(raza, cantidadPatas);
    }
       
    @Override
    public String hacerSonido() {
        return "Muuuu Muuuu!";
    }
    
     @Override
    public void tipoDeClase() {
        System.out.print("Vaca");
    }
    
    @Override
    public String toString() {
        return "Vaca {"+
                "\nRaza= " + this.getRaza()+
                "\nCantidad de patas= "+ this.getCantidadPatas()+
                "\nColores= "+ this.getColor()+
                "\nSonido= "+this.hacerSonido()+" }";
    }
    
}
