package ui;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Scanner;
import fachada.Fachada;
import negocios.basicas.*;

public class Sistema {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Fachada fachada = new Fachada();
        
        int opcao = 0;
        while (opcao != 9) {
            System.out.println("\n ----- Menu -----");
            System.out.println("1. Cadastrar Paciente");
            System.out.println("2. Consultar Paciente");
            System.out.println("3. Internar Paciente");
            System.out.println("4. Cadastrar Leito");
            System.out.println("5. Cadastrar Médico");
            System.out.println("6. Efetuar consulta");
            System.out.println("7. Emitir Receita");
            System.out.println("8. Emitir pedido de exame");
            System.out.println("9. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer
            
            switch (opcao) {
                case 1:
                    try {
                        System.out.println("\n----- Cadastro de Paciente -----");

                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();

                        System.out.print("Data de Nascimento (dd/MM/yyyy): ");
                        String dataNascimentoStr = scanner.nextLine();
                        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                        Date dataNascimento = sdf.parse(dataNascimentoStr);

                        System.out.print("Peso (kg): ");
                        double peso = scanner.nextDouble();

                        System.out.print("Altura (cm): ");
                        int altura = scanner.nextInt();
                        scanner.nextLine(); // Limpar o buffer

                        Historico historico = new Historico();
                        Paciente paciente = new Paciente(nome, dataNascimento, peso, altura, historico);
                        fachada.cadastrarPaciente(paciente);
                        System.out.println("Paciente cadastrado com sucesso!"); 
                    } catch (Exception e) {
                        System.out.println("Erro ao cadastrar paciente: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.println("\n----- Consultar Paciente -----");
                        System.out.print("Digite o nome do paciente: ");
                        String nomePaciente = scanner.nextLine();
                        Paciente paciente = fachada.buscarPacientePorNome(nomePaciente);
                        

                        if(paciente != null) 
                        {
                            System.out.println("Paciente encontrado: ");
                            System.out.println("Nome: " + paciente.getNome());
                            System.out.println("Data de Nascimento: " + new SimpleDateFormat("dd/MM/yyyy").format(paciente.getDataNascimento()));
                            System.out.println("Peso: " + paciente.getPeso() + " kg");
                            System.out.println("Altura: " + paciente.getAltura() + " cm");
                        } else {
                            System.out.println("Paciente não encontrado.");
                        }

                    } catch (Exception e) {
                        System.out.println("Erro ao consultar paciente: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.println("\n----- Internar Paciente -----");
                        System.out.print("Digite o nome do paciente: ");
                        String nomeInternacao = scanner.nextLine();
                        Paciente pacienteInternacao = fachada.buscarPacientePorNome(nomeInternacao);

                        if (pacienteInternacao != null) {
                            System.out.print("Número do Leito: ");
                            String numeroLeito = scanner.nextLine();

                            Leito leito = fachada.buscarLeitoPorNumero(numeroLeito);

                            if (leito != null && !leito.isOcupado()) {
                                leito.setOcupado(true);
                            
                            
                                Setor setor = leito.getSetor();
                                LocalDateTime dataEntrada = LocalDateTime.now();

                                Internacao internacao = new Internacao(dataEntrada, pacienteInternacao, leito, setor);
                                fachada.cadastrarInternacao(internacao);
                                System.out.println("Paciente internado com sucesso!");
                                System.out.println(internacao);
                            } else {
                                System.out.println("Leito inválido ou já ocupado.");
                            }
                        } else {
                            System.out.println("Paciente não encontrado.");
                        }
                    } catch (Exception e) {
                        System.out.println("Erro ao internar paciente: " + e.getMessage());
                    } 
                    break;
                case 4:
                    try {
                        System.out.println("\n----- Cadastrar Leito -----");
                        System.out.print("Número do Leito: ");
                        String numeroLeito = scanner.nextLine();

                        System.out.print("Nome do Setor: ");
                        String nomeSetor = scanner.nextLine();

                        System.out.print("Código do Setor: ");
                        String codigoSetor = scanner.nextLine();

                        Setor setor = new Setor(nomeSetor, codigoSetor);
                        Leito leito = new Leito(numeroLeito, setor);
                        fachada.cadastrarLeito(leito);
                        System.out.println("Leito cadastrado com sucesso!");
                        System.out.println(leito);
                    } catch (Exception e) {
                        System.out.println("Erro ao cadastrar leito: " + e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        System.out.println("\n----- Cadastrar Médico -----");
                        System.out.print("Nome do Médico: ");
                        String nomeMedico = scanner.nextLine();

                        System.out.print("Número de Registro: ");
                        String numeroRegistro = scanner.nextLine();

                        System.out.print("CRM: ");
                        String crm = scanner.nextLine();

                        System.out.print("Especialidade: ");
                        String especialidade = scanner.nextLine();

                        Especialidade especialidadeObj = new Especialidade(especialidade, "E01");
                        Medico medico = new Medico(nomeMedico, numeroRegistro, crm, especialidadeObj);
                        fachada.cadastrarMedico(medico);
                        System.out.println("Médico cadastrado com sucesso!");
                        System.out.println(medico);
                    } catch (Exception e) {
                        System.out.println("Erro ao cadastrar médico: " + e.getMessage());
                    }
                    break;
                case 6:
                    try {
                        System.out.println("\n----- Efetuar Consulta -----");
                        System.out.print("Digite o nome do paciente: ");
                        String nomePacienteConsulta = scanner.nextLine();
                        Paciente pacienteConsulta = fachada.buscarPacientePorNome(nomePacienteConsulta);

                        if (pacienteConsulta == null) {
                            System.out.print("Paciente não encontrado.");
                            break;
                        }

                        System.out.print("Digite o CRM do médico: ");
                        String CRM = scanner.nextLine();
                        Medico medicoConsulta = fachada.buscarMedicoPorCRM(CRM);

                        if (medicoConsulta == null) {
                            System.out.println("Médico não encontrado.");
                            break;
                        }

                        System.out.print("Motivo da consulta: ");
                        String motivo = scanner.nextLine();

                        LocalDateTime dataHora = LocalDateTime.now();
                        Consulta consulta = new Consulta();
                    
                        consulta.setPaciente(pacienteConsulta);
                        consulta.setMedicoResponsavel(medicoConsulta);
                        consulta.setMotivoDaConsulta(motivo);
                        consulta.setDataHora(dataHora);

                        fachada.efetuarConsulta(consulta);
                        System.out.println("Consulta efetuada com sucesso!");
                        System.out.println(consulta);
                    } catch (Exception e) {
                        System.out.println("Erro ao efetuar consulta: " + e.getMessage());
                    }
                    break;
                case 7:
                    try {
                        System.out.println("\n----- Emitir Receita -----");
                        System.out.print("Digite o nome do paciente: ");
                        String nomePacienteReceita = scanner.nextLine();
                        Paciente pacienteReceita = fachada.buscarPacientePorNome(nomePacienteReceita);

                        if (pacienteReceita == null) {
                            System.out.println("Paciente não encontrado.");
                            break;
                        }

                        System.out.print("Digite o CRM do médico: ");
                        String crmMedico = scanner.nextLine();
                        Medico medicoReceita = fachada.buscarMedicoPorCRM(crmMedico);

                        if (medicoReceita == null) {
                            System.out.println("Médico não encontrado.");
                            break;
                        }

                        Receita receita = new Receita(pacienteReceita, medicoReceita, new Date());
                        
                        System.out.print("Observações: ");
                        String observacoes = scanner.nextLine();
                        receita.setObservacoes(observacoes);

                        System.out.print("Quantidade de prescrições: ");
                        int numPrescricoes = scanner.nextInt();
                        scanner.nextLine(); // Limpar o buffer

                        for (int i = 0; i < numPrescricoes; i++) {
                            System.out.println("\n--- Prescrição " + (i + 1) + " ---");
                            System.out.print("Nome do Medicamento: ");
                            String nomeMedicamento = scanner.nextLine();

                            System.out.print("Fabricante: ");
                            String fabricante = scanner.nextLine();

                            System.out.print("Data de Validade (dd/MM/yyyy): ");
                            String validadeStr = scanner.nextLine();
                            LocalDate validade = LocalDate.parse(validadeStr, java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                            System.out.print("Posologia (ex: 2x ao dia): ");
                            String posologiaDescricao = scanner.nextLine();

                            System.out.print("Dosagem (ex: 500mg): ");
                            String dosagem = scanner.nextLine();

                            Posologia posologia = new Posologia(posologiaDescricao, dosagem, null);
                            Medicamento medicamento = new Medicamento(nomeMedicamento, fabricante, validade, posologia);
                            
                            Prescricao prescricao = new Prescricao(medicamento, posologiaDescricao, 30, 30);
                            receita.adicionarPrescricao(prescricao);
                        }

                        fachada.EmitirReceita(receita);
                        System.out.println("Receita emitida com sucesso!");
                        System.out.println(receita);
                    }
                    catch (Exception e) {
                        System.out.println("Erro ao emitir receita: " + e.getMessage());
                    }
                    break;
                case 8:
                    try {
                        System.out.println("\n----- Emitir Pedido de Exame -----");
                        System.out.print("Digite o tipo do exame: ");
                        String tipoExame = scanner.nextLine();

                        System.out.print("Data do agendamento (dd/MM/yyyy): ");
                        String dataAgendamentoStr = scanner.nextLine();
                        LocalDate dataAgendamento = LocalDate.parse(dataAgendamentoStr, java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                        System.out.print("Observações: ");
                        String observacoesExame = scanner.nextLine();

                        System.out.print("CRM do médico responsável: ");
                        String crmMedicoExame = scanner.nextLine();
                        Medico medicoExame = fachada.buscarMedicoPorCRM(crmMedicoExame);

                        if (medicoExame == null) {
                            System.out.println("Médico não encontrado.");
                            break;
                        }

                        Exame exame = new Exame();
                        exame.setTipoDoExame(tipoExame);
                        exame.setDataDoAgendamento(dataAgendamento);
                        exame.setObservacoes(observacoesExame);
                        exame.setMedicoResponsavel(medicoExame);

                        fachada.EmitirPedidoExame(exame);
                        System.out.println("Pedido de exame emitido com sucesso!");
                        System.out.println(exame);
                    } catch (Exception e) {
                        System.out.println("Erro ao emitir pedido de exame: " + e.getMessage());
                    }
                    break;
                case 9:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

        scanner.close();
       
    }
}

 /*Historico historico = new Historico();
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
        fila.listarFila();*/