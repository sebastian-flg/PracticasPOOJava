public class CuentaBancaria 
{
    private int saldo;
    
    public CuentaBancaria(int saldoInicial) {
        this.saldo = saldoInicial;
    }

    public synchronized void depositar(int monto) 
    {
        saldo += monto;
        String msg = "Deposito " + monto + ", saldo actual: " + saldo;
        System.out.println(Thread.currentThread().getName() + " deposito " + monto + ", saldo actual: " + saldo);
        LoggerBanco.log(msg);
        notifyAll();
    }

    public synchronized void retirar(int monto) throws InterruptedException 
    {
        while (saldo < monto) 
        {
            String msg = "esperando saldo suficiente para retirar " + monto;
            System.out.println(Thread.currentThread().getName() + " esperando saldo suficiente...");
            LoggerBanco.log(msg);
            wait();
        }
        saldo -= monto;
        String msg = "Retiro " + monto + ", saldo actual: " + saldo;
        System.out.println(Thread.currentThread().getName() + " retiro " + monto + ", saldo actual: " + saldo);
        LoggerBanco.log(msg);
    }

    public synchronized int getSaldo() {
        return saldo;
    }
}
