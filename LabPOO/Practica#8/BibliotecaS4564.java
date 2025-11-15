import java.util.*;
import java.util.stream.Collectors;

public class BibliotecaS4564
{
    private ArrayList<Libro0112> librosDisponibles;
    private LinkedList<Libro0112> colaReservas;
    private HashMap<Integer, String> usuarios; 
    private HashSet<String> categorias;

    public BibliotecaS4564() 
    {
        librosDisponibles = new ArrayList<>();
        colaReservas = new LinkedList<>();
        usuarios = new HashMap<>();
        categorias = new HashSet<>();
    }

    public void medirTiempo(Runnable operacion, String nombreOperacion) 
    {
        long inicio = System.nanoTime();   
        operacion.run();                    
        long fin = System.nanoTime();       
        long duracion = fin - inicio;       
        System.out.println(nombreOperacion + " tardo " + duracion + " ns");
    }   

    public void actualizarLibro(Libro0112 libro, String nuevoTitulo, String nuevoAutor, String nuevaCategoria, int nuevoAño) 
    {
        libro.setTitulo(nuevoTitulo);
        libro.setAutor(nuevoAutor);
        libro.setCategoria(nuevaCategoria);
        libro.setAño(nuevoAño);
    }

    public void agregarLibro(Libro0112 libro) 
    {
        librosDisponibles.add(libro);
        categorias.add(libro.getCategoria());
    }

    public void eliminarLibro(Libro0112 libro) {
        librosDisponibles.remove(libro);
    }

    public void eliminarUsuario(int matricula) {
        usuarios.remove(matricula);
    }

    public void cancelarReserva(Libro0112 libro) 
    {
        if (colaReservas.remove(libro)) 
            System.out.println("Reserva cancelada: " + libro);
        else 
            System.out.println("El libro no estaba en la cola de reservas.");
    }

    public void mostrarLibros() {
        librosDisponibles.forEach(System.out::println);
    }

    public Libro0112 buscarPorTitulo(String titulo) 
    {
        return librosDisponibles.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }

    public void registrarUsuario(int matricula, String nombre) {
        usuarios.put(matricula, nombre);
    }

    public boolean estaRegistrado(int matricula) {
        return usuarios.containsKey(matricula);
    }

    public void reservarLibro(Libro0112 libro) {
        colaReservas.addLast(libro);
    }

    public Libro0112 siguienteReserva() {
        return colaReservas.pollFirst(); 
    }

    public List<Libro0112> filtrarPorCategoria(String categoria) 
    {
        return librosDisponibles.stream()
                .filter(l -> l.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    public void ordenarLibrosPorTitulo() {
        Collections.sort(librosDisponibles);
    }

    public void ordenarLibrosPorAutor() {
        librosDisponibles.sort(ComparadoresLibro.ordenarPorAutor);
    }

    public void mostrarLibrosIterador() 
    {
        Iterator<Libro0112> it = librosDisponibles.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
