package MINI_PROJETO.View.Factory;

import MINI_PROJETO.Controller.BlibliotecaController;
import MINI_PROJETO.Controller.Factory.BlibliotecaControllerFactory;
import MINI_PROJETO.Controller.Factory.Interface.IBlibliotecaController;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Factory.BlibliotecaServiceFactory;
import MINI_PROJETO.Model.Factory.Interface.IBlibliotecaService;
import MINI_PROJETO.Model.Services.BlibliotecaService;
import MINI_PROJETO.View.BlibliotecaView;
import MINI_PROJETO.View.Interface.IView;

public class BlibliotecaViewFactory {
    public static IView<Livro> criarBliobliotecaView(IView<Livro> view) throws Exception {
        IBlibliotecaService service = BlibliotecaServiceFactory.criaBlibliotecaService();
        IBlibliotecaController controller = new BlibliotecaController(service,view);

        return new BlibliotecaView(controller);
    }
}
