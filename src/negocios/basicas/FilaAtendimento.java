package negocios.basicas;

import java.util.Comparator;
import java.util.PriorityQueue;

public class FilaAtendimento {
    
    private PriorityQueue<Emergencia> fila;

    public FilaAtendimento() {
        fila = new PriorityQueue<>(Comparator.comparing(Emergencia::getPrioridade).reversed());
    }

    public void adicionarEmergencia(Emergencia emergencia) {
        fila.offer(emergencia);
    }

    public Emergencia chamarProximo() {
        return fila.poll();
    }

    public boolean isVazia() {
        return fila.isEmpty();
    }

    public void listarFila() {
        if (fila.isEmpty()) {
            System.out.println("Fila de atendimento vazia.");
        } else {
            System.out.println("Fila de atendimento:");
            for (Emergencia e : fila) {
                System.out.println(e);
            }
        }
    }

}
