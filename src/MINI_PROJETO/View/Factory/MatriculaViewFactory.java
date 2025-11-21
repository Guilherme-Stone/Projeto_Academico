package MINI_PROJETO.View.Factory;

import MINI_PROJETO.Controller.Factory.MatriculaControllerFactory;
import MINI_PROJETO.Controller.Interface.IMatriculaController;
import MINI_PROJETO.Controller.MatriculaController;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;
import MINI_PROJETO.Model.Factory.MatriculaServiceFactory;
import MINI_PROJETO.Model.Services.Interface.IMatriculaService;
import MINI_PROJETO.View.Interface.IView;
import MINI_PROJETO.View.MatriculaView;

public class MatriculaViewFactory {
    public static IView<Matricula> criaView() throws Exception {
        IMatriculaController controller = MatriculaControllerFactory.criaController();
        return new MatriculaView(controller);
    }
}
