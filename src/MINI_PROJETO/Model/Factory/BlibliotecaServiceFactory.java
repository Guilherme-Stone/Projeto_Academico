package MINI_PROJETO.Model.Factory;

import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Services.Interface.IBlibliotecaService;
import MINI_PROJETO.Model.Services.BlibliotecaService;
import MINI_PROJETO.Model.Services.Interface.IService;

public class BlibliotecaServiceFactory {
    public static IBlibliotecaService criaService() throws Exception {
        IService<Livro> livroService = LivroServiceFactory.criaService();
        IService<Discentes> discenteService = DiscenteServiceFactory.criaService();

         return  new BlibliotecaService(livroService,discenteService);
    }
}
