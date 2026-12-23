package c05_strings.exemplos;

/**
 * split: quebrar uma String em um vetor.
 * <p>Por que: para separar campos ou palavras por um separador.
 * <p>Observe: cada palavra vira uma posição (0, 1, 2); pedir a 3 daria ArrayIndexOutOfBoundsException.
 */
public class Split {
    public static void main(String[] args) {
        String s = "Kevin Richard Lindo";

        // o argumento é uma expressão regular; "." precisaria ser "\\."
        String[] vector = s.split(" ");
        System.out.println((vector[0]));
        System.out.println((vector[1]));
        System.out.println((vector[2]));
    }
}

/*
Aprendendo como funciona a 'split' (Dividir)
Divide valores de uma string em vetores
 */
