package negocios.basicas;

import java.time.LocalDateTime;

public class Alta {
    private LocalDateTime dataSaida;
    private String observacoes;
    private Paciente paciente;

    public Alta(LocalDateTime dataSaida, String observacoes, Paciente paciente) {
        this.dataSaida = dataSaida;
        this.observacoes = observacoes;
        this.paciente = paciente;
    }

    public LocalDateTime getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDateTime dataSaida) {
        this.dataSaida = dataSaida;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    @Override
    public String toString() {
        return "Alta do paciente " + paciente.getNome() + " em " + dataSaida + ". Observações: " + observacoes;
    }
}
