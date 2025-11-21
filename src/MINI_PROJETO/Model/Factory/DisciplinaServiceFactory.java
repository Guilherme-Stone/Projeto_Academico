package MINI_PROJETO.Model.Factory;

import MINI_PROJETO.ConversorDeDados.Tratador.Factory.TratadorJsonDisciplinasFactory;
import MINI_PROJETO.ConversorDeDados.Tratador.Factory.Interface.ITratadorJson;
import MINI_PROJETO.Model.ClasseDadosModel.Disciplinas;
import MINI_PROJETO.Model.Services.DisciplinaService;
import MINI_PROJETO.Model.Services.Interface.IService;

public class DisciplinaServiceFactory {
    public static IService<Disciplinas> criaService() throws Exception {
        ITratadorJson<Disciplinas> tratadoraux = TratadorJsonDisciplinasFactory.criaTratador();
        return new DisciplinaService(tratadoraux);
    }
}
