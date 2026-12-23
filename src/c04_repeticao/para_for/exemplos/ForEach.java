package c04_repeticao.para_for.exemplos;

/**
 * for-each: percorrer todos os itens sem índice.
 * <p>Por que: mais curto e sem risco de errar o limite.
 * <p>Observe: os nomes saem na ordem do array.
 */
public class ForEach {
    public static void main(String[] args) {
        String[] names = {"Ketelyn", "Eduardo", "Vilma"};

        for (String name : names) { // ":" = em
            System.out.println(name);
        }
    }
}
