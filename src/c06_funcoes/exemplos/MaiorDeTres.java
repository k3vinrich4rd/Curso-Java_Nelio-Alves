package c06_funcoes.exemplos;

import java.util.Scanner;

/**
 * Funções (métodos static): parâmetros e retorno.
 * <p>Por que: separa o cálculo (max) da exibição (showResult) e evita repetir código.
 * <p>Observe: max devolve um int; showResult é void e só imprime.
 */
public class MaiorDeTres {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int firstNumber = input.nextInt();
        int secondNumber = input.nextInt();
        int thirdNumber = input.nextInt();

        // o valor retornado é guardado numa variável
        int higher = max(firstNumber, secondNumber, thirdNumber);
        showResult(higher);

        input.close();
    }

    // tipo de retorno + nome + parâmetros
    public static int max(int firstNumber, int secondNumber, int thirdNumber) {
        int aux;
        if ((firstNumber >= secondNumber) && firstNumber >= thirdNumber) {
            aux = firstNumber;
        } else if ((secondNumber >= firstNumber) && secondNumber >= thirdNumber) {
            aux = secondNumber;
        } else {
            aux = thirdNumber;
        }
        // devolve o valor e encerra o método
        return aux;
    }

    public static void showResult(int higher) {
        System.out.println("Higher = " + higher);
    }

}
