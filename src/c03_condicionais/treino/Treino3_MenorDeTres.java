package c03_condicionais.treino;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> comparar três valores, inclusive com empate.
 * <p>Enunciado: Proposta do código: Exibir o menor numero na tela
 */
public class Treino3_MenorDeTres {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int oneNumber = input.nextInt();
        int secondNumber = input.nextInt();
        int thirdNumber = input.nextInt();

        if (oneNumber <= secondNumber && oneNumber <= thirdNumber) {
            System.out.println("SMALLER = " + oneNumber);
        } else if (secondNumber <= oneNumber && secondNumber <= thirdNumber) {
            System.out.println("SMALLER = " + secondNumber);
        } else {
            System.out.println("SMALLER = " + thirdNumber);
        }
    }
}
