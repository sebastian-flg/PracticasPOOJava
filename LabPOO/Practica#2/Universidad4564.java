public class Universidad4564
{
    public EstudianteSF[] estudiantes;
    public int contador; 

    public Universidad4564(int capacidad) 
    {
        estudiantes = new EstudianteSF[capacidad];
        contador = 0;
    }

    public void agregarEstudiante(EstudianteSF nuevo) 
    {
        if (contador < estudiantes.length) 
        {
            estudiantes[contador] = nuevo;
            contador++;
            System.out.println("Estudiante agregado: " + nuevo.nombre);
        } 
        else 
        {
            System.out.println("No se puede agregar, la universidad esta llena.");
        }
    }

    public EstudianteSF buscarPorMatricula(int matricula) 
    {
        for (int i = 0; i < contador; i++) 
        {
            if (estudiantes[i].matricula == matricula) 
                return estudiantes[i];
        }
        return null;
    }

    public void mostrarEstudiantes() 
    {
        if (contador == 0) 
        {
            System.out.println("No hay estudiantes registrados.");
        } 
        else 
        {
            System.out.println("----- Lista de estudiantes -----");
            for (int i = 0; i < contador; i++) 
            {
                estudiantes[i].mostrarInformacion();
            }
        }
    }
}

