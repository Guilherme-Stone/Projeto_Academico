package MINI_PROJETO.View;

import MINI_PROJETO.Controller.Factory.Interface.IBlibliotecaController;
import MINI_PROJETO.Controller.Factory.Interface.IControllerGenerico;
import MINI_PROJETO.Controller.Factory.Interface.IViewMenuController;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.View.Interface.IView;

import java.util.List;
import java.util.Scanner;

public class MenuView implements IView<IEntidade> {

    public IViewMenuController viewMenuController;

    public MenuView(IViewMenuController viewMenuController){
        this.viewMenuController = viewMenuController;
    }

    @Override
    public void iniciar() throws Exception {

        String opcao = "";

        while(!opcao.equals("3")) {
            lerDado("Digite uma opção: ");
            opcao = lerDado("Escolha uma opção:");
            viewMenuController.iniciar();
        }
    }

    @Override
    public String lerDado(String mensagem) {
        System.out.println(mensagem);
        Scanner input = new Scanner(System.in);
        return input.nextLine();
    }

    @Override
    public void setController(IControllerGenerico controller) {}



    @Override
    public void listarDados(List<IEntidade> lista) {

    }

    @Override
    public void semOpcao() {

    }

    @Override
    public void menuPrincipal() {

    }

    @Override
    public void mostrarMensagem(String mensagem) {

    }

}
