package MINI_PROJETO.ConversorDeDados.Tratador.Factory;

import MINI_PROJETO.ConversorDeDados.APIs.APIDisciplina;
import MINI_PROJETO.ConversorDeDados.APIs.Interface.IApi;
import MINI_PROJETO.ConversorDeDados.Conversor.ConversorJsonDisciplina;
import MINI_PROJETO.ConversorDeDados.Conversor.Interface.IConversorGenerico;
import MINI_PROJETO.ConversorDeDados.Tratador.Factory.Interface.ITratadorJson;
import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonDisciplinas;
import MINI_PROJETO.Model.ClasseDadosModel.Disciplinas;

public class TratadorJsonDisciplinasFactory {
    public static ITratadorJson<Disciplinas> criaTratador(){
        IApi<Disciplinas> apiaux = new APIDisciplina();
        IConversorGenerico<Disciplinas> conversoraux = new ConversorJsonDisciplina();
        return new TratadorJsonDisciplinas(apiaux,conversoraux);
    }
}
