package c08_vetores.desafio_pensionato;

import java.util.Scanner;

/**
 * Desafio: 10 quartos representados por um vetor de objetos.
 * <p>Por que: o número do quarto é o índice; posição null significa quarto vago.
 * <p>Observe: a listagem sai na ordem dos quartos, não na ordem de cadastro.
 * <p>Atenção: quartos válidos vão de 0 a 9; outro número lança ArrayIndexOutOfBoundsException.
 */
public class Pensionato {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 10 posições, todas null
        Rent[] room = new Rent[10];

        System.out.print("How many rooms will be rented? ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nRent #" + i + " :");
            System.out.print("Name: ");
            input.nextLine();
            String name = input.nextLine();
            System.out.print("Email: ");
            String email = input.next();
            System.out.print("Room: ");
            int roomNumber = input.nextInt();
            // usa o número do quarto como índice
            room[roomNumber] = new Rent(name, email);
        }

        System.out.println("\nBusy rooms: ");
        for (int i = 0; i < 10; i++) {
            // sem este teste, os quartos vagos também seriam impressos ("null")
            if (room[i] != null) {
                System.out.println(i + ": " + room[i]);
            }
        }

        input.close();

    }
}
