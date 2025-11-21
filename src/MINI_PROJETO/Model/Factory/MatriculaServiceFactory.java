package MINI_PROJETO.Model.Factory;

import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Disciplinas;
import MINI_PROJETO.Model.Services.Interface.IMatriculaService;
import MINI_PROJETO.Model.Services.Interface.IService;
import MINI_PROJETO.Model.Services.MatriculaService;

public class MatriculaServiceFactory {

    public static IMatriculaService criaService() throws Exception{

        IService<Discentes> discenteService =  DiscenteServiceFactory.criaService();
        IService<Disciplinas> disciplinasService = DisciplinaServiceFactory.criaService();
        return new MatriculaService(discenteService,disciplinasService);

    }
}
