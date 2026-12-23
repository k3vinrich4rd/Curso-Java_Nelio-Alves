package c12_enum_e_composicao.postagem_e_comentarios;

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
