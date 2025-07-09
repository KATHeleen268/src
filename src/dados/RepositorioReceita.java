package dados;

import java.util.ArrayList;

import negocios.basicas.Receita;

public class RepositorioReceita {
    private ArrayList<Receita> receitas = new ArrayList<>();

    public void adicionarReceita(Receita receita) {
        receitas.add(receita);
    }

    public ArrayList<Receita> listarReceitas() {
        return receitas;
    }
}
