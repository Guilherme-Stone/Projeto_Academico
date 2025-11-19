package MINI_PROJETO.View.Interface;

import MINI_PROJETO.Controller.Factory.Interface.IBlibliotecaController;
import MINI_PROJETO.Controller.Factory.Interface.IControllerGenerico;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;

import java.util.List;

public interface IView<T extends IEntidade> extends IViewMostra<T>,IViewLer {

    void listarDados(List<T> lista);

    void iniciar() throws Exception;
}
