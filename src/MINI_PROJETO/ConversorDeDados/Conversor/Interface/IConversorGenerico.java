package MINI_PROJETO.ConversorDeDados.Conversor.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;

import java.util.List;

public interface IConversorGenerico<T extends IEntidade> {
    public List<T> conversor(String json);
}
//PADRÃO ADAPTER serve como uma conversão de json para a entidade desejada