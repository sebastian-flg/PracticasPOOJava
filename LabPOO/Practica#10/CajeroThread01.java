public class CajeroThread01 extends Thread 
{
    private CuentaBancaria cuenta;
    private int monto;

    public CajeroThread01(CuentaBancaria cuenta, int monto) 
    {
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void run() {
        cuenta.depositar(monto);
    }
}
