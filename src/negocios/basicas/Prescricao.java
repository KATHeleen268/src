package negocios.basicas;

public class Prescricao {

    private Medicamento medicamento;
    private String posologia;
    private int quantidade;
    private int duracaoDias;

    public Prescricao(Medicamento medicamento, String posologia, int quantidade, int duracaoDias) {
    setMedicamento(medicamento);
    setPosologia(posologia);
    setQuantidade(quantidade);
    setDuracaoDias(duracaoDias);
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }

    public String getPosologia() {
        return posologia;
    }

    public void setPosologia(String posologia) {
        this.posologia = posologia;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade > 0) {
            this.quantidade = quantidade;
        } else {
            System.out.println("Quantidade deve ser maior que zero.");
        }
        
    }

    public int getDuracaoDias() {
        return duracaoDias;
    }

    public void setDuracaoDias(int duracaoDias) {
        if (duracaoDias > 0) {
            this.duracaoDias = duracaoDias;
        } else {
            System.out.println("Duracao de dias deve ser maior do que zero.");
        }
    }

    @Override
    public String toString() {
    return "Medicamento: " + (medicamento != null ? medicamento.getNome() : "Desconhecido") +
           ", Posologia: " + posologia +
           ", Quantidade: " + quantidade +
           ", Duração (dias): " + duracaoDias;
    }

}
