import java.util.ArrayList;

public class EmpresaS4564 
{
    private ArrayList<EmpleadoSF> empleados;

    public EmpresaS4564() {
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(EmpleadoSF e) {
        empleados.add(e);
    }

    public void mostrarTodos() 
    {
        for (EmpleadoSF e : empleados) {
            e.mostrarInfo();
            e.trabajar();

            if (e instanceof Bonificable01) {
                System.out.println("Bono: " + ((Bonificable01) e).calcularBono());
            }
            if (e instanceof Evaluable12) {
                ((Evaluable12) e).evaluarDesempeno();
            }
            if (e instanceof Promovible4564) {
                ((Promovible4564) e).solicitarPromocion();
            }

            System.out.println("----------------------");
        }
    }
}
