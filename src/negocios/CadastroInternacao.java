package negocios;

import dados.RepositorioInternacao;
import negocios.basicas.Internacao;

public class CadastroInternacao {
    
    private RepositorioInternacao repoInternacao = new RepositorioInternacao();
    

    public void cadastrarInternacao(Internacao internacao) throws Exception {
        if (internacao.getDataEntrada() == null) {
            throw new Exception("Data de entrada não pode ser nula.");
        }
        
        if (internacao.getPaciente() == null || internacao.getPaciente().getNome() == null || internacao.getPaciente().getNome().isBlank()) {
            throw new Exception("Paciente inválido.");
        }
        
        if (internacao.getLeito() == null || internacao.getLeito().isOcupado()) {
            throw new Exception("Leito inválido ou já ocupado.");
        }
        
        if (internacao.getSetor() == null || internacao.getSetor().getNome() == null || internacao.getSetor().getNome().isBlank()) {
            throw new Exception("Setor inválido.");
        }

        internacao.getLeito().setOcupado(true); //  vai deixar o leito como ocupado
         // vai adicionar a internação ao repositório
        repoInternacao.adicionarInternacao(internacao);
    }

}
