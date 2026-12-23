package c07_poo.membros_estaticos.segunda_versao;

import c07_poo.membros_estaticos.segunda_versao.util.Calculator;
import java.util.Scanner;

/**
 * Mesma conta usando um objeto Calculator (métodos de instância).
 * <p>Por que: mostra o custo de instanciar quando o objeto não guarda estado nenhum.
 * <p>Observe: é preciso o new antes de chamar os métodos.
 */
public class SegundaVersao {

    public static void main(String[] args) { //Função main (Por padrão é estático)
        Scanner input = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.print("Enter radius: ");
        double radius = input.nextDouble();

        double c = calculator.circumference(radius);

        double v = calculator.volume(radius);

        System.out.printf("Circumference: %.2f\n" , c);
        System.out.printf("Volume: %.2f\n" , v);
        System.out.printf("PI value: %.2f\n" , calculator.PI);

        input.close();
    }

    /*
        Não podemos chamar um método que não estático dentro de um método estático,
        então na mesma classe não se pode chamar dentro de um método estático
        outros métodos que não sejam estáticos sem antes criar um objeto (new)
     */

}
