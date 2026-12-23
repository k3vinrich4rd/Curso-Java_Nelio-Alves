package c13_exercicios_basicos;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> nextLine e concatenação.
 * <p>Enunciado: 10 - Crie um algoritmo que leia o primeiro nome do usuário e escreva uma saudação para
 * ele.
 */
public class Ex10_Saudacao {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.println("Hello " + name + " welcome ");

        input.close();
    }
}
