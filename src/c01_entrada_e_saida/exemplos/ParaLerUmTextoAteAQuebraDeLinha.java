package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

/**
 * A armadilha do nextLine() depois de nextInt().
 * <p>Por que: nextInt() lê só o número e deixa o Enter no buffer; o nextLine() seguinte leria esse
 * resto vazio.
 * <p>Observe: com o nextLine() "de limpeza", as três frases aparecem inteiras.
 * <p>Anotações do estudo: Para não dar uma quebra de linha pendente ao utilizar o nextLine É necessário
 * usar um nextLine antes do nextLine que você vai requisitar
 */
public class ParaLerUmTextoAteAQuebraDeLinha {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero = input.nextInt();
        System.out.print("Digite uma frase: ");
        input.nextLine(); // Não vai deixar uma linha de quebra pendente
        String frase = input.nextLine();
        System.out.print("Digite mais uma frase: ");
        String frase2 = input.nextLine();
        System.out.print("Digite outra frase: ");
        String frase3 = input.nextLine();
        System.out.println();
        input.close();

        System.out.println("DADOS DIGITADOS: ");
        System.out.println(numero);
        System.out.println(frase);
        System.out.println(frase2);
        System.out.println(frase3);

    }
}
