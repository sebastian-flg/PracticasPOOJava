public class AutoFlores extends VehiculoBaseS
{

    private int numeroPuertas;

    public AutoFlores(String marca, String modelo, int year, int numeroPuertas) 
    {
        super(marca, modelo, year);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void encender() 
    {
        super.encender();
        System.out.println("El auto enciende con llave o boton.");
    }

    @Override
    public void avanzar() {
        System.out.println("El auto acelera suavemente.");
    }

    @Override
    public void mostrarInfo() 
    {
        super.mostrarInfo();
        System.out.println("Puertas: " + numeroPuertas);
    }
}
