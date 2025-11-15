public class MainPractica4 
{
    public static void main(String[] args) 
    {

        Concesionaria4564 cons = new Concesionaria4564();

        VehiculoBaseS auto = new AutoFlores("Toyota", "Corolla", 2020, 4);
        VehiculoBaseS moto = new MotocicletaFlores("Honda", "CB500", 2021, true);
        VehiculoBaseS camion = new CamionFlores("Volvo", "FH16", 2019, 18.0);

        cons.agregarVehiculo(auto);
        cons.agregarVehiculo(moto);
        cons.agregarVehiculo(camion);

        cons.mostrarInventario();
        cons.probarVehiculos();
    }
}
