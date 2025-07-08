package fachada;

import negocios.basicas.Paciente; 
import negocios.CadastroPaciente;

public class Fachada {

    private CadastroPaciente controlPaciente = new CadastroPaciente();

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

}



