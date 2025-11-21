package MINI_PROJETO.Controller;

import MINI_PROJETO.Controller.Interface.IMatriculaController;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;
import MINI_PROJETO.Model.Services.Interface.IMatriculaService;

import java.util.List;

public class MatriculaController implements IMatriculaController {

    public final IMatriculaService service;

    public MatriculaController(IMatriculaService service) throws Exception{
        this.service = service;
    }

    @Override
    public void getMatricula(String idDiscente) throws Exception {
        service.consultarDados(idDiscente);
    }

    @Override
    public void fazMatricula(String idDiscente, String idMatricula) throws Exception {
        service.fazMatricula(idDiscente,idMatricula);
    }

    @Override
    public void adicionaDisciplina(String idDiscente, String idDisciplina) throws Exception {
        service.adicionaDisciplina(idDiscente,idDisciplina);
    }

    @Override
    public void removeDisciplina(String idDiscente, String idDisciplina, String idMatricula) throws Exception {
        service.removeDisciplina(idDiscente,idDisciplina,idMatricula);
    }

    @Override
    public List<Matricula> listaMatricula() throws Exception {
        return service.listarDados();
    }
}
