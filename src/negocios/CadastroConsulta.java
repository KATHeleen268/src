package negocios;

import dados.RepositorioConsulta;
import negocios.basicas.Consulta;

public class CadastroConsulta {
    private RepositorioConsulta repoConsulta = new RepositorioConsulta();

    public void cadastrarConsulta(Consulta consulta) throws Exception {
        if(consulta.getPaciente() == null) {
            throw new Exception("Paciente inválido.");
        }

        if(consulta.getMedicoResponsavel() == null) {
            throw new Exception("Médico responsável inválido.");
        }
        if(consulta.getDataHora() == null) {
            throw new Exception("Data e hora inválidas.");
        }

        repoConsulta.adicionarConsulta(consulta);
    }
    
    public RepositorioConsulta getRepositorio() {
        return repoConsulta;
    }
}
