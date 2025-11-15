public class CamionFlores extends VehiculoBaseS 
{

    private double capacidadToneladas;

    public CamionFlores(String marca, String modelo, int year, double capacidadToneladas) 
    {
        super(marca, modelo, year);
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public void encender() {
        System.out.println("El camion enciende con un motor de diesel potente.");
    }

    @Override
    public void avanzar() {
        System.out.println("El camion avanza lentamente por su peso.");
    }

    @Override
    public void mostrarInfo() 
    {
        super.mostrarInfo();
        System.out.println("Capacidad: " + capacidadToneladas + " toneladas");
    }
}
