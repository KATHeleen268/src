package dados;

import java.util.ArrayList;
import negocios.basicas.Leito;

public class RepositorioLeito {
    private ArrayList<Leito> leitos = new ArrayList<>();

    public void adicionarLeito(Leito leito) {
        leitos.add(leito);
    }

    public Leito buscarPorNumero(String numero) {
        for (Leito leito : leitos) {
            if (leito.getNumero().equalsIgnoreCase(numero)) {
                return leito;
            }
        }
        return null;
    }

    public ArrayList<Leito> listarLeitos() {
        return leitos;
    }
}
