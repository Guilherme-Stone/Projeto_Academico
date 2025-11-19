package MINI_PROJETO.ConversorDeDados.Tratador.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;

import java.util.List;

public interface ITratadorJson<T extends IEntidade>{

    public List<T> trata() throws Exception;

}
