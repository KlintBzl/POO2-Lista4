
package lista4.pkg4;

public class PagamentoBoleto extends Pagamento {
    private double desconto;

    public PagamentoBoleto(double valor, double desconto) {
        super(valor);
        this.desconto = desconto;
    }

    @Override
    public double calcularValor() {
        return valor - (valor * desconto / 100);
    }

    @Override
    public String toString() {
        return String.format("Pagamento com Boleto (Valor final: R$ %.2f)", calcularValor());
    }
}
