import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SistemaBancoTest 
{
    @Test
    public void testRetiroExcepciones() 
    {
        SistemaBancoSF banco = new SistemaBancoSF();
        banco.agregarCuenta(2104564, 500);

        // Matricula invalida
        assertThrows(Matricula01InvalidaException.class, () -> {
            banco.retirar(-1, 100);
        });

        // Usuario no encontrado
        assertThrows(Usuario4564NoEncontradoException.class, () -> {
            banco.retirar(9999, 100);
        });

        // Saldo insuficiente
        assertThrows(Saldo12InsuficienteException.class, () -> {
            banco.retirar(2104564, 1000);
        });
    }
}
