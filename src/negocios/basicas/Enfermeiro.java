package negocios.basicas;

public class Enfermeiro extends Funcionario {

    private Setor setor;
    
    public Enfermeiro(String nome, String matricula, Setor setor) {
        super(nome, matricula);
        this.setor = setor;
    }

    public Setor getSetor() {
        return setor;
    }

    public void setSetor(Setor setor) {
        this.setor = setor;
    }

    @Override
    public String toString() {
        return super.toString() +
         ", Setor: " + (setor != null ? setor.getNome(): "Não definido");
    }
}
