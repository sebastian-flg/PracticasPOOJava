import java.util.Comparator;

public class ComparadoresLibro 
{
    public static Comparator<Libro0112> ordenarPorAutor = Comparator.comparing(Libro0112::getAutor);
    public static Comparator<Libro0112> ordenarPorAñoDesc = (l1, l2) -> l2.getAño() - l1.getAño();
}
