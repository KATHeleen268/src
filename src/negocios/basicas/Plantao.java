package negocios.basicas;

import java.time.LocalDateTime;

public class Plantao {
   
    private LocalDateTime dataHoraEntrada;
    private LocalDateTime dataHoraSaida;
    private Medico medico;

    public Plantao(Medico medico, LocalDateTime dataHoraEntrada, LocalDateTime dataHoraSaida) {
        this.medico = medico;
        this.dataHoraEntrada = dataHoraEntrada;
        this.dataHoraSaida = dataHoraSaida;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public LocalDateTime getDataHoraEntrada() {
        return dataHoraEntrada;
    }

    public void setInicio(LocalDateTime dataHoraEntrada) {
        this.dataHoraEntrada = dataHoraEntrada;
    }

    public LocalDateTime getDataHoraSaida() {
        return dataHoraSaida;
    }

    public void setFim(LocalDateTime dataHoraSaida) {
        this.dataHoraSaida = dataHoraSaida;
    }

    public boolean isDuracaoValida() {
        return dataHoraEntrada != null && dataHoraSaida != null && dataHoraSaida.isAfter(dataHoraEntrada);
    }

    @Override
    public String toString() {
        return "Plantão do Dr. " + medico.getNome() +
               " de " + dataHoraEntrada + " até " + dataHoraSaida +
               (isDuracaoValida() ? "" : " [Duração inválida]");
    }
}
