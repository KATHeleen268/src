package dados;

import java.util.ArrayList;
import negocios.basicas.Consulta;

public class RepositorioConsulta {
    private ArrayList<Consulta> consultas = new ArrayList<>();

    public void adicionarConsulta(Consulta consulta) {
        consultas.add(consulta);
    }

    public ArrayList<Consulta> listarConsultas() {
        return consultas;
    }
}
