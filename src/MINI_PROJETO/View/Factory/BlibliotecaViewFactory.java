package MINI_PROJETO.View.Factory;

import MINI_PROJETO.Controller.BlibliotecaController;
import MINI_PROJETO.Controller.Factory.BlibliotecaControllerFactory;
import MINI_PROJETO.Controller.Interface.IBlibliotecaController;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Factory.BlibliotecaServiceFactory;
import MINI_PROJETO.Model.Services.Interface.IBlibliotecaService;
import MINI_PROJETO.View.BlibliotecaView;
import MINI_PROJETO.View.Interface.IView;

public class BlibliotecaViewFactory {
    public static IView<Livro> criaView() throws Exception {
        IBlibliotecaController controller = BlibliotecaControllerFactory.criaController();

        return new BlibliotecaView(controller);
    }
}
