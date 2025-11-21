package MINI_PROJETO.View.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;

import java.util.List;

public interface IView<T extends IEntidade> {
    void listarDados(List<T> lista);
    String lerDado(String mensagem);
    void semOpcao();
    void mostrarMensagem(String mensagem);
    void menu();
    void iniciar() throws Exception;
}
