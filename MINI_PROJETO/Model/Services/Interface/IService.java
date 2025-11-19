package MINI_PROJETO.Model.Services.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;

import java.util.List;

public interface IService<T extends IEntidade> {
    public List<T> listarDados() throws Exception;
    public T consultarDados(String id) throws Exception;
}
