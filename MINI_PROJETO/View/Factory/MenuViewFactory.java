package MINI_PROJETO.View.Factory;

import MINI_PROJETO.Controller.Factory.Interface.IViewMenuController;
import MINI_PROJETO.Controller.Factory.ViewMenuControllerFactory;
import MINI_PROJETO.Controller.ViewMenuController;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.View.Interface.IView;
import MINI_PROJETO.View.MenuView;

public class MenuViewFactory {
    public static IView<IEntidade> criaMenuView() throws Exception {
        IViewMenuController viewMenuController = ViewMenuControllerFactory.criaViewMenuController();
        return new MenuView(viewMenuController);
    }
}
