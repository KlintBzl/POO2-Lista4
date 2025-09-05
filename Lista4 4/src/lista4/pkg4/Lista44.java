
package lista4.pkg4;

public class Lista44 {

    public static void main(String[] args) {
         Pagamento p1 = new PagamentoCartaoCredito(1000.0, 5.0);
        Pagamento p2 = new PagamentoBoleto(1000.0, 10.0);

        System.out.println(p1);
        System.out.println(p2);

        
        Pagamento[] pagamentos = { p1, p2 };

        System.out.println("\n--- Cálculo dos valores ---");
        for (Pagamento p : pagamentos) {
            System.out.println("Valor calculado: R$ " + p.calcularValor());
        }
    }
    
}
