package c13_exercicios_basicos;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> resto da divisão por 2.
 * <p>Enunciado: 16 - Crie um algoritmo que leia um número do usuário e informe se e o número é par ou
 * ímpar.
 */
public class Ex16_ParOuImpar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number and find out if it is even or odd");
        System.out.print("Enter one number: ");
        int number = input.nextInt();

        if (number % 2 == 0) {
            System.out.println("The value " + number + " is even");

        } else {
            System.out.println("the value " + number + " is odd");
        }

        input.close();

    }
}
