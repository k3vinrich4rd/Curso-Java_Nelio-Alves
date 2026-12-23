package c13_exercicios_basicos;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> if/else (o zero cai em "positive").
 * <p>Enunciado: 13 - Crie um algoritmo que leia um número do usuário e informe se e o número é positivo
 * ou negativo. (feito)
 */
public class Ex13_PositivoOuNegativo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number and let me know if it's positive or negative");
        System.out.print("Enter number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("The number is negative");
        } else {
            System.out.println("The number is positive");
        }
        input.close();
    }
}
