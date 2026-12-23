package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

/**
 * Ler um único caractere (char).
 * <p>Por que: o Scanner não tem nextChar(); lê-se a palavra e pega-se a posição 0.
 * <p>Observe: digitando "Kevin", só o K é guardado.
 */
public class Char {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite a primeira letra do seu nome: ");
        // valor de entrada char
        char primeiraLetraDoNome = input.next().charAt(0); // charAt(0), pega somente a primeira letra
        input.close();

        System.out.print("A primeira letra do seu nome é: " + primeiraLetraDoNome);
    }
}
