package MINI_PROJETO.Model.Factory;

import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Disciplinas;
import MINI_PROJETO.Model.Factory.Interface.IMatriculaService;
import MINI_PROJETO.Model.Services.Interface.IService;
import MINI_PROJETO.Model.Services.MatriculaService;

public class MatriculaServiceFactory {

    public static IMatriculaService criaMatriculaService() throws Exception{

        IService<Discentes> discenteService =  DiscenteServiceFactory.criaDiscenteService();
        IService<Disciplinas> disciplinasService = DisciplinaServiceFactory.criaDisciplina();
        return new MatriculaService(discenteService,disciplinasService);

    }
}
