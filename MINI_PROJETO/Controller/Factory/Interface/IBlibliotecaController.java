package MINI_PROJETO.Controller.Factory.Interface;

public interface IBlibliotecaController extends IControllerGenerico{
    public void reservaContoller() throws Exception;
    public void cancelaReservaController() throws Exception;
    public void consultarLivroController() throws Exception;
    public void listarLivrosController() throws Exception;
    public void menuDeOpcoes(String opcao) throws Exception;
    void iniciar() throws Exception;
}
