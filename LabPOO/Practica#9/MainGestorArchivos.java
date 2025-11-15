import java.util.*;

public class MainGestorArchivos 
{
    public static void main(String[] args) 
    {
        GestorArchivosFlores4564 gestor = new GestorArchivosFlores4564();
        Scanner sc = new Scanner(System.in);
        List<PersonaS> personas = new ArrayList<>();

        int opcion;
        do {
            System.out.println("\n--- Menu Gestor Archivos ---");
            System.out.println("1. Guardar texto");
            System.out.println("2. Leer texto");
            System.out.println("3. Guardar persona serializada");
            System.out.println("4. Cargar persona serializada");
            System.out.println("5. Guardar CSV");
            System.out.println("6. Leer CSV");
            System.out.println("7. Backup persona");
            System.out.println("8. Listar archivos");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) 
            {
                case 1 -> {
                    System.out.print("Nombre archivo: ");
                    String f = sc.nextLine();
                    System.out.print("Contenido: ");
                    String c = sc.nextLine();
                    gestor.guardarTexto(f, c);
                }
                case 2 -> {
                    System.out.print("Nombre archivo: ");
                    String f = sc.nextLine();
                    System.out.println(gestor.leerTexto(f));
                }
                case 3 -> {
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("Edad: ");
                    int e = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Matricula: ");
                    String m = sc.nextLine();
                    PersonaS p = new PersonaS(n, e, m);
                    personas.add(p);
                    gestor.guardarObjeto(p, "datos_" + m + ".dat");
                }
                case 4 -> {
                    System.out.print("Nombre archivo: ");
                    String f = sc.nextLine();
                    PersonaS p = gestor.cargarObjeto(f);
                    System.out.println(p != null ? p : "Error al cargar objeto");
                }
                case 5 -> {
                    System.out.print("Nombre CSV: ");
                    String f = sc.nextLine();
                    gestor.guardarCSV(f, personas);
                }
                case 6 -> {
                    System.out.print("Nombre CSV: ");
                    String f = sc.nextLine();
                    List<PersonaS> lista = gestor.leerCSV(f);
                    lista.forEach(System.out::println);
                }
                case 7 -> {
                    if (!personas.isEmpty()) {
                        gestor.backupObjeto(personas.get(personas.size() - 1));
                    } else {
                        System.out.println("No hay personas para backup");
                    }
                }
                case 8 -> gestor.listarArchivos();
            }

        } while (opcion != 0);
        sc.close();
    }
}
