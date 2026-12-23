package c08_vetores.desafio_pensionato;

/**
 * Classe de um aluguel: nome e e-mail do estudante.
 * <p>Por que: cada quarto ocupado aponta para um Rent.
 * <p>Observe: toString define como o quarto aparece na listagem.
 */
public class Rent { //Aluguel
    private String name;
    private String email;

    public Rent() {

    }

    public Rent(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return
                name + ", " + email;
    }
}
