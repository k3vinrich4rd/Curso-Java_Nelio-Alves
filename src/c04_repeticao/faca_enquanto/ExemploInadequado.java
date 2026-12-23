package c04_repeticao.faca_enquanto;

import java.util.Scanner;

/**
 * O mesmo conversor feito com while (maneira inadequada).
 * <p>Por que: para mostrar o código duplicado que o do-while evita.
 * <p>Observe: o bloco de leitura aparece duas vezes. Compare com ExemploAdequado.
 */
public class ExemploInadequado {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        double c = input.nextDouble();
        double f = 9.0 * c / 5.0 + 32;
        System.out.printf("Equivalente em Fahrenheit: %.1f\n", f);
        System.out.print("Deseja repetir (s/n)? ");
        char resp = input.next().charAt(0);

        // tudo abaixo repete o que já foi escrito acima
        while (resp != 'n') {
            System.out.print("Digite a temperatura em Celsius: ");
            c = input.nextDouble();
            f = 9.0 * c / 5.0 + 32;
            System.out.printf("Equivalente em Fahrenheit: %.1f\n", f);
            System.out.print("Deseja repetir (s/n)? ");
            resp = input.next().charAt(0);
        }
        input.close();
    }
}
