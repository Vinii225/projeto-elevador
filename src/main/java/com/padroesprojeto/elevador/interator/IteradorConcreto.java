//Controla a posição durante a iteração.

package com.padroesprojeto.elevador.interator;
import com.padroesprojeto.elevador.model.Requisicao;

import java.util.List;

public class IteradorConcreto implements IteradorRequisicao {

    private final List<Requisicao> requisicoes;
    private int posicao;

    public IteradorConcreto(List<Requisicao> requisicoes) {

        this.requisicoes = requisicoes;
        this.posicao = 0;

    }

    @Override
    public boolean hasNext() {
        return posicao < requisicoes.size();
    }

    @Override
    public Requisicao next() {
        return requisicoes.get(posicao++);
    }
}
