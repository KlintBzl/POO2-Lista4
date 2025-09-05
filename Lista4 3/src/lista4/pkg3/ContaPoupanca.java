
package lista4.pkg3;

public class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        if (saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque realizado (Poupança): R$ " + valor);
        } else {
            System.out.println("Saldo insuficiente (Poupança)!");
        }
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Depósito realizado (Poupança): R$ " + valor);
    }
}
