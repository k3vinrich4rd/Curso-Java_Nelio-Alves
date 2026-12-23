package c04_repeticao.para_for.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> testar todos os candidatos com %.
 * <p>Enunciado: Ler um número inteiro N e calcular todos os seus divisores
 */
public class Ex06_Divisores {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {

            if (n % i == 0) {
                System.out.println(i);
            }
        }
        input.close();

    }
}
