import java.util.ArrayList;

public class CalculadoraFormas {
    public static void main(String[] args) throws Exception {

        ArrayList<FormaGeometrica> listaFiguras = new ArrayList<>();
        listaFiguras.add(new Circulo(3));
        listaFiguras.add(new Rectangulo(5, 2.5));
        listaFiguras.add(new Triangulo(2.3, 8, 9, 2.4, 10));

        for(FormaGeometrica figuras : listaFiguras ) {
            System.out.println("Nombre de la figura: " + figuras.obtenerNombre());
            System.out.println("Calculo del area: " + figuras.calcularArea());
            System.out.println("Calculo del perimetro: " + figuras.calcularPerimetro());
            System.out.println("--------------------------------------");
        }

    }
}
