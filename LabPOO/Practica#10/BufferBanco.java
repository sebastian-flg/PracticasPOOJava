import java.util.LinkedList;
import java.util.Queue;

public class BufferBanco 
{
    private Queue<Integer> buffer;
    private int capacidad;

    public BufferBanco(int capacidad) 
    {
        this.capacidad = capacidad;
        buffer = new LinkedList<>();
    }

    public synchronized void producir(int item) throws InterruptedException 
    {
        while (buffer.size() == capacidad) wait();
        buffer.add(item);
        System.out.println(Thread.currentThread().getName() + " produjo: " + item);
        notifyAll();
    }

    public synchronized int consumir() throws InterruptedException 
    {
        while (buffer.isEmpty()) wait();
        int item = buffer.poll();
        System.out.println(Thread.currentThread().getName() + " consumio: " + item);
        notifyAll();
        return item;
    }
}
