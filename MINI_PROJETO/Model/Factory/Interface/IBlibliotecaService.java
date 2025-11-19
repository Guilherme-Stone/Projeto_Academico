package MINI_PROJETO.Model.Factory.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Services.Interface.IService;

import java.util.List;

public interface IBlibliotecaService{
    void reserva(String idDiscente, String idLivro) throws Exception;
    void cancelaReserva(String idDiscente, String idLivro) throws Exception;
    List<Livro> livrosDisponiveis() throws Exception;
    String consultarDisponibilidade(String id) throws Exception;
}
