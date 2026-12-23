package c07_poo.exercicios.aluno;

/**
 * <p><b>Treina:</b> métodos que decidem com base nos atributos (nota final e pontos que faltam).
 */
public class Student {

    public String name;
    public double firstNote;
    public double secondNote;
    public double thirdNote;

    public double finalNote() { //Nota final
        return firstNote + secondNote + thirdNote;
    }

    public double missingPoints() { //Pontos que faltaram para o aluno passar
        if (finalNote() < 60.0) {
            return 60.0 - finalNote();
        } else {
            return 0.0;
        }
    }

}
