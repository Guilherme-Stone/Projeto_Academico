package MINI_PROJETO.Controller.Factory.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.View.Interface.IView;

public interface IControllerGenerico {
    void menuDeOpcoes(String opcao) throws Exception;
    void iniciar() throws Exception;
}
