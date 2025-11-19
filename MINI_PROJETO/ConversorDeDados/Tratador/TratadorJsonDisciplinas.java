package MINI_PROJETO.ConversorDeDados.Tratador;

import MINI_PROJETO.ConversorDeDados.APIs.APIDisciplina;
import MINI_PROJETO.ConversorDeDados.APIs.Interface.IApi;
import MINI_PROJETO.ConversorDeDados.Conversor.ConversorJsonDisciplina;
import MINI_PROJETO.ConversorDeDados.Conversor.Interface.IConversorGenerico;
import MINI_PROJETO.ConversorDeDados.Tratador.Interface.ITratadorJson;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Disciplinas;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;

import java.util.List;

public class TratadorJsonDisciplinas implements ITratadorJson<Disciplinas> {
    private IApi<Disciplinas> apiaux;
    private IConversorGenerico<Disciplinas> conversoraux;

    public TratadorJsonDisciplinas(IApi<Disciplinas> apiaux,IConversorGenerico<Disciplinas> conversoraux) {
        this.apiaux = apiaux;
        this.conversoraux = conversoraux;
    }

    @Override
    public List<Disciplinas> trata() throws Exception {

        if(apiaux.getJsonListEntidade().isEmpty() || apiaux.getJsonListEntidade() == null){
            throw new Exception("Json vazio");
        }

        try{

            return conversoraux.conversor(apiaux.getJsonListEntidade());


        }catch (Exception e){

            System.out.println(e.getMessage());

        }

        return null;
    }
}
