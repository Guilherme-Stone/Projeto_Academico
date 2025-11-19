package MINI_PROJETO.ConversorDeDados.Tratador.Factory;

import MINI_PROJETO.ConversorDeDados.APIs.APIDiscente;
import MINI_PROJETO.ConversorDeDados.APIs.Interface.IApi;
import MINI_PROJETO.ConversorDeDados.Conversor.ConversoJsonDiscente;
import MINI_PROJETO.ConversorDeDados.Conversor.ConversorJsonDisciplina;
import MINI_PROJETO.ConversorDeDados.Conversor.Interface.IConversorGenerico;
import MINI_PROJETO.ConversorDeDados.Tratador.Interface.ITratadorJson;
import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonDiscentes;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;

public class TratadorJsonDiscentesFactory {

    public static ITratadorJson<Discentes> criaTratadorJsonDiscente(){
        IApi<Discentes> apiaux = new APIDiscente();
        IConversorGenerico<Discentes> conversoraux = new ConversoJsonDiscente();
        return new TratadorJsonDiscentes(apiaux,conversoraux);
    }
}
