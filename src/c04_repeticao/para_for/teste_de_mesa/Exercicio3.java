package c04_repeticao.para_for.teste_de_mesa;

public class Exercicio3 {
    public static void main(String[] args) {
        int y = 10;
        for (int i = 0; i < 4; i++) {
            System.out.print(i + " ");
            y += i;
            System.out.println(y);
        }
    }
}
