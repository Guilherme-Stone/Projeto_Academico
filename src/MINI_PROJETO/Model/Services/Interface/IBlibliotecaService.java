package MINI_PROJETO.Model.Services.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Livro;

import java.util.List;

public interface IBlibliotecaService{
    void reserva(String idDiscente, String idLivro) throws Exception;
    void cancelaReserva(String idDiscente, String idLivro) throws Exception;
    List<Livro> livrosDisponiveis() throws Exception;
    String consultarDisponibilidade(String id) throws Exception;
    List<String> livrosReservadoPorDiscente(String idDiscente) throws Exception;
    Livro getLivro(String idLivro) throws Exception;
}
