package MINI_PROJETO.Controller;

import MINI_PROJETO.Controller.Interface.IBlibliotecaController;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Services.Interface.IBlibliotecaService;

import java.util.List;

public class BlibliotecaController implements IBlibliotecaController {
    private IBlibliotecaService service;

    public BlibliotecaController(IBlibliotecaService service){
        this.service = service;
    }

    @Override
    public void reserva(String idDiscente, String idLivro) throws Exception {
        service.reserva(idDiscente, idLivro);
    }

    @Override
    public void cancelaReserva(String idDiscente, String idLivro) throws Exception {
        service.cancelaReserva(idDiscente,idLivro);
    }

    @Override
    public String consultaLivro(String idLivro) throws Exception {
        return service.consultarDisponibilidade(idLivro);
    }

    @Override
    public List<Livro> listaLivro() throws Exception {
       return service.livrosDisponiveis();
    }

    @Override
    public List<String> reservaPorAluno(String idDiscente) throws  Exception{
        return service.livrosReservadoPorDiscente(idDiscente);
    }

    @Override
    public Livro getLivro(String idLivro) throws Exception {
        return service.getLivro(idLivro);
    }
}
