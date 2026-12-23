package c04_repeticao.enquanto_while.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> repetir até acertar a senha.
 * <p>Enunciado: Escreva um programa que repita a leitura de uma senha até que ela seja válida. Para
 * cada leitura de senha incorreta informada, escrever a mensagem "Senha Invalida". Quando a senha for
 * informada corretamente deve ser impressa a mensagem "Acesso Permitido" e o algoritmo encerrado.
 * Considere que a senha correta é o valor 2002.
 */
public class Ex01_SenhaValida {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int password = input.nextInt();

        while (password != 2002) {
            System.out.println("Invalid password");
            password = input.nextInt();
        }
        System.out.println("Access permitted");
        input.close();
    }
}
