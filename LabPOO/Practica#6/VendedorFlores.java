public class VendedorFlores extends EmpleadoSF implements Bonificable01, Promovible4564 
{
    private int ventasRealizadas;

    public VendedorFlores(String nombre, String apellido, int edad, double salario, int ventasRealizadas) 
    {
        super(nombre, apellido, edad, salario);
        this.ventasRealizadas = ventasRealizadas;
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " esta vendiendo productos.");
    }

    @Override
    public double calcularBono() {
        return salario * 0.1 + ventasRealizadas * 50;
    }

    @Override
    public void solicitarPromocion() {
        System.out.println(nombre + " ha solicitado una promocion.");
    }
}
