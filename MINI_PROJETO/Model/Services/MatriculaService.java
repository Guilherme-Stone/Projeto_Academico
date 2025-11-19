package MINI_PROJETO.Model.Services;

import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Disciplinas;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;
import MINI_PROJETO.Model.Factory.Interface.IMatriculaService;
import MINI_PROJETO.Model.Services.Interface.IService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MatriculaService implements IMatriculaService {

    // String discente, String matricula
    private final Map<String, Matricula> listadeMatricula;
    private final List<Matricula> listaDeAlunoMatriculados;
    private final IService<Discentes> discente_service;
    private final IService<Disciplinas> disciplinas_service;

    public MatriculaService(IService<Discentes> discente_service,IService<Disciplinas> disciplinas_service) throws Exception {
        this.discente_service = discente_service;
        this.disciplinas_service = disciplinas_service;
        this.listadeMatricula = new HashMap<>();
        this.listaDeAlunoMatriculados = new ArrayList<>();
    }

    public void fazMatricula(String idDiscente, String idMatricula) {
        listadeMatricula.put(idDiscente, new Matricula(idMatricula));
    }


    public void adicionaDisciplina(String idDiscente, String idDisciplinas) throws Exception {

        Disciplinas disciplina = disciplinas_service.consultarDados(idDisciplinas);
        Discentes discente = discente_service.consultarDados(idDiscente);
        Matricula matricula = listadeMatricula.get(idDiscente);

        if(matricula == null) {
            throw new Exception("Matrícula não encotrada");
        }

        if (discente == null) {
            throw new Exception("Aluno não encontrado!");
        }

        if (matricula.getListaDisciplinas().size() >= 5) {
            throw new Exception("Aluno já possui 5 disciplinas!");
        }

        if (discente.getAtivo().equals("Trancado")) {
            throw new Exception("Aluno com matrícula trancada!");
        }

        if (disciplina.getVagas() == 0) {
            throw new Exception("Disciplina sem vaga!");
        }

        matricula.getListaDisciplinas().add(idDisciplinas);
        System.out.println("DEU CERTO");
        return;

    }

    public void removerDisciplina(String idDiscente, String idDisciplinas, String idMatricula) throws Exception {
        for (Matricula aux : listadeMatricula.values()) {
            if (aux.getId().equals(idMatricula) && discente_service.consultarDados(idDiscente).getId().equals(idDiscente)) {
                aux.getListaDisciplinas().remove(idDisciplinas);
            }
        }
    }

    @Override
    public List<Matricula> listarDados() throws Exception {
        listaDeAlunoMatriculados.clear();
        listaDeAlunoMatriculados.addAll(listadeMatricula.values());
        return listaDeAlunoMatriculados;
    }

    @Override
    public Matricula consultarDados(String id){
        return listadeMatricula.get(id);
    }
}
