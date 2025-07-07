package negocios.basicas;

public class Posologia {

    private String frequencia;
    private String dose;
    private String viaAdministracao;

    public Posologia(String frequencia, String dose, String viaAdministracao) {
        this.frequencia = frequencia;
        this.dose = dose;
        this.viaAdministracao = viaAdministracao;
    }

    public String getFrequencia() {
        return frequencia;
    }

    public void setFrequencia(String frequencia) {
        this.frequencia = frequencia;
    }

    public String getDose() {
        return dose;
    }

    public void setDose(String dose) {
        this.dose = dose;
    }

    public String getViaAdministracao() {
        return viaAdministracao;
    }

    public void setViaAdministracao(String viaAdministracao) {
        this.viaAdministracao = viaAdministracao;
    }

    @Override
    public String toString() {
        return "Dose: " + dose + ", Frequência: " + frequencia +
               ", Via de Administração: " + viaAdministracao;
    } 
}
