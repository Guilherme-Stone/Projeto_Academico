package MINI_PROJETO.ConversorDeDados.Tratador;

import MINI_PROJETO.ConversorDeDados.APIs.APILivro;
import MINI_PROJETO.ConversorDeDados.APIs.Interface.IApi;
import MINI_PROJETO.ConversorDeDados.Conversor.ConversorJsonLivro;
import MINI_PROJETO.ConversorDeDados.Conversor.Interface.IConversorGenerico;
import MINI_PROJETO.ConversorDeDados.Tratador.Interface.ITratadorJson;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;

import java.util.List;

public class TratadorJsonLivro implements ITratadorJson<Livro> {
    private  IConversorGenerico<Livro> conversoraux;
    private IApi<Livro> apiaux;

    public TratadorJsonLivro(IApi<Livro> apiaux, IConversorGenerico<Livro> conversoraux) {
        this.apiaux = apiaux;
        this.conversoraux = conversoraux;
    }

    @Override
    public List<Livro> trata() throws Exception {

        if(apiaux.getJsonListEntidade().isEmpty() || apiaux.getJsonListEntidade() == null){

            throw new Exception("Json vazio");

        }

        try{

            return conversoraux.conversor(apiaux.getJsonListEntidade());


        }catch (Exception e){

            System.out.println(e.getMessage());

        }

        return null;
    }
}
