package c13_exercicios_basicos;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> conta simples (idade x 365, sem anos bissextos).
 * <p>Enunciado: Crie um algoritmo que leia uma idade de uma pessoa e calcule quantos dias essa pessoa
 * já viveu.
 */
public class Ex05_DiasVividos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age and find out how many days you've lived: ");
        int age = input.nextInt();
        int daysAlreadyLived = age * 365;
        System.out.println("\nYou already lived: " + daysAlreadyLived);
        input.close();
    }
}
