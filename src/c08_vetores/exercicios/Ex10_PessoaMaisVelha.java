package c08_vetores.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> maior valor em um vetor e nome em outro.
 */
public class Ex10_PessoaMaisVelha { //Pessoa mais velha
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("How many people are you going to type? ");
        int n = input.nextInt();

        String[] names = new String[n];
        int[] age = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Data from " + (i + 1) + "º person: ");
            System.out.print("Name: ");
            names[i] = input.next();
            System.out.print("Age: ");
            age[i] = input.nextInt();
        }

        int ageOfMajority = age[0];
        int higherPosition = 0;

        for (int i = 0; i < n; i++) {
            if (age[i] > ageOfMajority){
                higherPosition = i;
                ageOfMajority = age[i];
            }
        }

        System.out.printf("\nOLDER PERSON: %s\n", names[higherPosition]);

        input.close();
    }
}
