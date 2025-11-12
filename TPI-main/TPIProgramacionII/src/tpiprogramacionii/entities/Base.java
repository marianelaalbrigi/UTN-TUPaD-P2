
package tpiprogramacionii.entities;

public abstract class Base {
    
    private int id;
    private boolean eliminado;

    //Constructor vacío, el id es generado automáticamente por la BD
    public Base() {
        this.eliminado = eliminado;        
    }

    public Base(int id, boolean eliminado) {
        this.id = id;
        this.eliminado = eliminado;
    }
           
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isEliminado() {
        return eliminado;
    }

    public void setEliminado(boolean eliminado) {
        this.eliminado = eliminado;
    }
            
}