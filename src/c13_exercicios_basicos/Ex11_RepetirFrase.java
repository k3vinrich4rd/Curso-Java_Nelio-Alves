package c13_exercicios_basicos;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> ler e repetir uma frase.
 * <p>Enunciado: 11 - Crie um algoritmo que leia uma frase do usuário e escreva na tela exatamente o que
 * o usuário digitar.
 */
public class Ex11_RepetirFrase {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter one phrase: ");
        String phrase = input.nextLine();

        System.out.println("You typed: " + phrase);
        input.close();

    }
}
