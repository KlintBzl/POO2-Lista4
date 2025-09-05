
package lista4.pkg1;

public class Triangulo extends FormaGeométrica{
    
    double altura, largura;

    public Triangulo(double altura, double largura) {
        this.altura = altura;
        this.largura = largura;
    }
    
    @Override
    public double calcularArea() {
        return (altura * largura) / 2;
    }

    @Override
    public String toString() {
        return "Triangulo{" + "altura=" + altura + ", largura=" + largura + '}';
    }
    
}
