
package lista4.pkg4;

public class PagamentoCartaoCredito extends Pagamento {
    private double taxa;

    public PagamentoCartaoCredito(double valor, double taxa) {
        super(valor);
        this.taxa = taxa;
    }

    @Override
    public double calcularValor() {
        return valor + (valor * taxa / 100);
    }

    @Override
    public String toString() {
        return String.format("Pagamento com Cartão de Crédito (Valor final: R$ %.2f)", calcularValor());
    }
}

