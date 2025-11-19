package MINI_PROJETO.Model.Services;

import MINI_PROJETO.ConversorDeDados.Tratador.Interface.ITratadorJson;
import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonDiscentes;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.Services.Interface.IService;

import java.util.List;

public class DiscentesService implements IService<Discentes>{
    private final List<Discentes> cache;
    private ITratadorJson<Discentes> tratadoraux;

    public DiscentesService(ITratadorJson<Discentes> tratadoraux) throws Exception {
        this.tratadoraux = tratadoraux;
        this.cache = tratadoraux.trata();
    }

    @Override
    public List<Discentes> listarDados() throws Exception {
        return cache;
    }

    @Override
    public Discentes consultarDados(String id) throws Exception {

        for(Discentes discente : cache){
            if(discente.getId().equals(id)){
                return discente;
            }
        }

        throw new Exception("Discente não encontrado");
    }
}


