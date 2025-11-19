package MINI_PROJETO.Model.ClasseDadosModel;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;

public class Disciplinas implements IEntidade {
 // id, curso, nome e vagas

    private String id;
    private String curso;
    private String nome;
    private int vagas;

    public Disciplinas(String id, int vagas, String nome, String curso) {
        this.id = id;
        this.vagas = vagas;
        this.nome = nome;
        this.curso = curso;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getVagas() {
        return vagas;
    }

    public void setVagas(int vagas) {
        this.vagas = vagas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
