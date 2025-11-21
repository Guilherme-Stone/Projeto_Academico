package MINI_PROJETO.Model.Services;

import MINI_PROJETO.ConversorDeDados.Tratador.Factory.Interface.ITratadorJson;
import MINI_PROJETO.Model.ClasseDadosModel.Disciplinas;
import MINI_PROJETO.Model.Services.Interface.IService;
import java.util.List;

public class DisciplinaService implements IService<Disciplinas>{
    //private final List<Disciplinas> cache;
    ITratadorJson<Disciplinas> tratadoraux;

    public DisciplinaService( ITratadorJson<Disciplinas> tratadoraux) throws Exception {
        this.tratadoraux = tratadoraux;
        //this.cache = tratadoraux.trata();
    }

    @Override
    public List<Disciplinas> listarDados() throws Exception {
        return tratadoraux.trata();
    }

    @Override
    public Disciplinas consultarDados(String id) throws Exception {

        for(Disciplinas disciplina : tratadoraux.trata()){
            if(disciplina.getId().equals(id)){
                return disciplina;
            }
        }

        throw new Exception("Disciplina não encontrada");
    }
}


