
public enum Colores {
    BLANCO("Blanco"),
    NEGRO("Negro"),
    GRIS("Gris"),
    MARRÓN("Marron");

    private final String descripcion;

    private Colores(String descripcion) {
        this.descripcion = descripcion;
    }    

    @Override
    public String toString() {
        return descripcion;
    }
    
}
