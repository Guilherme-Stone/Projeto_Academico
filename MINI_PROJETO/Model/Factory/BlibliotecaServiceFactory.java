package MINI_PROJETO.Model.Factory;

import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Factory.Interface.IBlibliotecaService;
import MINI_PROJETO.Model.Services.BlibliotecaService;
import MINI_PROJETO.Model.Services.DiscentesService;
import MINI_PROJETO.Model.Services.Interface.IService;

public class BlibliotecaServiceFactory {
    public static IBlibliotecaService criaBlibliotecaService() throws Exception {
        IService<Livro> livroService = LivroServiceFactory.criaLivroService();
        IService<Discentes> discenteService = DiscenteServiceFactory.criaDiscenteService();

         return  new BlibliotecaService(livroService,discenteService);
    }
}
