package c03_condicionais.exemplos;

import java.util.Scanner;

/**
 * switch / case: escolher entre valores fixos.
 * <p>Por que: mais claro que vários else if comparando a mesma variável.
 * <p>Observe: sem o break, a execução "cai" no case seguinte.
 */
public class SwitchCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int daysWeek = input.nextInt();

        // aceita int, char, String e enum
        switch (daysWeek) {
            case 1:
                System.out.println("Days week: Sunday");
                break;
            case 2:
                System.out.println("Days week: Monday");
                break;
            case 3:
                System.out.println("Days week: Tuesday");
                break;
            case 4:
                System.out.println("Days week: Wednesday");
                break;
            case 5:
                System.out.println("Days week: Thursday");
                break;
            case 6:
                System.out.println("Days week: Friday");
                break;
            // roda quando nenhum case combina
            default:
                System.out.println("Days week: value invalid");
                break;
        }

    }
}
