package c04_repeticao.para_for.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> evitar divisão por zero e usar cast para não fazer divisão inteira.
 * <p>Enunciado: Fazer um programa para ler um número N. Depois leia N pares de números e mostre a
 * divisão do primeiro pelo segundo. Se o denominador for igual a zero, mostrar a mensagem "divisao
 * impossivel".
 */
public class Ex04_Divisao {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        for (int i = 0; i < n; i++) {
            int numerador = input.nextInt();
            int denominador = input.nextInt();

            if (denominador == 0) {
                System.out.println("Divisão impossivel");
            } else {
                double div = (double) numerador / denominador;
                System.out.println(div);
            }
        }
        input.close();
    }
}
