public class DesarrolladorFlores extends EmpleadoSF implements Bonificable01, Evaluable12 
{
    private String lenguaje;

    public DesarrolladorFlores(String nombre, String apellido, int edad, double salario, String lenguaje) 
    {
        super(nombre, apellido, edad, salario);
        this.lenguaje = lenguaje;
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " esta programando en " + lenguaje);
    }

    @Override
    public double calcularBono() {
        return salario * 0.15;
    }

    @Override
    public void evaluarDesempeno() {
        System.out.println("Evaluando desempeño de " + nombre);
    }
}
