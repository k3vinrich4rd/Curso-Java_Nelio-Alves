package c04_repeticao.para_for.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> for com filtro por if.
 * <p>Enunciado: Leia um valor inteiro X (1 &lt;= X &lt;= 1000). Em seguida mostre os ímpares de 1 até
 * X, um valor por linha, inclusive o X, se for o caso.
 */
public class Ex01_Impares {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();

        for (int i = 0; i <= x; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
        input.close();
    }
}
