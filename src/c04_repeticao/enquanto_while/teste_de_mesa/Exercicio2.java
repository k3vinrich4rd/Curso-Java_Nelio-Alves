package c04_repeticao.enquanto_while.teste_de_mesa;

/**
 * <p><b>Treina:</b> teste de mesa: duas variáveis mudando até a condição ficar falsa.
 */
public class Exercicio2 {
    public static void main(String[] args){
        int x = 2;
        int y = 10;
        System.out.println("Olá");
        while (x< y){
            System.out.println(x + " - " + y);
            x *= 2;
            y += 1;
        }
    }
}
