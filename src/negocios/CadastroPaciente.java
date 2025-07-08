package negocios;

import java.util.List;

import dados.RepositorioPaciente;
import negocios.basicas.Paciente;

public class CadastroPaciente {

    private RepositorioPaciente repo = new RepositorioPaciente();

    public void cadastrarPaciente(Paciente paciente) throws Exception {
        if(paciente.getNome() == null || paciente.getNome().isBlank()) {
            throw new Exception("Nome do paciente não pode estar vazio.");
        }

        if(paciente.getNome().length() > 150) {
            throw new Exception("Nome muito longo. Máximo de 150 caracteres.");
        }

        if(paciente.getNome().length() < 10) {
            throw new Exception("Nome muito curto. Mínimo de 10 caracteres.");
        }

        if(paciente.getDataNascimento() == null) {
            throw new Exception("Data de nascimento não pode ser nula.");
        }

        if(paciente.getPeso() <= 0) {
            throw new Exception("Peso inválido.");
        }

        if(paciente.getAltura() <= 0) {
            throw new Exception("Altura inválida.");
        }

        

        repo.adicionarPaciente(paciente);
    }

    public Paciente buscarPorNome(String nome) throws Exception {
            return repo.buscarPorNome(nome);
        }

    public List<Paciente> listarPacientes() {
        return repo.listarPacientes();
    }
	
}
