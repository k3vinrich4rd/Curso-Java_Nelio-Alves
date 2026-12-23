package c13_exercicios_basicos;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> subtrair 1 de um número.
 * <p>Enunciado: 3 - Crie um algoritmo que leia um número inteiro e mostre seu antecessor.
 */
public class Ex03_Antecessor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number and find out your predecessor: ");
        int number = input.nextInt();

        int predecessor = number - 1;
        System.out.println("\nThe predecessor of the entered number is the: " + predecessor);

        input.close();
    }
}
