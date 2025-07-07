package negocios.basicas;
import java.util.Calendar;
import java.util.Date;

public class Paciente {//Classe Paciente, Tipo de dado Paciente

	private String nome;
	private Date dataNascimento;
	private double peso;
	private int altura;
	private Historico historico;

	public Paciente(String nome, Date dataNascimento, double peso, int altura, Historico historico) {
    this.nome = nome;
    this.dataNascimento = dataNascimento;
    this.peso = peso;
    this.altura = altura;
    this.historico = historico;
	}
		
    public String getNome() {
		return this.nome;
	}
	
	public void setNome (String nome) {
		//escopo do método setNome
		//dentro desse escopo eu tenho:
		//nome, atributo da classe
		//nome, parâmetro do método
		if (nome != null && !nome.isEmpty()) {
			this.nome = nome;
		}
	}
		
	
	public Date getDataNascimento() {
		return this.dataNascimento;
	}

	public void setDataNascimento(Date dataNascimento) {
		if (dataNascimento!= null) {
			this.dataNascimento = dataNascimento;
		}
	}

	public double getPeso() {
		return this.peso;
	}

	public void setPeso(double peso) {
		if (peso > 0) {
			this.peso = peso;
		}
	}

	public int getAltura() {
		return altura;
	}

	public void setAltura(int altura) {
		if (altura > 0) {
			this.altura = altura;
		}
	}

	
	
	public Historico getHistorico() {
		return historico;
	}

	public void setHistorico(Historico historico) {
		this.historico = historico;
	}

	public int calcularIdade (Date dataAtual) {
		
		//Calcular idade, substraindo data de dataNascimento
		if (this.dataNascimento == null || dataAtual == null) {
        return 0;
    }

    Calendar nascimento = Calendar.getInstance();
    nascimento.setTime(this.dataNascimento);

    Calendar atual = Calendar.getInstance();
    atual.setTime(dataAtual);

    int idade = atual.get(Calendar.YEAR) - nascimento.get(Calendar.YEAR);

    if (atual.get(Calendar.MONTH) < nascimento.get(Calendar.MONTH) ||
       (atual.get(Calendar.MONTH) == nascimento.get(Calendar.MONTH) &&
        atual.get(Calendar.DAY_OF_MONTH) < nascimento.get(Calendar.DAY_OF_MONTH))) {
        idade--;
    }
		
		return idade;
	}
}


