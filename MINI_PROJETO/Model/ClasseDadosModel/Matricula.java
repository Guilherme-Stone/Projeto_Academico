package MINI_PROJETO.Model.ClasseDadosModel;

import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;

import java.util.ArrayList;

public class Matricula implements IEntidade {
    private final String idMatricula;
    private final ArrayList<String> listaDisciplinas;

    public Matricula(String idMatricula) {
        this.idMatricula = idMatricula;
        this.listaDisciplinas = new ArrayList<>();
    }

    public ArrayList<String> getListaDisciplinas() {
        return listaDisciplinas;
    }

    @Override
    public String getId(){
        return idMatricula;
    }

}
