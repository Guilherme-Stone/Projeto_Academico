package MINI_PROJETO.Controller;

import MINI_PROJETO.Controller.Factory.Interface.IBlibliotecaController;
import MINI_PROJETO.Controller.Factory.Interface.IMatriculaController;
import MINI_PROJETO.Controller.Factory.Interface.IViewMenuController;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;
import MINI_PROJETO.View.Interface.IView;

public class ViewMenuController implements IViewMenuController {
    public IMatriculaController matriculaController;
    public IBlibliotecaController blibliotecaController;
    public IView<IEntidade> viewMenu;

    public ViewMenuController(IMatriculaController matriculaController,IBlibliotecaController blibliotecaController,IView<IEntidade> viewMenu) {
        this.matriculaController = matriculaController;
        this.blibliotecaController = blibliotecaController;
        this.viewMenu = viewMenu;
    }

    @Override
    public void menuEscolha() throws Exception {

        String opcao = viewMenu.lerDado("Digite uma opção");

        switch(opcao){
            case "1":
                matriculaController.iniciar();
                break;
            case "2":
                blibliotecaController.iniciar();
                break;
        }
    }


    @Override
    public String lerDado(String mensagem) {
        return "";
    }

    public void iniciar() throws Exception {
        menuEscolha();
    }
}
