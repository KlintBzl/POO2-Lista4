
package lista4.pkg5;

public class Lista45 {

    public static void main(String[] args) {
        Funcionario f1 = new Gerente("Alice", 5000.0);
        Funcionario f2 = new Programador("Bruno", 3000.0, 4, 500.0);

        System.out.println(f1);
        System.out.println(f2);

        Funcionario[] funcionarios = { f1, f2 };

        System.out.println("\n--- Cálculo dos salários ---");
        for (Funcionario f : funcionarios) {
            System.out.println(f.nome + " -> R$ " + f.calcularSalario());
        }
    }
    
}
