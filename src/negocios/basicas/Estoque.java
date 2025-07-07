package negocios.basicas;

public class Estoque {
    
    private Medicamento medicamento;
    private int quantidade;
    private String localizacao;

    public Estoque(Medicamento medicamento, int quantidade, String localizacao) {
        this.medicamento = medicamento;
        this.quantidade = quantidade;
        this.localizacao = localizacao;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        }
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    @Override
    public String toString() {
        return "Medicamento: " + medicamento.getNome() +
               ", Quantidade: " + quantidade +
               ", Localização: " + localizacao;
    }
}
