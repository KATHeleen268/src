package negocios;

import dados.RepositorioReceita;
import negocios.basicas.Receita;

public class CadastroReceita {
    private RepositorioReceita repoReceita = new RepositorioReceita();

    public void emitirReceita(Receita receita) throws Exception {
        if (receita == null) {
            throw new Exception("Receita não pode ser nula");
        }
        if(receita.getPaciente() == null || receita.getMedicoResponsavel() == null) {
            throw new Exception("Paciente e Médico responsável devem ser informados.");
        }
        if (receita.getPrescricoes().isEmpty()) {
            throw new Exception("A receita deve conter pelo menos uma prescrição.");
        }

        repoReceita.adicionarReceita(receita);
    }

    public RepositorioReceita getRepositorio() {
        return repoReceita;
    }
    
}
