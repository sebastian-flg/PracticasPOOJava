public class MainPractica5 
{

    public static void main(String[] args) 
    {

        Figura01[] figuras = new Figura01[3];

        figuras[0] = new CirculoFlores(5);
        figuras[1] = new RectanguloFlores(4, 6);
        figuras[2] = new TrianguloFlores(3, 4);

        CalculadoraGeometrica4564 calc = new CalculadoraGeometrica4564();

        for (Figura01 f : figuras) 
        {
            calc.procesarFigura(f);

            if (f instanceof CirculoFlores) 
            {
                CirculoFlores c = (CirculoFlores) f; 
                f.mostrarNombre();
                System.out.println("Area con sobrecarga (radio 10): " + c.calcularArea(10));
            }

            if (f instanceof RectanguloFlores) {
                RectanguloFlores r = (RectanguloFlores) f; 
                f.mostrarNombre();
                System.out.println("Perimetro con sobrecarga (5, 5): " + r.calcularPerimetro(5, 5));
            }

            if (f instanceof TrianguloFlores) {
                TrianguloFlores t = (TrianguloFlores) f; 
                f.mostrarNombre();
                System.out.println("Area con sobrecarga (6, 6): " + t.calcularArea(6, 6));
            }

            System.out.println("-----------------------------------");
        }
    }
}
