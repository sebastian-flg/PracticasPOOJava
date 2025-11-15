public class EstudiantesSF 
{
    private String nombre;
    private String apellido;
    private int matricula;
    private String sexo;

    public EstudiantesSF(String nombre, String apellido, int matricula, String sexo) 
    {
        this.nombre = nombre;
        this.apellido = apellido;
        this.matricula = matricula;
        this.sexo = sexo;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public int getMatricula() { return matricula; }
    public void setMatricula(int matricula) { this.matricula = matricula; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
}

