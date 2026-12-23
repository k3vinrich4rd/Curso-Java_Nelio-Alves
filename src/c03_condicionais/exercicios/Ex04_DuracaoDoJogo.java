package c03_condicionais.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> condição para virar o dia.
 * <p>Enunciado: Leia a hora inicial e a hora final de um jogo. A seguir calcule a duração do jogo,
 * sabendo que o mesmo pode começar em um dia e terminar em outro, tendo uma duração mínima de 1 hora e
 * máxima de 24 horas
 */
public class Ex04_DuracaoDoJogo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int startTime = input.nextInt();
        int finalHour = input.nextInt();
        int duration;

        if (startTime < finalHour) {
            duration = finalHour - startTime;
        } else {
            duration = 24 - startTime + finalHour;
        }
        System.out.println("THE GAME DURATION " + duration + " HOUR(S)");

        input.close();
    }
}
