package negocios.basicas;

public class Emergencia {

    private Paciente paciente;
    private String descricao;
    private Prioridade prioridade;
    
    public Emergencia(Paciente paciente, String descricao, Prioridade prioridade) {
        this.paciente = paciente;
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public String getDescricao() {
        return descricao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    @Override
    public String toString() {
        return "Emergência: " + descricao + 
        " | Paciente: " + paciente.getNome() +
        " | Prioridade: " + prioridade;
    }
}
