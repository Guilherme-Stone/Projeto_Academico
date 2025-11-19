package MINI_PROJETO.ConversorDeDados.Conversor;

import MINI_PROJETO.ConversorDeDados.Conversor.Interface.IConversorGenerico;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

public class ConversorJsonLivro implements IConversorGenerico<Livro> {

    public ConversorJsonLivro() {}

    @Override
    public List<Livro> conversor(String json) {
        Gson gson = new Gson();

        Type listaBliblioteca = new TypeToken<List<Livro>>() {
        }.getType();

        return gson.fromJson(json, listaBliblioteca);
    }
}
