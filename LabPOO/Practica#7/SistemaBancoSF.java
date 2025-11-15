import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

public class SistemaBancoSF
{

    private HashMap<Integer, Double> cuentas = new HashMap<>();
    private static final String LOG_FILE = "errores_banco.log";

    public void agregarCuenta(int matricula, double saldo) {
        cuentas.put(matricula, saldo);
    }

    public void retirar(int matricula, double cantidad) 
            throws Matricula01InvalidaException, Saldo12InsuficienteException, Usuario4564NoEncontradoException {
        
        if (matricula <= 0) 
        {
            logError("Matricula invalida: " + matricula);
            throw new Matricula01InvalidaException("Matricula invalida: " + matricula);
        }

        if (!cuentas.containsKey(matricula)) 
        {
            logError("Usuario no encontrado: " + matricula);
            throw new Usuario4564NoEncontradoException("Usuario no encontrado: " + matricula);
        }

        double saldoActual = cuentas.get(matricula);
        if (cantidad > saldoActual) 
        {
            logError("Saldo insuficiente para matricula: " + matricula);
            throw new Saldo12InsuficienteException("Saldo insuficiente: " + saldoActual + ", solicitado: " + cantidad);
        }

        cuentas.put(matricula, saldoActual - cantidad);
        System.out.println("Retiro exitoso: " + cantidad + ", saldo restante: " + cuentas.get(matricula));
    }

    private void logError(String mensaje) 
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            writer.write(mensaje);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
