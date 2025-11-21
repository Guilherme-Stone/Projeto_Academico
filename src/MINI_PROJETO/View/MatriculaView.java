package MINI_PROJETO.View;

import MINI_PROJETO.Controller.Interface.IMatriculaController;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;
import MINI_PROJETO.View.Interface.IView;

import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class MatriculaView implements IView<Matricula>{

    public IMatriculaController controller;

    public MatriculaView(IMatriculaController controller){
        this.controller = controller;
    }

    @Override
    public void menu() {
        System.out.println("MENU MATŔICULA");
        System.out.println("---------------------------------");
        System.out.println("Escolha uma opção: ");
        System.out.println("1 - Fazer matrícula");
        System.out.println("2 - Adicionar Disciplina");
        System.out.println("3 - Remover Disciplina");
        System.out.println("4 - Consultar matrícula");
        System.out.println("5 - Listar Matrículas");
        System.out.println("6 - Sair");
        System.out.println("---------------------------------");
    }

    @Override
    public void mostrarMensagem(String mensagem){
        System.out.println(mensagem);
    }


    public String lerDado(String mensagem){
        Scanner sc = new Scanner(System.in);
        System.out.println(mensagem);
        return sc.nextLine();
    }

    @Override
    public void semOpcao(){
        System.out.println("Opção não encontrada!");
    }



    @Override
    public void listarDados(List<Matricula> lista){
        if(lista.isEmpty()){
            throw new RuntimeException("Nenhuma matrícula foi encontrada!");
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
        String op = "";

        while(!Objects.equals(op, "6")){

            System.out.println("\n");
            menu();
            op = lerDado("Escolha uma das opções");

            switch (op){
                case "4":
                    trataConsultarMatricula();
                    break;
                case "1":
                    trataFazerMatricula();
                    break;
                case "2":
                    trataAdicionarDisciplina();
                    break;
                case "3":
                    trataRemoverDisciplina();
                    break;
                case "5":
                    trataListaMatricula();
                    break;
                case "6":
                    break;
                default:
                    semOpcao();
                    break;
            }
        }

    }

    public void trataFazerMatricula(){
        try {
            String idDiscente1 = lerDado("Digite o ID do Discente: ");
            String idMatricula1 = lerDado("Digite o ID da Matricula: ");
            controller.fazMatricula(idDiscente1, idMatricula1);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("Voltando ao menu...");
    }

    public void trataAdicionarDisciplina(){
        try {
            String idDiscente1 = lerDado("Digite o ID do Discente: ");
            String idDisciplina = lerDado("Digite o ID da Disciplina: ");
            controller.adicionaDisciplina(idDiscente1, idDisciplina);
            mostrarMensagem("Disciplina realizada com sucesso!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Voltando ao menu...");
    }

    public void trataRemoverDisciplina(){
        try {
            String idDiscente2 = lerDado("Digite o ID do Discente: ");
            String idDisciplina1 = lerDado("Digite o ID da Disciplina: ");
            String idMatricula1 = lerDado("Digite o ID da Matricula: ");
            controller.removeDisciplina(idDiscente2, idDisciplina1, idMatricula1);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("Voltando ao menu...");
    }

    public  void trataConsultarMatricula(){
        try {
            controller.getMatricula(lerDado("Digite o ID do Discente: "));
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("Voltando ao menu...");
    }

    public void trataListaMatricula(){
        try {
            listarDados(controller.listaMatricula());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("Voltando ao menu...");
    }

}

