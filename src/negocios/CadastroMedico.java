package negocios;

import dados.RepositorioMedico;
import negocios.basicas.Medico;

public class CadastroMedico {
    private RepositorioMedico repoMedico = new RepositorioMedico();

    public void cadastrarMedico(Medico medico) throws Exception {
        if (medico.getNome() == null || medico.getNome().isBlank()) {
            throw new Exception("Nome do médico inválido.");
        };
        
        if (medico.getCRM() == null || medico.getCRM().isBlank()) {
            throw new Exception("CRM do médico não pode ser nulo ou vazio.");
        }
        if (repoMedico.buscaporCrMedico(medico.getCRM()) != null) {
            throw new Exception("Médico já cadastrado com este CRM.");
        }

        repoMedico.adicionarMedico(medico);
    }

    public Medico buscarMedicoPorCRM(String CRM) {
        return repoMedico.buscaporCrMedico(CRM);
    }
    
    public RepositorioMedico getRepoMedico() {
        return repoMedico;
    }
}
