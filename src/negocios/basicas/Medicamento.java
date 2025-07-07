package negocios.basicas;

import java.time.LocalDate;

public class Medicamento {
    
    private String nome;
    private String fabricante;
    private LocalDate validade;
    private Posologia posologia;

    public Medicamento(String nome, String fabricante, LocalDate validade, Posologia posologia) {
        this.nome = nome;
        this.fabricante = fabricante;
        this.validade = validade;
        this.posologia = posologia;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        if (fabricante != null && !fabricante.isEmpty()) {
            this.fabricante = fabricante;
        }
    }

    public LocalDate getValidade() {
        return validade;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }

    public Posologia getPosologia() {
        return posologia;
    }

    public void setPosologia(Posologia posologia) {
        this.posologia = posologia;
    }

    @Override
    public String toString() {
        return "Medicamento: " + nome + 
               ", Fabricante: " + fabricante +
               ", Validade: " + validade +
               ", Posologia: [" + (posologia != null ? posologia.toString() : "Não informada") + "]";
    }
}

