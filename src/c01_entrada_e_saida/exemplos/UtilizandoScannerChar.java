package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

/**
 * Ler um char com next().charAt(0).
 * <p>Por que: serve para respostas de uma letra (s/n, M/F).
 * <p>Observe: se digitar várias letras, só a primeira é usada.
 */
public class UtilizandoScannerChar {
    public static void main (String [] args){
        Scanner input = new Scanner(System.in);
        // next() devolve String; charAt(0) pega o primeiro caractere
        char x = input.next().charAt(0);
        System.out.println("você digitou: " + x);
        input.close();
    }
}
