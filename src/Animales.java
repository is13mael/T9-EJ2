public class Animales {
    protected String nombre;

    public Animales(String nombre){
        this.nombre = nombre;
    }

    @Override
    public String toString(){
        return nombre + " (" + this.getClass().getSimpleName() + ")";
    }
}
