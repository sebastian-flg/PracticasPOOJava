import java.util.Scanner;

public class MainPractica8 
{

    public static void main(String[] args) 
    {
        BibliotecaS4564 biblioteca = new BibliotecaS4564();

        biblioteca.agregarLibro(new Libro0112("Java Basico", "Juan Perez", "Programacion", 2018));
        biblioteca.agregarLibro(new Libro0112("Estructuras de Datos", "Ana Gomez", "Programacion", 2020));
        biblioteca.agregarLibro(new Libro0112("Historia de Mexico", "Luis Martinez", "Historia", 2015));
        biblioteca.registrarUsuario(2104564, "Sebastian Flores");
        biblioteca.registrarUsuario(1995432, "Maria Flores");

        Scanner sc = new Scanner(System.in);
        int opcion;

        do 
        {
            System.out.println("\n--- Menu Biblioteca ---");
            System.out.println("1. Mostrar libros");
            System.out.println("2. Buscar libro por titulo");
            System.out.println("3. Filtrar por categoria");
            System.out.println("4. Ordenar libros por titulo");
            System.out.println("5. Ordenar libros por autor");
            System.out.println("6. Agregar usuario");
            System.out.println("7. Actualizar libro");
            System.out.println("8. Reservar libro");
            System.out.println("9. Cancelar reserva");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) 
            {
                case 1 -> biblioteca.medirTiempo(biblioteca::mostrarLibros, "Mostrar libros");
                case 2 -> 
                {
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();
                    biblioteca.medirTiempo(() -> {
                        Libro0112 l = biblioteca.buscarPorTitulo(titulo);
                        System.out.println(l != null ? l : "Libro no encontrado");
                    }, "Buscar libro por titulo");
                }
                case 3 -> 
                {
                    System.out.print("Categoria: ");
                    String cat = sc.nextLine();
                    biblioteca.medirTiempo(() -> {
                        biblioteca.filtrarPorCategoria(cat).forEach(System.out::println);
                    }, "Filtrar por categoria");
                }
                case 4 -> biblioteca.medirTiempo(biblioteca::ordenarLibrosPorTitulo, "Ordenar libros por titulo");
                case 5 -> biblioteca.medirTiempo(biblioteca::ordenarLibrosPorAutor, "Ordenar libros por autor");
                case 6 -> 
                {
                    System.out.print("Matricula: ");
                    int matricula = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    biblioteca.medirTiempo(() -> biblioteca.registrarUsuario(matricula, nombre), "Agregar usuario");
                }
                case 7 -> 
                {
                    System.out.print("Titulo del libro a actualizar: ");
                    String titulo = sc.nextLine();
                    Libro0112 l = biblioteca.buscarPorTitulo(titulo);
                    if (l != null) {
                        System.out.print("Nuevo titulo: ");
                        String nt = sc.nextLine();
                        System.out.print("Nuevo autor: ");
                        String na = sc.nextLine();
                        System.out.print("Nueva categoria: ");
                        String nc = sc.nextLine();
                        System.out.print("Nuevo año: ");
                        int naño = sc.nextInt();
                        sc.nextLine();
                        biblioteca.medirTiempo(() -> biblioteca.actualizarLibro(l, nt, na, nc, naño), "Actualizar libro");
                    } else 
                        System.out.println("Libro no encontrado");
                }
                case 8 -> 
                {
                    System.out.print("Titulo del libro a reservar: ");
                    String t = sc.nextLine();
                    Libro0112 l = biblioteca.buscarPorTitulo(t);
                    biblioteca.medirTiempo(() -> {
                        if (l != null) {
                            biblioteca.reservarLibro(l);
                            System.out.println("Libro reservado");
                        } else {
                            System.out.println("Libro no encontrado");
                        }
                    }, "Reservar libro");
                }
                case 9 -> 
                {
                    System.out.print("Titulo del libro a cancelar reserva: ");
                    String t = sc.nextLine();
                    Libro0112 l = biblioteca.buscarPorTitulo(t);
                    biblioteca.medirTiempo(() -> {
                        if (l != null) biblioteca.cancelarReserva(l);
                        else System.out.println("Libro no encontrado");
                    }, "Cancelar reserva");
                }
            }

        } while (opcion != 0);

        sc.close();
    }
}
