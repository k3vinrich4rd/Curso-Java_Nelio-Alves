package c04_repeticao.enquanto_while.exemplos;

import java.util.Scanner;

/**
 * while com valor sentinela: soma até digitarem 0.
 * <p>Por que: não se sabe quantas repetições serão; o teste vem antes de cada volta.
 * <p>Observe: digitando 0 logo de cara, o corpo nunca roda e a soma é 0.
 */
public class SomaAteZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // 1) lê antes do laço para ter o que testar
        // 3) lê de novo no fim; esquecer esta linha gera laço infinito
        int number = input.nextInt();
        int soma = 0;
        // 2) testa
        while (number != 0) {
            soma += number;
            number = input.nextInt();

        }
        System.out.println(soma);
        input.close();
    }
}
