package fachada;

import negocios.basicas.Internacao;
import negocios.basicas.Paciente;
import negocios.CadastroInternacao;
import negocios.CadastroPaciente;

public class Fachada {

    // Paciente

    private CadastroPaciente controlPaciente = new CadastroPaciente();
    private CadastroInternacao controlInternacao = new CadastroInternacao();

    public void cadastrarPaciente(Paciente paciente) throws Exception {
        controlPaciente.cadastrarPaciente(paciente);
    }

    public void listarPacientes() {
        for (Paciente paciente : controlPaciente.listarPacientes()) {
            System.out.println(paciente);
        }
    }

    public Paciente buscarPacientePorNome(String nome) throws Exception{
        return controlPaciente.buscarPorNome(nome);
    }


    public void cadastrarInternacao(Internacao internacao) throws Exception {
        controlInternacao.cadastrarInternacao(internacao);
    }
}



