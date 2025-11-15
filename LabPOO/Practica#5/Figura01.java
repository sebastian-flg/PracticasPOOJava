public abstract class Figura01 implements CalculableS
{
    protected String nombre;

    public Figura01(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    
    public void mostrarNombre() {
        System.out.println("Figura: " + nombre);
    }
}
