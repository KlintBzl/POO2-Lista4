
package lista4.pkg2;

public class Cachorro extends Animal{

    @Override
    public void emitirSom() {
        System.out.println("====================");
        System.out.println("O cachorro está latindo!");
    }

    @Override
    public void mover() {
        System.out.println("O cachorro corre pelas planícies com alta velocidade");
    }
    
}
