package c04_repeticao.para_for.exemplos;

/**
 * for decrescente, de 30 até 1.
 * <p>Por que: basta começar no maior, testar &gt;= e usar i--.
 * <p>Observe: print (sem ln) mantém tudo na mesma linha.
 */
public class ContagemRegressiva {
    public static void main(String [] args){

        // início ; condição ; passo
        for (int i = 30; i >= 1; i --){
            System.out.print(i + " ");
        }
    }
}
