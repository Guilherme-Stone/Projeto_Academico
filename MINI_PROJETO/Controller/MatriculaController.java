package MINI_PROJETO.Controller;

import MINI_PROJETO.Controller.Factory.Interface.IMatriculaController;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;
import MINI_PROJETO.Model.Factory.Interface.IMatriculaService;
import MINI_PROJETO.Model.Services.MatriculaService;
import MINI_PROJETO.View.Interface.IView;
import MINI_PROJETO.View.Interface.IViewMostra;
import MINI_PROJETO.View.MatriculaView;

import java.util.List;

public class MatriculaController implements IMatriculaController {

    public final IMatriculaService service;
    private final IView<Matricula> view;

    public MatriculaController(IView<Matricula> view, IMatriculaService service) throws Exception{
        this.view = view;
        this.service = service;
    }

    public void getMatriculaConbtroller() throws Exception {
        String aux = view.lerDado("Digite o id do discente: ");
        view.mostrarMensagem("Matrícula: "+service.consultarDados(aux));
    }

    public void fazMatriculaController(){
        String aux1 = view.lerDado("Digite o id do discente: ");
        String aux2 = view.lerDado("Digite o id da matrícula: ");
        service.fazMatricula(aux1,aux2);
        view.mostrarMensagem("Matrícula realizada com sucesso!");
    }

    public void adicionaDisicplinaController() throws Exception {
        String aux1 = view.lerDado("Digite o id do discente: ");
        String aux2 = view.lerDado("Digite o id da disciplina: ");
        service.adicionaDisciplina(aux1,aux2);
    }

    public void removeDisciplinaController() throws Exception {
        String aux1 = view.lerDado("Digite o id do discente: ");
        String aux2 = view.lerDado("Digite o id da disciplina: ");
        String aux3 = view.lerDado("Digite o id da matrícula: ");
        service.removerDisciplina(aux1,aux2,aux3);
        view.mostrarMensagem("Disciplina removida com sucesso!");
    }

    public void listaMatriculaController() throws Exception {
        view.listarDados(service.listarDados());
    }

    public void menuDeOpcoes(String opcao) throws Exception {
        switch (opcao){
            case "1":
                fazMatriculaController();
                break;
            case "2":
                adicionaDisicplinaController();
                break;
            case "3":
                removeDisciplinaController();
                break;
            case "4":
                listaMatriculaController();
                break;
            case "5":
                getMatriculaConbtroller();
                break;
            case "6":
                break;
        }
    }

    public void iniciar(){
        view.menuPrincipal();
    }

}
