package c08_vetores.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> for-each, cast para double e caso sem nenhum par.
 */
public class Ex09_MediaDosPares {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("How many elements will the vector have? ");
        int n = input.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter " + (i + 1) + "º number: ");
            numbers[i] = input.nextInt();
        }

        int numbersPairs = 0;
        int sumPairs = 0;
        for (int number : numbers) {
            if (number % 2 == 0) {
                sumPairs += number;
                numbersPairs++;
            }
        }

        if (numbersPairs == 0) {
            System.out.println("NENHUM NUMERO PAR");
        } else {
            double averagePairs = (double) sumPairs / numbersPairs;
            System.out.printf("AVERAGE PAIRS = %.1f", averagePairs);
        }
        input.close();
    }
}
