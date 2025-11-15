public class CuentaBancaria0112 
{
    
    private String titular;
    private String numeroCuenta;
    private float saldo;
    private String tipoCuenta;

    public CuentaBancaria0112(String titular, String numeroCuenta, float saldo, String tipoCuenta) 
    {
        setTitular(titular);
        setNumeroCuenta(numeroCuenta);
        setSaldo(saldo);
        setTipoCuenta(tipoCuenta);
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) 
    {
        if (titular != null && titular.length() >= 3) 
            this.titular = titular;
        else 
            System.out.println("El nombre del titular debe tener al menos 3 caracteres.");
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) 
    {
        if (numeroCuenta != null && numeroCuenta.endsWith("4564")) 
            this.numeroCuenta = numeroCuenta;
        else 
            System.out.println("El numero de cuenta debe terminar en los digitos (4564).");
    }

    
    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) 
    {
        if (saldo >= 0) 
            this.saldo = saldo;
        else 
            System.out.println("El saldo no puede ser negativo.");
    }

    
    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) 
    {
        if (tipoCuenta.equalsIgnoreCase("Ahorro") || tipoCuenta.equalsIgnoreCase("Corriente")) {
            this.tipoCuenta = tipoCuenta;
        } else {
            System.out.println("El tipo de cuenta debe ser 'Ahorro' o 'Corriente'.");
        }
    }

    
    @Override
    public String toString() 
    {
        return "Titular: " + titular +
               "\nNumero de cuenta: " + numeroCuenta +
               "\nSaldo: $" + saldo +
               "\nTipo de cuenta: " + tipoCuenta;
    }
}
