package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

/**
 * Misturar nextInt() com nextLine().
 * <p>Por que: é preciso consumir o Enter que sobra depois do número.
 * <p>Observe: sem o primeiro nextLine(), s1 ficaria vazio.
 */
public class UtilizandoScannerComQuebraDeLinha {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        // consome o Enter deixado pelo nextInt()
        input.nextLine();
        String s1 = input.nextLine();
        String s2 = input.nextLine();
        String s3 = input.nextLine();

        System.out.println("Dados digitados:");
        System.out.println(x);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        input.close();

    }
}
