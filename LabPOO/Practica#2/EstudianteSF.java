public class EstudianteSF 
{
    public String nombre;
    public int matricula;
    public int edad;
    public String carrera;
    public int semestreActual;

    public EstudianteSF() 
    {
        this.nombre = "Desconocido";
        this.matricula = 0;
        this.edad = 0;
        this.carrera = "Sin asignar";
        this.semestreActual = 0;
    }

    public EstudianteSF(String nombre, int matricula) 
    {
        this.nombre = nombre;
        this.matricula = matricula;
        this.edad = 0;
        this.carrera = "Sin asignar";
        this.semestreActual = 1;
    }

    public EstudianteSF(String nombre, int matricula, int edad, String carrera, int semestreActual) 
    {
        this.nombre = nombre;
        this.matricula = matricula;
        this.edad = edad;
        this.carrera = carrera;
        this.semestreActual = semestreActual;
    }

    public void mostrarInformacion() 
    {
        System.out.println("----- Informacion del Estudiante -----");
        System.out.println("Nombre: " + nombre);
        System.out.println("Matricula: " + matricula);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Semestre actual: " + semestreActual);
        System.out.println("-------------------------------------");
    }

    public void avanzarSemestre() 
    {
        semestreActual++;
        System.out.println(nombre + " ha avanzado al semestre " + semestreActual);
    }

    public void cambiarCarrera(String nuevaCarrera) 
    {
        System.out.println(nombre + " ha cambiado de carrera: " + carrera + " a " + nuevaCarrera);
        carrera = nuevaCarrera;
    }

    public double calcularPromedio(double[] calificaciones) 
    {
        if (calificaciones.length == 0) return 0.0;
        double suma = 0;
        for (double nota : calificaciones) {
            suma += nota;
        }
        double promedio = suma / calificaciones.length;
        System.out.println("Promedio de " + nombre + ": " + promedio);
        return promedio;
    }

    public boolean puedeTitularse()
    {
        return semestreActual == 9;
    }
}
