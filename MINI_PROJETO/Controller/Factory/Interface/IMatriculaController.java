package MINI_PROJETO.Controller.Factory.Interface;

import MINI_PROJETO.Model.ClasseDadosModel.Matricula;

import java.util.List;

public interface IMatriculaController extends IControllerGenerico {
    void getMatriculaConbtroller() throws Exception;
    void fazMatriculaController();
    void adicionaDisicplinaController() throws Exception;
    void removeDisciplinaController() throws Exception;
    void listaMatriculaController() throws Exception;
    void menuDeOpcoes(String op) throws Exception;
    void iniciar();
}
