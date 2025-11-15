import java.util.LinkedList;

public class ThreadPoolFlores 
{
    private final Worker[] trabajadores;
    private final LinkedList<Runnable> tareas;

    public ThreadPoolFlores(int numHilos) 
    {
        tareas = new LinkedList<>();
        trabajadores = new Worker[numHilos];
        for (int i = 0; i < numHilos; i++) 
        {
            trabajadores[i] = new Worker();
            trabajadores[i].start();
        }
    }

    public void ejecutar(Runnable tarea) 
    {
        synchronized (tareas) 
        {
            tareas.addLast(tarea);
            tareas.notify();
        }
    }

    private class Worker extends Thread 
    {
        public void run() 
        {
            while (true) 
            {
                Runnable tarea;
                synchronized (tareas) 
                {
                    while (tareas.isEmpty()) 
                    {
                        try { tareas.wait(); } 
                        catch (InterruptedException e) { e.printStackTrace(); }
                    }
                    tarea = tareas.removeFirst();
                }
                tarea.run();
            }
        }
    }
}
