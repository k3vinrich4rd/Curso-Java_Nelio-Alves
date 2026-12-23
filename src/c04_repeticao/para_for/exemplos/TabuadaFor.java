package c04_repeticao.para_for.exemplos;

import java.util.Scanner;

/**
 * Tabuada com for.
 * <p>Por que: quando se sabe quantas voltas serão (10), o for é a escolha natural.
 * <p>Observe: saída no formato "1 x N = resultado".
 */
public class TabuadaFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int N = input.nextInt();
        int multiple = 0;

        // com <= o 10 entra; com < pararia no 9
        for (int i = 1; i <= 10; i++) {
            multiple = i * N;
            System.out.println(i + " x " + N + " = " + multiple);
        }

        input.close();
    }
}
