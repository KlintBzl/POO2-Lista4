
package lista4.pkg5;

public class Programador extends Funcionario {
    private int quantidadeProjetos;
    private double bonusPorProjeto;

    public Programador(String nome, double salarioBase, int quantidadeProjetos, double bonusPorProjeto) {
        super(nome, salarioBase);
        this.quantidadeProjetos = quantidadeProjetos;
        this.bonusPorProjeto = bonusPorProjeto;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (quantidadeProjetos * bonusPorProjeto);
    }
}
