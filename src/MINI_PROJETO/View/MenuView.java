package MINI_PROJETO.View;

import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;
import MINI_PROJETO.View.Factory.BlibliotecaViewFactory;
import MINI_PROJETO.View.Factory.MatriculaViewFactory;
import MINI_PROJETO.View.Interface.IView;
import MINI_PROJETO.View.Interface.IViewMenu;

import java.util.Scanner;

public class MenuView implements IViewMenu {

    private IView<Matricula> matricula;
    private IView<Livro> bliblioteca;


    public MenuView() throws Exception {
        this.bliblioteca = BlibliotecaViewFactory.criaView();
        this.matricula = MatriculaViewFactory.criaView();
    }

    @Override
    public void iniciar() throws Exception {

        String opcao = "";

        while (!opcao.equals("3")) {
            System.out.println("MENU PRINCIPAL");
            System.out.println("======================================");
            menu();
            System.out.println("======================================");
            opcao = lerDado("Digite uma opção: ");

            switch (opcao){
                case "1":
                    matricula.iniciar();
                    break;
                case "2":
                    bliblioteca.iniciar();
                    break;
                case "3":
                    mostrarMensagem("Saindo da aplicação...");
                    break;
                default:
                    mostrarMensagem("Opção não encotrada");
            }
        }
    }

    @Override
    public String lerDado(String mensagem) {
        System.out.println(mensagem);
        Scanner input = new Scanner(System.in);
        return input.nextLine();
    }

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    @Override
    public void menu(){
        mostrarMensagem("1 - Matrícula ");
        mostrarMensagem("2 - Bliblioteca ");
        mostrarMensagem("3 - Sair");
    }
}
