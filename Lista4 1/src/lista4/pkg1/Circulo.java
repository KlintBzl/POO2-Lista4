
package lista4.pkg1;

public class Circulo extends FormaGeométrica{
    
    private double raio;
    
    public Circulo(double raio){
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        
        return Math.PI * raio * raio;
    }

    @Override
    public String toString() {
        return "Circulo{" + "raio=" + raio + '}';
    }
    
    
}
