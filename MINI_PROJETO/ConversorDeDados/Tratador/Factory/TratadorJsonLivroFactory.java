package MINI_PROJETO.ConversorDeDados.Tratador.Factory;

import MINI_PROJETO.ConversorDeDados.APIs.APIDiscente;
import MINI_PROJETO.ConversorDeDados.APIs.APILivro;
import MINI_PROJETO.ConversorDeDados.APIs.Interface.IApi;
import MINI_PROJETO.ConversorDeDados.Conversor.ConversoJsonDiscente;
import MINI_PROJETO.ConversorDeDados.Conversor.ConversorJsonLivro;
import MINI_PROJETO.ConversorDeDados.Conversor.Interface.IConversorGenerico;
import MINI_PROJETO.ConversorDeDados.Tratador.Interface.ITratadorJson;
import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonDiscentes;
import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonLivro;
import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;

public class TratadorJsonLivroFactory {
    public static ITratadorJson<Livro> criaTratadorJsonLivro(){
        IApi<Livro> apiaux = new APILivro();
        IConversorGenerico<Livro> conversoraux = new ConversorJsonLivro();
        return new TratadorJsonLivro(apiaux,conversoraux);
    }
}

