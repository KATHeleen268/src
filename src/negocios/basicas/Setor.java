package negocios.basicas;

import java.util.ArrayList;
import java.util.List;

public class Setor {

    private String nome;
    private String codigo;
    private List<Leito> leitos = new ArrayList<>();

    public Setor(String nome, String codigo) {
    this.nome = nome;
    this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo != null && !codigo.isEmpty()) {
            this.codigo = codigo;
        }
    }

    public List<Leito> getLeitos() {
        return leitos;
    }

    public void adicionarLeito(Leito leito) {
        if (leito != null && !leitos.contains(leito)) {
            leitos.add(leito);
        }
    }

    public void removerLeito(Leito leito) {
        leitos.remove(leito);
    }

    @Override
    public String toString() {
        return "Setor: " + nome + 
        ", Código: " + codigo + 
        ", Quantidade de leitos: " + leitos.size();
    }
}
