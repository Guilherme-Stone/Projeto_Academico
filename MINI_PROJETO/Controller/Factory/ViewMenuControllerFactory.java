package MINI_PROJETO.Controller.Factory;

import MINI_PROJETO.Controller.BlibliotecaController;
import MINI_PROJETO.Controller.Factory.Interface.IBlibliotecaController;
import MINI_PROJETO.Controller.Factory.Interface.IMatriculaController;
import MINI_PROJETO.Controller.Factory.Interface.IViewMenuController;
import MINI_PROJETO.Controller.MatriculaController;
import MINI_PROJETO.Controller.ViewMenuController;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Factory.BlibliotecaServiceFactory;
import MINI_PROJETO.Model.Factory.Interface.IBlibliotecaService;
import MINI_PROJETO.View.Factory.BlibliotecaViewFactory;
import MINI_PROJETO.View.Factory.MenuViewFactory;
import MINI_PROJETO.View.Interface.IView;

public class ViewMenuControllerFactory {
    public static IViewMenuController criaViewMenuController() throws Exception {
        IView<Livro> view = BlibliotecaViewFactory.criarBliobliotecaView();
        IBlibliotecaController controller = BlibliotecaControllerFactory.criarBliobliotecaController(view);
        IMatriculaController controller1 = MatriculaControllerFactory.criarBliobliotecaController();
        IView<IEntidade> menuView = MenuViewFactory.criaMenuView();
        return new ViewMenuController(controller1,controller,menuView);
    }
}
