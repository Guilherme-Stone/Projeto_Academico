package MINI_PROJETO.Model.ClasseDadosModel;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import com.google.gson.annotations.SerializedName;

public class Livro implements IEntidade {

    private String id;
    private String autor;
    private int ano;
    private String titulo;
    @SerializedName("status")
    private String disponibilidade;

    public Livro(String id, String disponibilidade, String titulo, int ano, String autor) {
        this.id = id;
        this.disponibilidade = disponibilidade;
        this.titulo = titulo;
        this.ano = ano;
        this.autor = autor;
    }

    @Override
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(String disponibilidade) {
        this.disponibilidade = disponibilidade;
    }
}
