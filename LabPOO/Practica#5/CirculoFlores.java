public class CirculoFlores extends Figura01
{
    private double radio;

    public CirculoFlores(double radio)
    {
        super("Circulo");
        this.radio = radio;
    }

    public double calcularArea(double radio) {
        return Math.PI * radio * radio;
    }

    public double calcularArea(int radio) {
        return Math.PI * radio * radio;
    }

    public double calcularArea(float radio) {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    @Override 
    public double calcularDiagonal() {
        return 2 * radio;
    }
}