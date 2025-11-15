public class Libro0112 implements Comparable<Libro0112> 
{
    private String titulo;
    private String autor;
    private String categoria;
    private int año;

    public Libro0112(String titulo, String autor, String categoria, int año) 
    {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.año = año;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getCategoria() { return categoria; }
    public int getAño() { return año; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAutor(String autor) { this.autor = autor; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setAño(int año) { this.año = año; }

    @Override
    public int compareTo(Libro0112 otro) {
        return this.titulo.compareToIgnoreCase(otro.titulo);
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + año + ") [" + categoria + "]";
    }
}
