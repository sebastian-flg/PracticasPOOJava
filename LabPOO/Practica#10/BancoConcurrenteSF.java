public class BancoConcurrenteSF 
{
    public static void main(String[] args) throws InterruptedException 
    {
        CuentaBancaria cuenta = new CuentaBancaria(1000);
        ThreadPoolFlores pool = new ThreadPoolFlores(3);

        long inicio = System.currentTimeMillis();


        for (int i = 1; i <= 5; i++) 
        {
            int monto = i * 100;
            pool.ejecutar(new CajeroThread01(cuenta, monto));
        }
        
        for (int i = 1; i <= 5; i++) 
        {
            int monto = i * 50;
            pool.ejecutar(new ClienteRunnable12(cuenta, monto));
        }

        BufferBanco buffer = new BufferBanco(564);
        Runnable productor = () -> {
            for (int i = 1; i <= 5; i++) 
            {
                try { buffer.producir(i); Thread.sleep(100); } 
                catch (InterruptedException e) { e.printStackTrace(); }
            }
        };

        Runnable consumidor = () -> 
        {
            for (int i = 1; i <= 5; i++) {
                try { buffer.consumir(); Thread.sleep(150); } 
                catch (InterruptedException e) { e.printStackTrace(); }
            }
        };

        new Thread(productor, "Productor").start();
        new Thread(consumidor, "Consumidor").start();

        Thread.sleep(3000);
        long fin = System.currentTimeMillis();

        System.out.println("Saldo final: " + cuenta.getSaldo());
        System.out.println("Tiempo total: " + (fin - inicio) + " ms");
    }
}
