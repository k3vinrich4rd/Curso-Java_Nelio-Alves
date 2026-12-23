package c04_repeticao.para_for.treino;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> acumulador de soma com N leituras.
 */
public class Treino1_Soma {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int N = input.nextInt();
        int sun = 0;
        for (int i = 0; i < N; i++) {
            int x = input.nextInt();
            sun += x;
        }
        System.out.println(sun);
        input.close();
    }
}
