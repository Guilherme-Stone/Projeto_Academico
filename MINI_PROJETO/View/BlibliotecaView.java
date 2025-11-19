package MINI_PROJETO.View;

import MINI_PROJETO.Controller.Factory.Interface.IBlibliotecaController;
import MINI_PROJETO.Controller.Factory.Interface.IControllerGenerico;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.View.Interface.IView;

import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class BlibliotecaView implements IView<Livro> {

    private IBlibliotecaController controller;

    public BlibliotecaView(IBlibliotecaController controller) {
    System.out.println("INICIANDO BLIBLIOTECA");
    }

    @Override
    public void menuPrincipal(){
        System.out.println("Escolha uma opção:");
        System.out.println("1 - Reservar Livro");
        System.out.println("2 - Cancelar Reserva");
        System.out.println("3 - Consultar Livro");
        System.out.println("4 - Listar Livros");
        System.out.println("5 - Sair");
        System.out.println("Opção: ");
    }

    @Override
    public void iniciar() throws Exception {
        if (controller == null) {
            throw new IllegalStateException("Controller não foi configurado!");
        }

        Scanner input = new Scanner(System.in);
        String leitura = "";
        while(!Objects.equals(leitura, "5")) {
            menuPrincipal();
            leitura = input.nextLine();
            controller.menuDeOpcoes(leitura);
        }
    }


    @Override
    public String lerDado(String promp){
        Scanner input = new Scanner(System.in);
        System.out.println(promp);
        return input.nextLine();
    }

    @Override
    public void semOpcao(){
        System.out.println("Opção não encontrada");
    }

    @Override
    public void mostrarMensagem(String promp){
        System.out.println(promp);
    }

    @Override
    public void listarDados(List<Livro> lista){
        if(lista.isEmpty()){
            System.out.println("Nenhum livro disponível");
            return;
        }

        System.out.println("LIVROS DISPONÍVEIS: ");
        System.out.println("---------------------------------");
        for(Livro aux : lista){
            System.out.println(aux.getTitulo());
        }
        System.out.println("---------------------------------");
    }


}
