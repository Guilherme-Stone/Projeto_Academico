package MINI_PROJETO.Model.Services;

import MINI_PROJETO.ConversorDeDados.Tratador.Factory.Interface.ITratadorJson;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Services.Interface.IService;

import java.util.List;

public class LivroService implements IService<Livro> {
    //private final List<Livro> cache;
    private ITratadorJson<Livro> tratadoraux;

    public LivroService(ITratadorJson<Livro> tratadoraux) throws Exception {
        this.tratadoraux = tratadoraux;
        //this.cache = tratadoraux.trata();
    }

    @Override
    public List<Livro> listarDados() throws Exception {
        return tratadoraux.trata();
    }

    @Override
    public Livro consultarDados(String id) throws Exception {
        for (Livro livro : tratadoraux.trata()) {
            if (livro.getId().equals(id)) {
                return livro;
            }
        }

        throw new Exception("Livro não encontrado");

    }
}
