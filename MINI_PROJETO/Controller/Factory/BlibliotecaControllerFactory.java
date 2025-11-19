package MINI_PROJETO.Controller.Factory;

import MINI_PROJETO.Controller.BlibliotecaController;
import MINI_PROJETO.Controller.Factory.Interface.IBlibliotecaController;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Factory.BlibliotecaServiceFactory;
import MINI_PROJETO.Model.Factory.Interface.IBlibliotecaService;
import MINI_PROJETO.View.Interface.IView;

public class BlibliotecaControllerFactory {
    public static IBlibliotecaController criarBliobliotecaController(IView<Livro> blibliotecaView) throws Exception {
        IBlibliotecaService blibliotecaService = BlibliotecaServiceFactory .criaBlibliotecaService();
        return new BlibliotecaController(blibliotecaService,blibliotecaView);
    }
}
