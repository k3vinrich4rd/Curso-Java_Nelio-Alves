package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

/**
 * Ler uma palavra com next().
 * <p>Por que: next() para no primeiro espaço.
 * <p>Observe: digitando "Kevin Richard", sai só "Kevin". Para a linha toda, use nextLine().
 */
public class UtilizandoScannerString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String x = input.next();
        System.out.println("Você digitou: " + x);

        input.close();
    }
}
