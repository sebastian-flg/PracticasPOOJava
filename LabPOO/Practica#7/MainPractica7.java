public class MainPractica7 
{

    public static void main(String[] args) 
    {

        SistemaBancoSF banco = new SistemaBancoSF();
        banco.agregarCuenta(2104564, 5000);
        banco.agregarCuenta(1992676, 1000);

        int[] matriculas = {2104564, -5, 1992676};
        double cantidad = 2000;

        for (int matricula : matriculas) 
        {
            try {
                banco.retirar(matricula, cantidad);
            } catch (Matricula01InvalidaException e) {
                System.out.println("Error de matricula: " + e.getMessage());
            } catch (Saldo12InsuficienteException e) {
                System.out.println("Error de saldo: " + e.getMessage());
            } catch (Usuario4564NoEncontradoException e) {
                System.out.println("Error usuario: " + e.getMessage());
            }
        }
    }
}
