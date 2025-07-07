package negocios.basicas;

public class Medico extends Funcionario {
    
    private String nome;
    private String CRM;
    private Especialidade especialidade;
    private String contato;

    public Medico(String nome, String matricula, String CRM, Especialidade especialidade) {
        super(nome, matricula); 
        this.CRM = CRM;
        this.especialidade = especialidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
			this.nome = nome;
		}
    }

    public String getCRM() {
        return CRM;
    }

    public void setCRM(String CRM) {
        if (CRM != null && !CRM.isEmpty()) {
			this.CRM = CRM;
		}
    }

    public Especialidade getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    @Override
    public String toString() {
    return "Médico: " + nome + 
           ", CRM: " + CRM + 
           ", Especialidade: " + (especialidade != null ? especialidade.getNome() : "Não informada") +
           ", Contato: " + (contato != null ? contato : "Não informado");
    }

}
