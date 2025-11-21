package MINI_PROJETO.Controller.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Livro;

import java.util.List;

public interface IBlibliotecaController{
    void reserva(String idDiscente, String idLivro) throws Exception;
    void cancelaReserva(String idDiscente, String idLivro) throws Exception;
    String consultaLivro(String idLivro) throws Exception;
    List<Livro> listaLivro() throws Exception;
    List<String> reservaPorAluno(String idAluno) throws  Exception;
    Livro getLivro(String idLivro) throws Exception;
}
