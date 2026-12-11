//Armazena e gerencia as requisições.

package com.padroesprojeto.elevador.interator;

import java.util.ArrayList;
import java.util.List;
import com.padroesprojeto.elevador.model.Requisicao;


public class ListaRequisicoes implements ColetaRequisicoes{

    private final List<Requisicao> requisicoes;

    public ListaRequisicoes() {
        requisicoes = new ArrayList<>();
    }


    @Override
    public void adicionarIterador(Requisicao requisicao) {

        requisicoes.add(requisicao);

    }

    @Override
    public boolean removerIterador(Requisicao requisicao) {
        return requisicoes.remove(requisicao);
    }

    @Override
    public boolean estaVazia() {
        return requisicoes.isEmpty();
    }

    @Override
    public IteradorRequisicao criarIterador() {
        return new IteradorConcreto(requisicoes);
    }

    @Override
    public void removerPorAndar(int andar) {
        requisicoes.removeIf(r -> r.getAndar() == andar);
    }

    @Override
    public String toString() {
        return requisicoes.toString();
    }
}
