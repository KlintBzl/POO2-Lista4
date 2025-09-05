
package lista4.pkg2;

public class Passaro extends Animal{

    @Override
    public void emitirSom() {
        System.out.println("====================");
        System.out.println("O pássaro está piando");
    }

    @Override
    public void mover() {
        System.out.println("O pássaro voa nos céus explorando o mundo");
    }
    
}
