package c03_condicionais.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> if/else simples.
 * <p>Enunciado: Fazer um programa para ler um número inteiro, e depois dizer se este número é negativo
 * ou não.
 */
public class Ex01_Negativo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int negativeNumber = input.nextInt();

        if (negativeNumber < 0) {
            System.out.println("NEGATIVE");
        } else {
            System.out.println("NO NEGATIVE");
        }
        input.close();

    }
}
