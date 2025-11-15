public class MotocicletaFlores extends VehiculoBaseS 
{

    private boolean tieneCaja;

    public MotocicletaFlores(String marca, String modelo, int year, boolean tieneCaja) 
    {
        super(marca, modelo, year);
        this.tieneCaja = tieneCaja;
    }

    @Override
    public void encender() {
        System.out.println("La motocicleta se enciende con pedal o boton.");
    }

    @Override
    public void avanzar() {
        System.out.println("La motocicleta arranca rapidamente.");
    }

    @Override
    public void mostrarInfo() 
    {
        super.mostrarInfo();
        System.out.println("Tiene caja trasera: " + (tieneCaja ? "Si" : "No"));
    }
}
