package MINI_PROJETO.Controller.Factory;

import MINI_PROJETO.Controller.Interface.IMatriculaController;
import MINI_PROJETO.Controller.MatriculaController;
import MINI_PROJETO.Model.Services.Interface.IMatriculaService;
import MINI_PROJETO.Model.Factory.MatriculaServiceFactory;

public class MatriculaControllerFactory {
    public static IMatriculaController criaController() throws Exception {
        IMatriculaService matriculaService = MatriculaServiceFactory.criaService();
        return new MatriculaController(matriculaService);
    }
}
