public class MainUniversidad 
{
    public static void main(String[] args) 
    {
        Universidad4564 uni = new Universidad4564(10);

        EstudianteSF e1 = new EstudianteSF(); 
        EstudianteSF e2 = new EstudianteSF("Sebastian Flores Gonzalez", 2104564);
        EstudianteSF e3 = new EstudianteSF("Carlos Perez", 217860, 20, "Ingenieria", 3);
        EstudianteSF e4 = new EstudianteSF("Laura Gomez", 201783, 22, "Arquitectura", 6);
        EstudianteSF e5 = new EstudianteSF("Diego Hernandez", 190062, 23, "Derecho", 9);

        uni.agregarEstudiante(e1);
        uni.agregarEstudiante(e2);
        uni.agregarEstudiante(e3);
        uni.agregarEstudiante(e4);
        uni.agregarEstudiante(e5);

        uni.mostrarEstudiantes();

        EstudianteSF encontrado = uni.buscarPorMatricula(2104564);
        if (encontrado != null) 
        {
            System.out.println("\nEstudiante encontrado:");
            encontrado.mostrarInformacion();
        } else 
            System.out.println("Estudiante no encontrado.");

        e3.avanzarSemestre();
        e4.cambiarCarrera("Diseño");
        e5.calcularPromedio(new double[] {9.5, 8.7, 9.0});
        System.out.println("¿" + e5.nombre + " puede titularse? " + e5.puedeTitularse());
    }
}
