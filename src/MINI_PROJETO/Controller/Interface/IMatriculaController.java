package MINI_PROJETO.Controller.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Matricula;

import java.util.List;

public interface IMatriculaController {
    void getMatricula(String idMatricula) throws Exception;
    void fazMatricula(String idDiscente, String idMatricula) throws Exception;
    void adicionaDisciplina(String idDiscente, String idDisciplina) throws Exception;
    void removeDisciplina(String idDiscente, String idDisciplina, String idMatricula) throws Exception;
    List<Matricula> listaMatricula() throws Exception;
}
