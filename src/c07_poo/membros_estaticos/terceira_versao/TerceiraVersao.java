package c07_poo.membros_estaticos.terceira_versao;

import c07_poo.membros_estaticos.terceira_versao.util.Calculator2;
import java.util.Scanner;

/**
 * Chamar métodos static pelo nome da classe.
 * <p>Por que: não precisa de new quando não há estado.
 * <p>Observe: Calculator2.volume(radius), como em Math.sqrt.
 */
public class TerceiraVersao {

    public static void main(String[] args) { //Função main (Por padrão é estático)
        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = input.nextDouble();

        double c = Calculator2.circumference(radius);

        double v = Calculator2.volume(radius);

        System.out.printf("Circumference: %.2f\n" , c);
        System.out.printf("Volume: %.2f\n" , v);
        System.out.printf("PI value: %.2f\n" , Calculator2.PI);

        input.close();
    }
}
