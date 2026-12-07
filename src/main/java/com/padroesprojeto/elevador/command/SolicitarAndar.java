package com.padroesprojeto.elevador.command;

import com.padroesprojeto.elevador.PainelElevador;
import com.padroesprojeto.elevador.model.Requisicao;

public class SolicitarAndar implements ComandoInt {

    private final PainelElevador painel;
    private final Requisicao requisicao;

    public SolicitarAndar(PainelElevador painel, Requisicao requisicao) {
        this.painel = painel;
        this.requisicao = requisicao;
    }

    @Override
    public void execute() {
        painel.solicitar(requisicao);
    }
}