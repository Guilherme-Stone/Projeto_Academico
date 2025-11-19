package MINI_PROJETO.Model.Factory;

import MINI_PROJETO.ConversorDeDados.Tratador.Factory.TratadorJsonDiscentesFactory;
import MINI_PROJETO.ConversorDeDados.Tratador.Interface.ITratadorJson;
import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonDiscentes;
import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonDisciplinas;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.Services.DiscentesService;
import MINI_PROJETO.Model.Services.Interface.IService;

public class DiscenteServiceFactory {
    public static IService<Discentes> criaDiscenteService() throws Exception {
        ITratadorJson<Discentes> tratadoraux = TratadorJsonDiscentesFactory.criaTratadorJsonDiscente();
        return new DiscentesService(tratadoraux);
    }
}
