public class RectanguloFlores extends Figura01 
{

    private double base;
    private double altura;

    public RectanguloFlores(double base, double altura) 
    {
        super("Rectangulo");
        this.base = base;
        this.altura = altura;
    }

    public double calcularPerimetro(double base, double altura) {
        return 2 * (base + altura);
    }

    public double calcularPerimetro(int base, int altura) {
        return 2 * (base + altura);
    }

    public double calcularPerimetro(float base, float altura) {
        return 2 * (base + altura);
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    @Override
    public double calcularDiagonal() {
        return Math.sqrt(base * base + altura * altura);
    }
}
