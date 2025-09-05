
package lista4.pkg1;

import java.util.ArrayList;

public class Lista41 {

    public static void main(String[] args) {
        ArrayList<FormaGeométrica> formas = new ArrayList<>();
        
        Circulo c1 = new Circulo(7);
        Circulo c2 = new Circulo(7);
        Retangulo r1 = new Retangulo(40, 5);
        Triangulo t1 = new Triangulo(5, 40);
        
        formas.add(c1);
        formas.add(c2);
        formas.add(t1);
        formas.add(r1);

        System.out.println("Áreas das formas geométricas:");
        for (FormaGeométrica forma : formas) {
            System.out.printf("%s → Área = %.2f\n", forma, forma.calcularArea());
        }
    }
    
}
