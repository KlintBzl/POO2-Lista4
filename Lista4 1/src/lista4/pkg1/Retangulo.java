
package lista4.pkg1;

public class Retangulo extends FormaGeométrica{
    
    double altura, largura;
    
    public Retangulo(double altura, double largura) {
        this.altura = altura;
        this.largura = largura;
    }
    
    @Override
    public double calcularArea() {
        return altura * largura;
    }
    
    @Override
    public String toString() {
        return "Retangulo{" + "altura=" + altura + ", largura=" + largura + '}';
    }
    
}
