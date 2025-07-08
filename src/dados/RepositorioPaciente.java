package dados;

import java.util.ArrayList;
import negocios.basicas.Paciente;

public class RepositorioPaciente {
    private ArrayList<Paciente> pacientes = new ArrayList<>();

    public void adicionarPaciente(Paciente paciente) {
        pacientes.add(paciente);
    }

    public Paciente buscarPorNome(String nome) {
        for (Paciente paciente : pacientes) {
            if (paciente.getNome().equalsIgnoreCase(nome)) {
                return paciente;
            }
        }
        return null;
    }

    public ArrayList<Paciente> listarPacientes() {
        return pacientes;
    }


}
