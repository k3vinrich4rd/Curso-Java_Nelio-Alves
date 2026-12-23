package c01_entrada_e_saida.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> ler dois int e somar.
 * <p>Enunciado: Faça um programa para ler dois valores inteiros, e depois mostrar na tela a soma desses
 * números com uma mensagem explicativa
 */
public class Ex01_Soma {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int firstNumber = input.nextInt();
        int secondNumber = input.nextInt();

        int soma = firstNumber + secondNumber;

        System.out.println("SOMA = " + soma);

        input.close();

    }
}
