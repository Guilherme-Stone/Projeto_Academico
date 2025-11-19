package MINI_PROJETO.View;

import MINI_PROJETO.Controller.Factory.Interface.IBlibliotecaController;
import MINI_PROJETO.Controller.Factory.Interface.IControllerGenerico;
import MINI_PROJETO.Controller.Factory.Interface.IMatriculaController;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;
import MINI_PROJETO.View.Interface.IView;

import java.util.List;
import java.util.Scanner;

public class MatriculaView implements IView<Matricula> {

    public IMatriculaController controller;

    public MatriculaView(){
        System.out.println("INICIANDO MATRICULA");
    }

    @Override
    public void menuPrincipal() {
        System.out.println("Escolha uma opção: ");
        System.out.println("1- Fazer matrícula");
        System.out.println("2- Adicionar Disciplina");
        System.out.println("3- Remover Disciplina");
        System.out.println("4- Consultar matrícula");
        System.out.println("5- Listar Matrículas");
        System.out.println("Opção: ");
    }

    @Override
    public void mostrarMensagem(String mensagem){
        System.out.println(mensagem);
    }

    @Override
    public String lerDado(String mensagem){
        Scanner sc = new Scanner(System.in);
        System.out.println(mensagem);
        return sc.nextLine();
    }

    @Override
    public void semOpcao(){
        System.out.println("Opção não encontrada!5r55r5");
    }



    @Override
    public void listarDados(List<Matricula> lista){
        if(lista.isEmpty()){
            System.out.println("Nenhum livro disponível");
            return;
        }

        System.out.println("MATRÍCULAS REGISTRADAS: ");
        System.out.println("---------------------------------");
        for(Matricula aux : lista){
            System.out.println(aux.getId());
        }
        System.out.println("---------------------------------");
    }


    @Override
    public void iniciar(){
        Scanner sc = new Scanner(System.in);
        menuPrincipal();
        String op = sc.nextLine();

    }

}

