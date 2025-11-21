package MINI_PROJETO.ConversorDeDados.Conversor;

import MINI_PROJETO.ConversorDeDados.Conversor.Interface.IConversorGenerico;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Disciplinas;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class ConversorJsonDisciplina implements IConversorGenerico<Disciplinas> {

    public ConversorJsonDisciplina() {}

    @Override
    public List<Disciplinas> conversor(String json) {
        Gson gson = new Gson();

        Type listaDisciplina = new TypeToken<List<Disciplinas>>() {}.getType();

        return gson.fromJson(json, listaDisciplina);
    }
}
