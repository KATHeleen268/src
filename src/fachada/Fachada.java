package fachada;

import negocios.basicas.Consulta;
import negocios.basicas.Exame;
import negocios.basicas.Internacao;
import negocios.basicas.Leito;
import negocios.basicas.Medico;
import negocios.basicas.Paciente;
import negocios.basicas.Receita;

import java.util.ArrayList;
import negocios.CadastroConsulta;
import negocios.CadastroExame;
import negocios.CadastroInternacao;
import negocios.CadastroLeito;
import negocios.CadastroMedico;
import negocios.CadastroPaciente;
import negocios.CadastroReceita;

public class Fachada {


    private CadastroPaciente controlPaciente = new CadastroPaciente();
    private CadastroInternacao controlInternacao = new CadastroInternacao();
    private CadastroLeito controlLeito = new CadastroLeito();
    private CadastroMedico controlMedico = new CadastroMedico();
    private CadastroConsulta controlConsulta = new CadastroConsulta();
    private CadastroReceita controlReceita = new CadastroReceita();
    private CadastroExame controlExame = new CadastroExame();

    //Paciente

    public void cadastrarPaciente(Paciente paciente) throws Exception {
        controlPaciente.cadastrarPaciente(paciente);
    }

    public void listarPacientes() {
        for (Paciente paciente : controlPaciente.listarPacientes()) {
            System.out.println(paciente);
        }
    }

    public Paciente buscarPacientePorNome(String nome) throws Exception{
        return controlPaciente.buscarPorNome(nome);
    }

    //Internação

    public void cadastrarInternacao(Internacao internacao) throws Exception {
        controlInternacao.cadastrarInternacao(internacao);
    }

    //Leito

    public void cadastrarLeito(Leito leito) throws Exception {
        controlLeito.cadastrarLeito(leito);
    }

    public Leito buscarLeitoPorNumero(String numero) {
        return controlLeito.buscarLeitoPorNumero(numero);
    }

    //Medico

    public void cadastrarMedico(Medico medico) throws Exception {
        controlMedico.cadastrarMedico(medico);
    }

    public Medico buscarMedicoPorCRM(String crm) throws Exception {
        return controlMedico.buscarMedicoPorCRM(crm);
    }

    // Consulta

    public void efetuarConsulta(Consulta consulta) throws Exception {
        controlConsulta.cadastrarConsulta(consulta);
    }

    public ArrayList<Consulta> listarConsultas() {
        return controlConsulta.getRepositorio().listarConsultas();
    }

    //Receita
    public void EmitirReceita(Receita receita) throws Exception {
        controlReceita.emitirReceita(receita);
    }

    public ArrayList<Receita> listarReceitas() {
        return controlReceita.getRepositorio().listarReceitas();
    }

    //Exame
    public void EmitirPedidoExame(Exame exame) throws Exception {
        controlExame.emitirPedidoExame(exame);
    }

}



