//Define como criar um iterador e acessar a coleção.

package com.padroesprojeto.elevador.interator;
import com.padroesprojeto.elevador.model.Requisicao;

public interface ColetaRequisicoes {

    void adicionarIterador(Requisicao requisicao);

    boolean removerIterador(Requisicao requisicao);

    boolean estaVazia();

    IteradorRequisicao criarIterador();

    void removerPorAndar(int andar);
}
