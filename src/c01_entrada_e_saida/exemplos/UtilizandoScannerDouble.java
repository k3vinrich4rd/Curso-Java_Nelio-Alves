package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

/**
 * Ler um número real com nextDouble().
 * <p>Por que: nextInt() não aceita casas decimais.
 * <p>Observe: em pt-BR digite 2,5 (vírgula); com Locale.US, 2.5.
 */
public class UtilizandoScannerDouble {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double x = input.nextDouble();
        // cuidado: printf trata % como formato; para só juntar texto, prefira println
        System.out.printf("Você digitou: " + x);
        input.close();
    }
}
