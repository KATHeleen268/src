package negocios.basicas;

public class SistemaTriagem {
    
    public Emergencia classificarEmergencia(Paciente paciente, String descricao, Prioridade prioridade) {
        return new Emergencia(paciente, descricao, prioridade);
    }
}
