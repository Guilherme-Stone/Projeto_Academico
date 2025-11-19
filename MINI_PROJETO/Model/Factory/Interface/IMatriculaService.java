package MINI_PROJETO.Model.Factory.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;
import MINI_PROJETO.Model.Services.Interface.IService;

import java.util.List;

public interface IMatriculaService extends IService<Matricula> {
     void fazMatricula(String idDiscente, String idMatricula);

     void adicionaDisciplina(String idDiscente, String idDisciplinas) throws Exception;

     void removerDisciplina(String idDiscente, String idDisciplinas, String idMatricula) throws Exception;

     List<Matricula> listarDados() throws Exception;

     Matricula consultarDados(String id) throws Exception;
}

