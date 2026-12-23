package c13_exercicios_basicos;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> porcentagem com double.
 * <p>Enunciado: 7 - Crie um algoritmo que lê o salário de um funcionário, reajusta o salário em 7% e
 * mostra o resultado.
 */
public class Ex07_ReajusteDeSalario {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your salary: ");
        double salary = input.nextDouble();

        double addition = salary * 0.07;
        double adjustment = addition + salary;

        System.out.printf("Your salary after the seven percent increase is: %.2f", adjustment);

        input.close();

    }
}
