package MINI_PROJETO.Model.ClasseDadosModel;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import com.google.gson.annotations.SerializedName;

public class Discentes implements IEntidade {
    private String id;
    private String nome;
    private String curso;
    private String modalidade;
    @SerializedName("status")
    private String ativo;


    public Discentes(String id, String nome, String curso, String modalidade, String ativo) {
        this.id = id;
        this.nome = nome;
        this.curso = curso;
        this.modalidade = modalidade;
        this.ativo = ativo;
    }


    @Override
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getModalidade() {
        return modalidade;
    }

    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }

    public String getAtivo() {
        return ativo;
    }

    public void setAtivo(String ativo) {
        this.ativo = ativo;
    }


    public String toString(){
        return "ID: "+getId()+"/Nome: "+getNome()+"/Curso: "+getCurso()+"/Modalidade: "+getModalidade()+"/Situação: "+getAtivo();
    }
}
