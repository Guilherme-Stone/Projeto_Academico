package MINI_PROJETO.ConversorDeDados.APIs.Interface;

import MINI_PROJETO.ConversorDeDados.Tratador.TratadorJsonDiscentes;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;

public interface IApi<T extends IEntidade> {
    public String getJsonListEntidade();
}

