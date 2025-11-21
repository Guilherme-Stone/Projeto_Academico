package MINI_PROJETO.Model.Services.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Matricula;

import java.util.List;

public interface IMatriculaService extends IService<Matricula> {
     void fazMatricula(String idDiscente, String idMatricula) throws Exception;

     void adicionaDisciplina(String idDiscente, String idDisciplinas) throws Exception;

     void removeDisciplina(String idDiscente, String idDisciplinas, String idMatricula) throws Exception;

     List<Matricula> listarDados() throws Exception;

     Matricula consultarDados(String id) throws Exception;
}

