package c12_enum_e_composicao.contratos_do_trabalhador;

/**
 * Departamento: a parte "um" da composição.
 * <p>Por que: o trabalhador tem um departamento.
 * <p>Observe: é uma classe própria, não uma String solta.
 */
public class Department { //Departamento
    private String name; //Nome

    public Department() {

    }

    public Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
