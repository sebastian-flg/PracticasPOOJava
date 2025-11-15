public class MainPractica6
{

    public static void main(String[] args) 
    {

        EmpresaS4564 empresa = new EmpresaS4564();

        GerenteFlores gerente = new GerenteFlores("Sebastian", "Flores", 40, 80000, 15);
        DesarrolladorFlores dev = new DesarrolladorFlores("Ana", "Gomez", 28, 45000, "Java");
        VendedorFlores vendedor = new VendedorFlores("Luis", "Martinez", 35, 40000, 50);

        empresa.agregarEmpleado(gerente);
        empresa.agregarEmpleado(dev);
        empresa.agregarEmpleado(vendedor);

        empresa.mostrarTodos();  
    }
}
