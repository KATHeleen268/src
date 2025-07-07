package negocios.basicas;

public class Especialidade {

   private String codigo;
   private String nome;

   public Especialidade(String codigo, String nome) {
    this.codigo = codigo;
    this.nome = nome;
    }
   
   public String getCodigo() {
        return codigo;
   }

   public void setCodigo(String codigo) {
        if (codigo != null && !codigo.isEmpty()) {
            this.codigo = codigo;
        }
   }

   public String getNome(){
        return nome;
   }

   public void setNome(String nome) {
        if(nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
   }
    
   @Override
   public String toString() {
    return "Especialide: " + nome + "(Código: " + codigo + ")";
   }
}
