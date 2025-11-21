package MINI_PROJETO.Model.Factory;

import MINI_PROJETO.ConversorDeDados.Tratador.Factory.TratadorJsonDiscentesFactory;
import MINI_PROJETO.ConversorDeDados.Tratador.Factory.Interface.ITratadorJson;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.Services.DiscentesService;
import MINI_PROJETO.Model.Services.Interface.IService;

public class DiscenteServiceFactory {
    public static IService<Discentes> criaService() throws Exception {
        ITratadorJson<Discentes> tratadoraux = TratadorJsonDiscentesFactory.criaTratador();
        return new DiscentesService(tratadoraux);
    }
}
