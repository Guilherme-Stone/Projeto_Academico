package MINI_PROJETO.Model.Services;

import MINI_PROJETO.Model.ClasseDadosModel.Discentes;
import MINI_PROJETO.Model.ClasseDadosModel.Livro;
import MINI_PROJETO.Model.Services.Interface.IBlibliotecaService;
import MINI_PROJETO.Model.Services.Interface.IService;

import java.util.*;

public class BlibliotecaService implements IBlibliotecaService {

    private Map<String, List<String>> eReservado;

    private final IService<Livro> livro_service;

    private final IService<Discentes> discente_service;


    public BlibliotecaService(IService<Livro> livro_service,IService<Discentes> discente_service){
        this.livro_service = livro_service;
        this.discente_service = discente_service;
        this.eReservado = new HashMap<>();

    }

    public void reserva(String idDiscente, String idLivro) throws Exception {

        Discentes discente = discente_service.consultarDados(idDiscente);
        Livro livro = livro_service.consultarDados(idLivro);

        if (discente == null && livro == null) {
            throw new Exception("Discente ou Livro não encontrado");
        }

        if (discente.getAtivo().equals("Trancado")) {
            throw new RuntimeException("Discente inativo");
        }

        if (livro.getDisponibilidade().equals("Indisponível")) {
            throw new RuntimeException("Livro já reservado!");
        }

        livro.setDisponibilidade("Indisponível");
        eReservado.putIfAbsent(idDiscente,new ArrayList<>());
        eReservado.get(idDiscente).add(idLivro);
    }


    public void cancelaReserva(String idDiscente, String idLivro) throws Exception {
        Discentes discente = discente_service.consultarDados(idDiscente);
        if (discente == null) {
            System.out.println("");
            throw new Exception("Discente não existe");
        } else {
            Livro livro = livro_service.consultarDados(idLivro);
            eReservado.get(idDiscente).remove(idLivro);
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

    @Override
    public List<String> livrosReservadoPorDiscente(String idDiscente) throws Exception {
        if(eReservado.get(idDiscente) == null){
            throw new Exception("Discente ainda não reservou nenhum livro");
        }
        return eReservado.get(idDiscente);
    }

    public Livro getLivro(String idLivro) throws Exception {
        return livro_service.consultarDados(idLivro);
    }

}

