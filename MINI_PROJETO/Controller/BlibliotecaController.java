package MINI_PROJETO.Controller;

import MINI_PROJETO.Controller.Factory.Interface.IBlibliotecaController;
import MINI_PROJETO.Controller.Factory.Interface.IControllerGenerico;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Factory.Interface.IBlibliotecaService;
import MINI_PROJETO.Model.Services.BlibliotecaService;
import MINI_PROJETO.View.BlibliotecaView;
import MINI_PROJETO.View.Interface.IView;

public class BlibliotecaController implements IBlibliotecaController, IControllerGenerico {
    private IBlibliotecaService service;
    private IView<Livro> view;

    public BlibliotecaController(IBlibliotecaService service,IView<Livro> view){
        this.service = service;
        this.view = view;
    }

    public void reservaContoller() throws Exception {
        String aux1 = view.lerDado("Digite o id do discente: ");
        String aux2 = view.lerDado("Digite o id do livro: ");
        service.reserva(aux1, aux2);
        view.mostrarMensagem("Reserva realizada com sucesso!");
    }

    public void cancelaReservaController() throws Exception {
        String aux1 = view.lerDado("Digite o id do discente: ");
        String aux2 = view.lerDado("Digite o id do livro: ");
        service.cancelaReserva(aux1, aux2);
        view.mostrarMensagem("Cancelamento realizado.");
    }

    public void consultarLivroController() throws Exception {
        String aux = view.lerDado("Digite o id do livro: ");
        view.mostrarMensagem(service.consultarDisponibilidade(aux));
    }

    public void listarLivrosController() throws Exception {
        view.listarDados(service.livrosDisponiveis());
    }

    public void menuDeOpcoes(String opcao) throws Exception {
        switch (opcao){
            case "1":
                reservaContoller();
                break;
            case "2":
                cancelaReservaController();
                break;
            case "3":
                consultarLivroController();
                break;
            case "4":
                listarLivrosController();
                break;
            default:
                view.semOpcao();
                break;
        }
    }


    public void iniciar(){
        view.menuPrincipal();
    }

}
