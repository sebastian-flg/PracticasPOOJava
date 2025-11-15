public class PruebasClienteFlores 
{
    public static void main(String[] args) 
    {
        
        CuentaBancaria0112 cuenta = new CuentaBancaria0112
        (
            "Sebastian Flores ", "2104564", 2000f, "Ahorro"
        );
       
        ClienteFlores cliente = new ClienteFlores("Sebastian", "Flores", "C001", cuenta);

        System.out.println("=== PRUEBA DE ENCAPSULAMIENTO ===");
        cliente.setNombre("Sebastián");
        System.out.println("Nombre actualizado: " + cliente.getNombre());


        System.out.println("\n=== PRUEBA DE COMPOSICION ===");
        System.out.println(cliente);

        System.out.println("\n=== PRUEBA FUNCIONAL ===");
        cuenta.setSaldo(5000);
        System.out.println("Saldo actualizado en la cuenta del cliente:");
        System.out.println(cliente.getCuenta().getSaldo() == 5000.0 ? "Correcto" : "Error");

        System.out.println("\n=== PRUEBA DE VALIDACION ===");
        cuenta.setNumeroCuenta("12345");
    }
}
