package dados;

import java.util.ArrayList;
import negocios.basicas.Internacao;

public class RepositorioInternacao {
    private ArrayList<Internacao> internacoes = new ArrayList<>();

    public void adicionarInternacao(Internacao internacao) {
        internacoes.add(internacao);
    }

    public ArrayList<Internacao> listarInternacoes() {
        return internacoes;
    }

    public Internacao buscarPorPaciente(String nomePaciente) {
        for (Internacao internacao : internacoes) {
            if (internacao.getPaciente().getNome().equalsIgnoreCase(nomePaciente)) {
                return internacao;
            }
        }
        return null;
    }
}
