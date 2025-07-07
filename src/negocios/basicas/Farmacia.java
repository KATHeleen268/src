package negocios.basicas;

import java.util.ArrayList;
import java.util.List;

public class Farmacia {
    
    private String local;
    private List<Estoque> estoques = new ArrayList<>();

    public Farmacia(String local) {
        this.local = local;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public List<Estoque> getEstoques() {
        return estoques;
    }

    public void adicionarEstoque(Estoque estoque) {
        if (estoque != null) {
            estoques.add(estoque);
        }
    }

    public void listarEstoques() {
        if (estoques.isEmpty()) {
            System.out.println("Nenhum medicamento no estoque.");
        } else {
            System.out.println("Estoque da Farmácia - " + local + ":");
            for (Estoque e : estoques) {
                System.out.println(e);
            }
        }
    }

    @Override
public String toString() {
    StringBuilder sb = new StringBuilder("Farmácia localizada em: " + local + "\n");
    
    if (estoques.isEmpty()) {
        sb.append("Nenhum medicamento no estoque.");
    } else {
        sb.append("Medicamentos em estoque:\n");
        for (Estoque e : estoques) {
            sb.append(" - ").append(e).append("\n");
        }
    }
    
    return sb.toString();
    }
}
