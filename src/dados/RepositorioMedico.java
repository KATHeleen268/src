package dados;

import java.util.ArrayList;
import negocios.basicas.Medico;

public class RepositorioMedico {
    private ArrayList<Medico> medicos = new ArrayList<>();

    public void adicionarMedico(Medico medico) {
        medicos.add(medico);
    }

    public Medico buscaporCrMedico(String CRM) {
        for (Medico medico : medicos) {
            if (medico.getCRM().equalsIgnoreCase(CRM)) {
                return medico;
            }
        }
        return null;
    }

    public ArrayList<Medico> listarMedicos() {
        return medicos;
    }
    
}
