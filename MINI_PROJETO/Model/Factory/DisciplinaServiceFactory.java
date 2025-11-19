package MINI_PROJETO.Model.Factory;

import MINI_PROJETO.ConversorDeDados.Tratador.Factory.TratadorJsonDisciplinasFactory;
import MINI_PROJETO.ConversorDeDados.Tratador.Interface.ITratadorJson;
import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonDiscentes;
import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonDisciplinas;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Disciplinas;
import MINI_PROJETO.Model.Services.DiscentesService;
import MINI_PROJETO.Model.Services.DisciplinaService;
import MINI_PROJETO.Model.Services.Interface.IService;

public class DisciplinaServiceFactory {
    public static IService<Disciplinas> criaDisciplina() throws Exception {
        ITratadorJson<Disciplinas> tratadoraux = TratadorJsonDisciplinasFactory.criaTratadorJsonDisciplina();
        return new DisciplinaService(tratadoraux);
    }
}
