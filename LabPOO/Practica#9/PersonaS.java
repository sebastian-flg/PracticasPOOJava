import java.io.Serializable;

public class PersonaS implements Serializable 
{
    private static final long serialVersionUID = 1L; 
    private String nombre;
    private int edad;
    private String matricula;

    public PersonaS(String nombre, int edad, String matricula) 
    {
        this.nombre = nombre;
        this.edad = edad;
        this.matricula = matricula;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    @Override
    public String toString() {
        return nombre + ", " + edad + " años, Matricula: " + matricula;
    }
}
