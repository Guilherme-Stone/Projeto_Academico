package MINI_PROJETO.Model.Services;

import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Interface.IEntidade;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.ClasseDadosModel.Matricula;
import MINI_PROJETO.Model.Factory.Interface.IBlibliotecaService;
import MINI_PROJETO.Model.Services.Interface.IService;

import java.util.*;

public class BlibliotecaService implements IBlibliotecaService {

    private Map<String, String> eReservado;

    private final IService<Livro> livro_service;

    private final IService<Discentes> discente_service;

    public BlibliotecaService(IService<Livro> livro_service,IService<Discentes> discente_service) throws Exception {
        this.livro_service = livro_service;
        this.discente_service = discente_service;
        this.eReservado = new HashMap<>();
    }

    public void reserva(String idDiscente, String idLivro) throws Exception {

        Discentes discente = discente_service.consultarDados(idDiscente);
        Livro livro = livro_service.consultarDados(idLivro);

        if (discente_service.consultarDados(idDiscente) != null && livro_service.consultarDados(idLivro) != null) {
            throw new Exception("Discente ou Livro não encontrado");
        }

        if (discente.getAtivo().equals("Trancado")) {
            throw new RuntimeException("Discente inativo");
        }

        if (livro.getDisponibilidade().equals("Indisponível")) {
            throw new RuntimeException("Livro já reservado!");
        }

        eReservado.put(idDiscente, idLivro);
        livro.setDisponibilidade("Indisponível");
    }


    public void cancelaReserva(String idDiscente, String idLivro) throws Exception {
        Discentes discente = discente_service.consultarDados(idDiscente);
        if (discente == null) {
            throw new Exception("Discente não existe");
        } else {
            Livro livro = livro_service.consultarDados(idLivro);
            eReservado.put(discente.getId(), "");
            livro.setDisponibilidade("Disponível");
        }
    }


    public List<Livro>  livrosDisponiveis() throws Exception {
        List<Livro> lista = new LinkedList<>();

        for (Livro aux : livro_service.listarDados()) {
                if (aux.getDisponibilidade().equals("Disponível")) {
                    lista.add(aux);
                }
            }
        return lista;
    }


    public String consultarDisponibilidade(String id) throws Exception {
        Livro aux = livro_service.consultarDados(id);

            if (aux.getDisponibilidade().equals("Disponível")) {
                return aux.getDisponibilidade();
            } else {
                return aux.getDisponibilidade();
            }
    }


}

