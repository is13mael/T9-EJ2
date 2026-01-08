public class Mineral {
    private String nombre;

    public Mineral(String nombre){
        this.nombre = nombre;
    }

    @Override 
    public String toString(){
        return nombre + "(Mineral)";
    }
}
