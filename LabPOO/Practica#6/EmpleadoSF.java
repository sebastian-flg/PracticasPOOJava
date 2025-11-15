public abstract class EmpleadoSF
{
    protected String nombre;
    protected String apellido;
    protected int edad;
    protected double salario;

    public EmpleadoSF(String nombre, String apellido, int edad, double salario) 
    {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.salario = salario;
    }

    public void mostrarInfo() 
    {
        System.out.println("Empleado: " + nombre + " " + apellido);
        System.out.println("Edad: " + edad);
        System.out.println("Salario: " + salario);
    }

    public abstract void trabajar();
} 