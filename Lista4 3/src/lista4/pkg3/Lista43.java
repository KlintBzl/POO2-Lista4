
package lista4.pkg3;

public class Lista43 {

    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaCorrente("João", 1000.0, 500.0);
        ContaBancaria conta2 = new ContaPoupanca("Maria", 2000.0);

        System.out.println(conta1);
        System.out.println(conta2);

        // Operações
        conta1.depositar(300.0);
        conta1.sacar(1200.0);

        conta2.depositar(500.0);
        conta2.sacar(3000.0); 

        System.out.println("\n--- Saldo Final ---");
        System.out.println(conta1);
        System.out.println(conta2);
    }
    
}
