package c03_condicionais.exercicios.versao_melhorada;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * <p><b>Treina:</b> par ou ímpar com tratamento de entrada inválida.
 * <p>Enunciado: Fazer um programa para ler um número inteiro e dizer se este número é par ou ímpar.
 */
public class Ex02_ParOuImpar {

    public static void main(String[] args) {
        // Usando try-with-resources para garantir que o Scanner seja fechado automaticamente
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Digite um número inteiro: ");
            int numero = input.nextInt();

            if (numero % 2 == 0) {
                System.out.println("PAR");
            } else {
                System.out.println("ÍMPAR");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Por favor, insira um número inteiro.");
        }
    }
}
