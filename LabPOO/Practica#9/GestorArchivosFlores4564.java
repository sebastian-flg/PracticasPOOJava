import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class GestorArchivosFlores4564 
{

    private String carpetaBase = "archivos/";

    public GestorArchivosFlores4564() 
    {
        File dir = new File(carpetaBase);
        if (!dir.exists()) dir.mkdirs();
    }

    
    public void guardarTexto(String nombreArchivo, String contenido) 
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(carpetaBase + nombreArchivo))) 
        {
            bw.write(contenido);
            System.out.println("Archivo guardado: " + nombreArchivo);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String leerTexto(String nombreArchivo) 
    {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(carpetaBase + nombreArchivo))) 
        {
            String linea;
            while ((linea = br.readLine()) != null) sb.append(linea).append("\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    
    public void guardarObjeto(PersonaS persona, String nombreArchivo) 
    {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(carpetaBase + nombreArchivo))) {
            oos.writeObject(persona);
            System.out.println("Objeto serializado: " + nombreArchivo);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public PersonaS cargarObjeto(String nombreArchivo) 
    {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(carpetaBase + nombreArchivo))) {
            return (PersonaS) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void guardarCSV(String nombreArchivo, List<PersonaS> personas) 
    {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(carpetaBase + nombreArchivo))) {
            bw.write("Nombre,Edad,Matricula\n");
            for (PersonaS p : personas) {
                bw.write(p.getNombre() + "," + p.getEdad() + "," + p.getMatricula() + "\n");
            }
            System.out.println("CSV generado: " + nombreArchivo);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<PersonaS> leerCSV(String nombreArchivo) 
    {
        List<PersonaS> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(carpetaBase + nombreArchivo))) {
            String linea = br.readLine(); // saltar encabezado
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                lista.add(new PersonaS(datos[0], Integer.parseInt(datos[1]), datos[2]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void backupObjeto(PersonaS persona) 
    {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyy_HHmmss"));
        String nombreArchivo = "backup_" + timestamp + ".dat";
        guardarObjeto(persona, nombreArchivo);
    }

    public void listarArchivos() 
    {
        File dir = new File(carpetaBase);
        String[] archivos = dir.list();
        if (archivos != null) {
            System.out.println("Archivos en " + carpetaBase + ":");
            for (String f : archivos) System.out.println(" - " + f);
        }
    }
}
