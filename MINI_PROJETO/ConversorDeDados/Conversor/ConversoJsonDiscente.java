package MINI_PROJETO.ConversorDeDados.Conversor;

import MINI_PROJETO.ConversorDeDados.Conversor.Interface.IConversorGenerico;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class ConversoJsonDiscente implements IConversorGenerico<Discentes> {

    public ConversoJsonDiscente(){}

    @Override
    public List<Discentes> conversor(String json) {
        Gson gson = new Gson();

        Type listaType = new TypeToken<List<Discentes>>() {}.getType();


        return gson.fromJson(json, listaType);

    }
}
