package negocios.basicas;

import java.time.LocalDateTime;

public class Internacao {
    
    private LocalDateTime dataEntrada;
    private Paciente paciente;
    private Leito leito;
    private Setor setor;

    public Internacao(LocalDateTime dataEntrada, Paciente paciente, Leito leito, Setor setor) {
        this.dataEntrada = dataEntrada;
        this.paciente = paciente;
        this.leito = leito;
        this.setor = setor;
        if (leito != null) {
            leito.setOcupado(true);
        }
    }

    public LocalDateTime getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDateTime dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Leito getLeito() {
        return leito;
    }

    public void setLeito(Leito leito) {
        this.leito = leito;
    }

    public Setor getSetor() {
        return setor;
    }

    public void setSetor(Setor setor) {
        this.setor = setor;
    }

    @Override
    public String toString() {
        return "Internação do paciente " + paciente.getNome() +
               " em " + dataEntrada +
               ", no setor " + setor.getNome() +
               ", leito " + leito.getNumero();
    }
}
