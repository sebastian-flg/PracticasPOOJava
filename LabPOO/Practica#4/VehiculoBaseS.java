public class VehiculoBaseS
{
    protected String marca;
    protected String modelo;
    protected int year;

    public VehiculoBaseS(String marca, String modelo, int year) 
    {
        this.marca = marca;
        this.modelo = modelo;
        this.year = year;
    }

    public void encender() {
        System.out.println("El vehiculo esta encendiendo...");
    }

    public void avanzar() {
        System.out.println("El vehiculo esta avanzando...");
    }

    public void mostrarInfo() {
        System.out.println("Vehiculo: " + marca + " " + modelo + " (" + year + ")");
    }
}
