
package lista4.pkg4;

public abstract class Pagamento {
    protected double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    // Método abstrato
    public abstract double calcularValor();

    
}
