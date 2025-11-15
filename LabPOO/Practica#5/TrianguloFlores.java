public class TrianguloFlores extends Figura01
{

    private double base;
    private double altura;

    public TrianguloFlores(double base, double altura) {
        super("Triangulo");
        this.base = base;
        this.altura = altura;
    }

    
    public double calcularArea(double base, double altura) {
        return (base * altura) / 2;
    }

    public double calcularArea(int base, int altura) {
        return (base * altura) / 2;
    }

    public double calcularArea(float base, float altura) {
        return (base * altura) / 2;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return base + altura + Math.sqrt(base * base + altura * altura);
    }

    @Override
    public double calcularDiagonal() {
        return Math.sqrt(base * base + altura * altura); 
    }
}
