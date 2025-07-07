package negocios.basicas;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Consulta {
    
    private LocalDateTime dataHora;
    private Medico medicoResponsavel;
    private Paciente paciente;
    private String motivoDaConsulta;
    private Receita receita;
    private List<Exame> examesSolicitados = new ArrayList<>();


    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public Medico getMedicoResponsavel() {
        return medicoResponsavel;
    }

    public void setMedicoResponsavel(Medico medicoResponsavel) {
        this.medicoResponsavel = medicoResponsavel;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public String getMotivoDaConsulta() {
        return motivoDaConsulta;
    }

    public void setMotivoDaConsulta(String motivoDaConsulta) {
        this.motivoDaConsulta = motivoDaConsulta;
    }

    public Receita getReceita() {
        return receita;
    }

    public void setReceita(Receita receita) {
        this.receita = receita;
    }
    
    public List<Exame> getExameSolicitados() {
        return examesSolicitados;
    }

    public void adicionarExame(Exame exame) {
        examesSolicitados.add(exame);
    }

    public void listarExames() {
        if (examesSolicitados.isEmpty()) {
            System.out.println("Nenhum exame foi solicitado.");
        } else {
            System.out.println("Exames solicitados:");
            for (Exame exame : examesSolicitados) {
                System.out.println(exame); 
            }
        }
    }
}
