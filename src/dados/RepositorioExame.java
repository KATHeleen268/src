package dados;

import java.util.ArrayList;
import negocios.basicas.Exame;

public class RepositorioExame {
    private ArrayList<Exame> exames = new ArrayList<>();    
    
    public void adicionarExame(Exame exame) {
        exames.add(exame);
    }

    public ArrayList<Exame> listarExames() {
        return exames;
    }
}
