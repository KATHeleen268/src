package negocios.basicas;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Agenda {
   
    private Medico medico;
    private List<LocalDateTime> horariosDisponiveis = new ArrayList<>();

    public Agenda(Medico medico) {
    this.medico = medico;
    this.horariosDisponiveis = new ArrayList<>();
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public List<LocalDateTime> getHorariosDisponiveis() {
        return horariosDisponiveis;
    }

    public void adicionarHorario(LocalDateTime horario) {
        if (!horariosDisponiveis.contains(horario)) {
            horariosDisponiveis.add(horario);
        }
    }

    public void removerHorario(LocalDateTime horario) {
        horariosDisponiveis.remove(horario);
    }

    @Override
    public String toString() {
        return "Agenda do Dr. " + medico.getNome() + ", Horários disponíveis: " + horariosDisponiveis;
    }
}
