package MINI_PROJETO;


import MINI_PROJETO.Controller.Factory.MatriculaControllerFactory;
import MINI_PROJETO.Controller.Factory.ViewMenuControllerFactory;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Services.*;
import MINI_PROJETO.View.BlibliotecaView;
import MINI_PROJETO.View.Factory.BlibliotecaViewFactory;
import MINI_PROJETO.View.Interface.IView;
import MINI_PROJETO.View.MatriculaView;
import MINI_PROJETO.View.MenuView;

public class Main {
    public static void main(String[] args) throws Exception {

        //FACTORY

        //MenuView viewMenu = new MenuView(ViewMenuControllerFactory.criaViewMenuController());

        //viewMenu.iniciar();

        BlibliotecaView view = new BlibliotecaView();

        //MatriculaView view = new MatriculaView();

        view.iniciar();
        }
}