package ui;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import negocios.basicas.*;

public class Sistema {

	public static void main(String[] args) {
		
        Historico historico = new Historico();
		 Paciente paciente = new Paciente("Daliton", new Date(), 95, 188, historico);

        Especialidade especialidade = new Especialidade("Cardiologia", "C01");
        Medico medico = new Medico("Dra. Amanda", "M123", "CRM12345", especialidade);
        medico.setContato("119999999");

        Posologia posologia = new Posologia("2x ao dia", "500mg", null);
        Medicamento medicamento = new Medicamento("Losartana", "Medley", LocalDate.now(), posologia);
        Prescricao prescricao = new Prescricao(medicamento, "1x ao dia", 30, 30);

        Receita receita = new Receita(paciente, medico, new Date());
        receita.adicionarPrescricao(prescricao);

        System.out.println("--- RECEITA ---");
        System.out.println(receita);

        Agenda agenda = new Agenda(medico);
        agenda.setMedico(medico);
        agenda.adicionarHorario(LocalDateTime.of(2025, 6, 10, 10, 0));
        agenda.adicionarHorario(LocalDateTime.of(2025, 6, 10, 14, 0));

        Plantao plantao = new Plantao(medico, LocalDateTime.of(2025, 6, 7, 8, 0),
                LocalDateTime.of(2025, 6, 7, 20, 0));

        System.out.println("\n--- AGENDA ---");
        System.out.println(agenda);

        System.out.println("\n--- PLANTÃO ---");
        System.out.println(plantao);

        Setor setor = new Setor("UTI", "S01");
        Leito leito = new Leito("L01", setor);
        Internacao internacao = new Internacao(LocalDateTime.now(), paciente, leito, setor);

        System.out.println("\n--- INTERNAÇÃO ---");
        System.out.println(internacao);

        Alta alta = new Alta(LocalDateTime.now(), "Paciente estabilizado.", paciente);
        System.out.println("\n--- ALTA ---");
        System.out.println(alta);

        

        Estoque estoque = new Estoque(medicamento, 100, "Farmácia Central");
        Farmacia farmacia = new Farmacia("Farmácia Central");
        farmacia.adicionarEstoque(estoque);

        System.out.println("\n--- FARMÁCIA ---");
        System.out.println(farmacia);

        SistemaTriagem sistemaTriagem = new SistemaTriagem();
        Emergencia emergencia = new Emergencia(paciente, "Dor no peito", Prioridade.ALTA);

        FilaAtendimento fila = new FilaAtendimento();
        fila.adicionarEmergencia(emergencia);

        System.out.println("\n--- FILA DE EMERGÊNCIA ---");
        fila.listarFila();
    }
}
