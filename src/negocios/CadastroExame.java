package negocios;

import java.util.ArrayList;
import dados.RepositorioExame;
import negocios.basicas.Exame;

public class CadastroExame {
    
    private RepositorioExame repoExame = new RepositorioExame();

    public void emitirPedidoExame(Exame exame) throws Exception {
        if (exame.getTipoDoExame() == null || exame.getTipoDoExame().isBlank()) {
            throw new Exception("Tipo do exame inválido. Não pode ser nula.");
        }
        if (exame.getDataDoAgendamento() == null) {
            throw new Exception("Data do agendamento inválida. Não pode ser nula.");
        }

        repoExame.adicionarExame(exame);
    }

    public ArrayList<Exame> listarExames() {
        return repoExame.listarExames();
    }
}
