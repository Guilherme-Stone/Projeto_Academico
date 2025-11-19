package MINI_PROJETO.Model.Factory;

import MINI_PROJETO.ConversorDeDados.Tratador.Factory.TratadorJsonLivroFactory;
import MINI_PROJETO.ConversorDeDados.Tratador.Interface.ITratadorJson;
import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonLivro;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Services.Interface.IService;
import MINI_PROJETO.Model.Services.LivroService;

public class LivroServiceFactory {

    public static IService<Livro> criaLivroService() throws Exception {
        ITratadorJson<Livro> tratadoraux = TratadorJsonLivroFactory.criaTratadorJsonLivro();
        return new LivroService(tratadoraux);
    }
}
