package MINI_PROJETO;


import MINI_PROJETO.Controller.Interface.IBlibliotecaController;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Factory.BlibliotecaServiceFactory;
import MINI_PROJETO.Model.Services.Interface.IBlibliotecaService;
import MINI_PROJETO.View.Interface.IViewMenu;
import MINI_PROJETO.View.MenuView;

public class Main {
    public static void main(String[] args) throws Exception {


        IViewMenu viewMenu = new MenuView();

        viewMenu.iniciar();

//        IBlibliotecaService service = BlibliotecaServiceFactory.criaService();
//
//        for(Livro livro: service.livrosDisponiveis() ){
//            System.out.println(livro.getTitulo());
//        }



    }
}