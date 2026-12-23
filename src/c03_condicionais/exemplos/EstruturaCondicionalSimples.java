package c03_condicionais.exemplos;

/**
 * if sem else.
 * <p>Por que: o bloco só roda quando a condição é verdadeira; o resto do programa segue normal.
 * <p>Observe: como x = 5, "Boa tarde" não aparece.
 */
public class EstruturaCondicionalSimples {
    public static void main(String[] args) {
        int x = 5;

        System.out.println("Bom dia");

        // a condição precisa ser boolean
        if (x < 0) {
            System.out.println("Boa tarde");
        }
        System.out.println("Boa noite");
    }
}
