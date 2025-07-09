package negocios;

import dados.RepositorioLeito;
import negocios.basicas.Leito;

public class CadastroLeito {
    private RepositorioLeito repoLeito = new RepositorioLeito();

    public void cadastrarLeito(Leito leito) throws Exception {
        if (leito == null || leito.getNumero() == null || leito.getNumero().isEmpty()) {
            throw new Exception("Dados do leito inválidos.");
        }
        
        if (repoLeito.buscarPorNumero(leito.getNumero()) != null) {
            throw new Exception("Leito já cadastrado.");
        }

        repoLeito.adicionarLeito(leito);
    }

    public Leito buscarLeitoPorNumero(String numero) {
        return repoLeito.buscarPorNumero(numero);
    }

}
