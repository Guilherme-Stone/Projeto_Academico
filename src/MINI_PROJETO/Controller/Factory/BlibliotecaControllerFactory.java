package MINI_PROJETO.Controller.Factory;

import MINI_PROJETO.Controller.BlibliotecaController;
import MINI_PROJETO.Controller.Interface.IBlibliotecaController;
import MINI_PROJETO.Model.Factory.BlibliotecaServiceFactory;
import MINI_PROJETO.Model.Services.Interface.IBlibliotecaService;

public class BlibliotecaControllerFactory {
    public static IBlibliotecaController criaController() throws Exception {
        IBlibliotecaService blibliotecaService = BlibliotecaServiceFactory.criaService();
        return new BlibliotecaController(blibliotecaService);
    }
}
