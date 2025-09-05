
package lista4.pkg2;

public class Gato extends Animal{

    @Override
    public void emitirSom() {
        System.out.println("====================");
        System.out.println("O gato está miando!");
    }

    @Override
    public void mover() {
        System.out.println("O gato está pulando de muro em muro e correndo livremente");
    }
    
}
