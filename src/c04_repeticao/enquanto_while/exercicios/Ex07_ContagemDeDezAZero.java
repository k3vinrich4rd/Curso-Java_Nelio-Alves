package c04_repeticao.enquanto_while.exercicios;

/**
 * <p><b>Treina:</b> contagem regressiva; o decremento vem antes do println, por isso sai de 10 a 0.
 */
public class Ex07_ContagemDeDezAZero {
    public static void main (String[] args){
        int count = 11;
        while (count > 0){
            count--;
            System.out.println(count);
        }
    }
}
