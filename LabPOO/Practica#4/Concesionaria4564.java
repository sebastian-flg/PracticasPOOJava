import java.util.ArrayList;

public class Concesionaria4564
{
    private ArrayList<VehiculoBaseS> inventario;

    public Concesionaria4564() {
        inventario = new ArrayList<>();
    }

    public void agregarVehiculo(VehiculoBaseS vehiculo) {
        inventario.add(vehiculo);
    }

    public void mostrarInventario() 
    {
        System.out.println("=== Inventario de la concesionaria ===");
        for (VehiculoBaseS v : inventario) 
        {
            v.mostrarInfo();   
            System.out.println("-----------------------------");
        }
    }

    public void probarVehiculos() 
    {
        System.out.println("=== Probando vehiculos ===");
        for (VehiculoBaseS v : inventario) {
            v.encender();     
            v.avanzar();       
            System.out.println("-----------------------------");
        }
    }
}
