package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

/**
 * Ler vários dados digitados na mesma linha, separados por espaço.
 * <p>Por que: next(), nextInt() e nextDouble() param no espaço e deixam o resto para a próxima leitura.
 * <p>Observe: o separador decimal do nextDouble() segue o Locale do computador (em pt-BR, vírgula).
 * <p>Anotações do estudo: Para ler dados na mesma linha:
 */
public class LendoDadosNaMesmaLinha {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Informe os dados: ");
        String nome = input.next(); // uma palavra (para no espaço)
        int idade = input.nextInt(); // próximo valor da mesma linha, já convertido para int
        double altura = input.nextDouble();
        input.close(); // sempre fechar com o input close

        System.out.println("Os dados lidos foram: ");
        System.out.println(nome);
        System.out.println(idade);
        System.out.println(altura);

    }
}
