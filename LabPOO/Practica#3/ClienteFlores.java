public class ClienteFlores
{
    
    protected String nombre;             
    protected String apellido;
    private String idCliente;           
    private CuentaBancaria0112 cuenta;   

    
    public ClienteFlores(String nombre, String apellido, String idCliente, CuentaBancaria0112 cuenta) 
    {
        this.nombre = nombre;
        this.apellido = apellido;
        this.idCliente = idCliente;
        this.cuenta = cuenta;
    }

    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }

    public CuentaBancaria0112 getCuenta() { return cuenta; }
    public void setCuenta(CuentaBancaria0112 cuenta) { this.cuenta = cuenta; }

    
    @Override
    public String toString() 
    {
        return "Cliente: " + nombre + " " + apellido +
               "\nID: " + idCliente +
               "\n" + cuenta.toString();
    }
}
