package negocios.basicas;

public class Leito {

    private String numero;
    private boolean ocupado;
    private Setor setor;

    public Leito(String numero, Setor setor) {
        this.numero = numero;
        this.setor = setor;
        this.ocupado = false; 
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        if (numero != null && !numero.isEmpty()) {
            this.numero = numero;
        }
    }
    
    public boolean isOcupado() {
        return ocupado;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }

    public Setor getSetor() {
        return setor;
    }

    public void setSetor(Setor setor) {
        this.setor = setor;
    }

    @Override
    public String toString() {
        return "Leito " + numero + 
        " | Setor: " + setor.getNome() + 
        " | Ocupado: " + (ocupado ? "Sim" : "Não");
    }
}
