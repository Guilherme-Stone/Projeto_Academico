package MINI_PROJETO.View.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;

import java.util.List;

public interface IViewMostra<T extends IEntidade> {
     void listarDados(List<T> lista);
     void semOpcao();
     void menuPrincipal();
     void mostrarMensagem(String mensagem);
}
