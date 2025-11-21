package MINI_PROJETO.ConversorDeDados.Tratador;

import MINI_PROJETO.ConversorDeDados.APIs.Interface.IApi;
import MINI_PROJETO.ConversorDeDados.Conversor.Interface.IConversorGenerico;
import MINI_PROJETO.ConversorDeDados.Tratador.Factory.Interface.ITratadorJson;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;

import java.util.List;

public class TratadorJsonDiscentes implements ITratadorJson<Discentes> {
    private IApi<Discentes> apiaux;
    private IConversorGenerico<Discentes> conversoraux;

    public TratadorJsonDiscentes(IApi<Discentes> apiaux,IConversorGenerico<Discentes> conversoraux) {
        this.apiaux = apiaux;
        this.conversoraux = conversoraux;
    }

    @Override
    public List<Discentes> trata() throws Exception {


        if(apiaux.getJsonListEntidade() == null||apiaux.getJsonListEntidade().trim().isEmpty()){

            throw new Exception("Json vazio");
        }

        try{

            return  conversoraux.conversor(apiaux.getJsonListEntidade());


        }catch (Exception e){

            System.out.println(e.getMessage());

        }

        return null;
    }

}

//pq quando nulo não lança o throw?