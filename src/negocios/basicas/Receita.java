package negocios.basicas;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Receita {
    
    private Paciente paciente;
    private Date dataDaPrescricao;
    private Medico medicoResponsavel;
    private String observacoes;
    private List<Prescricao> prescricoes = new ArrayList<>();

    public Receita(Paciente paciente, Medico medicoResponsavel, Date dataDaPrescricao) {
        this.paciente = paciente;
        this.medicoResponsavel = medicoResponsavel;
        this.dataDaPrescricao = dataDaPrescricao;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Date getDataDaPrescricao() {
    return dataDaPrescricao;
    }

    public void setDataDaPrescricao(Date dataDaPrescricao) {
        if (dataDaPrescricao != null) {
            this.dataDaPrescricao = dataDaPrescricao;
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

    public List<Prescricao> getPrescricoes() {
        return prescricoes;
    }

    public void adicionarPrescricao(Prescricao prescricao) {
        if (prescricao != null) {
            prescricoes.add(prescricao);
        }
    }

    public void listarPrescricoes() {
        if (prescricoes.isEmpty()) {
            System.out.println("Nenhuma prescrição adicionada.");
        } else {
            System.out.println("Prescrições:");
            for (Prescricao p : prescricoes) {
                System.out.println(p);
            }
        }

    }

    @Override
    public String toString() {
    return "Receita do paciente " + paciente.getNome();
    }


}
