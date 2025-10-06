public class Rectangulo implements FormaGeometrica{
    double base;
    double altura;
    
    public Rectangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }


    @Override
    public double calcularArea() {
        return base*altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2*(base+altura);
    }

    @Override
    public String obtenerNombre() {
        return "Rectangulo";
    }
   
}
