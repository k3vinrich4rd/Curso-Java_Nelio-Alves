package c12_enum_e_composicao.postagem_e_comentarios;

/**
 * Comentário de uma postagem.
 * <p>Por que: a parte "muitos" da composição.
 * <p>Observe: guarda só o texto.
 */
public class Comment { //Comentário
    private String text;

    public Comment() {

    }

    public Comment(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
