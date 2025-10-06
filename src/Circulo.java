public class Circulo implements FormaGeometrica{
    // Area = pi * radio²
    double radio;
    
    public Circulo(double radio){
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return (Math.PI*Math.pow(radio, radio));
        
    }

    @Override
    public double calcularPerimetro() {
        return (2*(Math.PI)*radio);
        
    }

    @Override
    public String obtenerNombre() {
        return "Circulo";
    }
  
}
