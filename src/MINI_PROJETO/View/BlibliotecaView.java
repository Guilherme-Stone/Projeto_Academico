package MINI_PROJETO.View;

import MINI_PROJETO.Controller.Interface.IBlibliotecaController;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.View.Interface.IView;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class BlibliotecaView implements IView<Livro>{

    private IBlibliotecaController controller;

    public BlibliotecaView(IBlibliotecaController controller) {
        this.controller = controller;
    }

    @Override
    public void menu(){

        System.out.println("MENU BLIBLIOTECA");
        System.out.println("--------------------------------------");
        System.out.println("Escolha uma opção:");
        System.out.println("1 - Reservar Livro");
        System.out.println("2 - Cancelar Reserva");
        System.out.println("3 - Consultar Livro");
        System.out.println("4 - Listar Livros");
        System.out.println("5 - Lista Reserva de Discente");
        System.out.println("6 - Sair");
        System.out.println("--------------------------------------");
    }

    @Override
    public void iniciar() throws Exception {

        if (controller == null) {
            throw new IllegalStateException("Controller não foi configurado!");
        }

        String leitura = "";

        while(!Objects.equals(leitura, "5")) {

            System.out.println("\n");
            menu();
            leitura = lerDado("Digite uma opção: ");


            switch(leitura){
                case "1":
                    trataReserva();
                    break;
                case "2":
                    trataCancelamento();
                    break;
                case "3":
                    trataConsulta();
                    break;
                case "4":
                    trataListaLivro();
                    break;
                case "5":
                    trataReservaDiscente();
                    break;
                case "6":
                    break;
                default:
                    semOpcao();
                    break;
            }
        }
    }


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
            throw new RuntimeException("Nenhuma livro foi encontrado!");
        }

        System.out.println("LIVROS DISPONÍVEIS: ");
        System.out.println("---------------------------------");
        for(Livro aux : lista){
            System.out.println(aux.getTitulo());
        }
        System.out.println("---------------------------------");
    }

    //MÉTODOS ESPECÍFICOS

     public void trataReserva(){
         try {
             String idDiscente = lerDado("Digite o ID do Discente: ");
             String idLivro = lerDado("Digite o ID do Livro: ");
             controller.reserva(idDiscente, idLivro);
             mostrarMensagem("Reserva realizada com sucesso!\n");
         }catch(Exception e){
             System.out.println(e.getMessage());
         }
         System.out.println("Voltando ao menu...");
     }

     public void trataCancelamento(){
         try {
             String idDiscente2 = lerDado("Digite o ID do Discente: ");
             String idLivro2 = lerDado("Digite o ID do Livro: ");
             controller.cancelaReserva(idDiscente2, idLivro2);
             mostrarMensagem("Cancelamento realizada com sucesso!\n");
         }catch (Exception e){
             System.out.println(e.getMessage());
         }
         System.out.println("Voltando ao menu...");
     }

     public void trataConsulta(){
         try {
             String idLivro3 = lerDado("Digite o ID do Livro: ");
             mostrarMensagem("Livro: " + controller.consultaLivro(idLivro3) + "\n");
         }catch (Exception e){
             System.out.println(e.getMessage());
         }
         System.out.println("Voltando ao menu...");
     }

     public void trataListaLivro(){
         try {
             listarDados(controller.listaLivro());
         }catch (Exception e){
             System.out.println(e.getMessage());
         }
         System.out.println("Voltando ao menu...");
     }

     public void trataReservaDiscente(){
        try{
            listarDado(lerDado("Digite o ID do Discente: "));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
         System.out.println("Voltando ao menu...");
     }

     public void listarDado(String idDiscente) throws Exception {
        List<Livro> listaLivro = new ArrayList<>();
        List<String> lista = controller.reservaPorAluno(idDiscente);

        for(String aux : lista){
            listaLivro.add(controller.getLivro(aux));
        }

        for(Livro aux : listaLivro){
            System.out.println("RESERVA DO DISCENTE:");
            System.out.println("---------------------------------");
            System.out.println(aux.getTitulo());
            System.out.println("---------------------------------");
            System.out.println("\n");
        }
     }
}
