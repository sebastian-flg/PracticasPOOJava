public class ClienteRunnable12 implements Runnable 
{
    private CuentaBancaria cuenta;
    private int monto;

    public ClienteRunnable12(CuentaBancaria cuenta, int monto) 
    {
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void run() {
        
        try {
            cuenta.retirar(monto);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
