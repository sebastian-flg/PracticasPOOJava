import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerBanco 
{
    private static final String ARCHIVO_LOG = "log_banco.csv";

    public static synchronized void log(String mensaje) 
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_LOG, true))) {
            bw.write(LocalDateTime.now() + "," + Thread.currentThread().getName() + "," + mensaje + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
