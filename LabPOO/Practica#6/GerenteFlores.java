public class GerenteFlores extends EmpleadoSF implements Bonificable01, Evaluable12, Promovible4564 
{
    private int añosExperiencia;

    public GerenteFlores(String nombre, String apellido, int edad, double salario, int añosExperiencia) 
    {
        super(nombre, apellido, edad, salario);
        this.añosExperiencia = añosExperiencia;
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " esta gestionando el equipo.");
    }

    @Override
    public double calcularBono() {
        return salario * 0.2 + añosExperiencia * 100;
    }

    @Override
    public void evaluarDesempeno() {
        System.out.println("Evaluando desempeño de " + nombre);
    }

    @Override
    public void solicitarPromocion() {
        System.out.println(nombre + " ha solicitado una promocion.");
    }
}
