package c03_condicionais.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> operador || (ou). Atenção: se um valor for 0, o % lança ArithmeticException.
 * <p>Enunciado: Leia 2 valores inteiros (A e B). Após, o programa deve mostrar uma mensagem "Sao
 * Multiplos" ou "Nao sao Multiplos", indicando se os valores lidos são múltiplos entre si. Atenção: os
 * números devem poder ser digitados em ordem crescente ou decrescente
 */
public class Ex03_Multiplos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int A = input.nextInt();
        int B = input.nextInt();

        if (A % B == 0 || B % A == 0) {
            System.out.println("ARE MULTIPLES");
        } else {
            System.out.println("ARE NOT MULTIPLES");
        }
        input.close();
    }
}
