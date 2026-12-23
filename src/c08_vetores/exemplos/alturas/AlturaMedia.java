package c08_vetores.exemplos.alturas;

import java.util.Scanner;

/**
 * Vetor de double: criar, preencher, somar e tirar a média.
 * <p>Por que: guarda N valores em uma variável só, com acesso por índice.
 * <p>Observe: os índices vão de 0 a n-1.
 */
public class AlturaMedia {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter one number and calculate the average of heights entered: ");
        int n = input.nextInt();

        // tamanho fixo, definido na criação; posições começam em 0.0
        double[] heightOfPeople = new double[n];

        // < e não <=: a posição n não existe
        for (int i = 0; i < n; i++) {
            System.out.print("Enter " + (i + 1) + "º height value: ");
            heightOfPeople[i] = input.nextDouble();
        }

        double sum = 0.0;

        for (int i = 0; i < n; ++i) {
            sum += heightOfPeople[i];

        }
        // sum é double, então a divisão tem casas decimais
        double average = sum / n;
        System.out.printf("AVERAGE HEIGHT: %.2f ", average);

        input.close();
    }
}
