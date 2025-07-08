package ui;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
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
                            System.out.print("Código do Setor: ");
                            String codigoSetor = scanner.nextLine();
                            System.out.print("Código do Leito: ");
                            String codigoLeito = scanner.nextLine();

                            Setor setor = new Setor("Setor Exemplo", codigoSetor);
                            Leito leito = new Leito(codigoLeito, setor);
                            Internacao internacao = new Internacao(LocalDate.now(), pacienteInternacao, leito, setor);
                            
                            fachada.cadastrarInternacao(internacao);
                            System.out.println("Paciente internado com sucesso!");
                        } else {
                            System.out.println("Paciente não encontrado.");
                        }
                    } catch (Exception e) {
                        System.out.println("Erro ao internar paciente: " + e.getMessage());
                    } 
                    break;
                case 4:
                    fachada.CadastrarLeito(scanner);
                    break;
                case 5:
                    fachada.CadastrarMedico(scanner);
                    break;
                case 6:
                    fachada.EfetuarConsulta(scanner);
                    break;
                case 7:
                    fachada.EmitirReceita(scanner);
                    break;
                case 8:
                    fachada.EmitirPedidoExame(scanner);
                    break;
                case 9:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
       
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