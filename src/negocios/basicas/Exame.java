package negocios.basicas;

import java.time.LocalDate;

public class Exame {
    
    private String tipoDoExame;
    private LocalDate dataDoAgendamento;
    private String resultado;
    private Medico medicoResponsavel;
    private String observacoes;

    public String getTipoDoExame() {
       return tipoDoExame; 
    }

    public void setTipoDoExame(String tipoDoExame) {
        this.tipoDoExame = tipoDoExame;
    }

    public LocalDate getDataDoAgendamento() {
        return dataDoAgendamento;
    }

    public void setDataDoAgendamento(LocalDate dataDoAgendamento) {
        this.dataDoAgendamento = dataDoAgendamento;
    }

    public String getResultado() {
        return resultado;
    }

    public void registrarResultado(String resultado) {
        if (resultado != null && !resultado.trim().isEmpty()) {
        this.resultado = resultado;
        } else {
            System.out.println("Resultado inválido: o resultado do exame não pode ser vazio ou nulo.");
        }
    }

    public Medico getMedicoResponsavel() {
        return medicoResponsavel;
    }

    public void setMedicoResponsavel(Medico medicoResponsavel) {
        this.medicoResponsavel = medicoResponsavel;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

     public String toString() {
        return "Exame: " + tipoDoExame + 
               ", Agendado para: " + dataDoAgendamento + 
               ", Resultado: " + (resultado != null ? resultado : "Pendente");
    }
}
