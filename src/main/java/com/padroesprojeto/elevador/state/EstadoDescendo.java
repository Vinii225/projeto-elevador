package com.padroesprojeto.elevador.state;

import com.padroesprojeto.elevador.PainelElevador;

public class EstadoDescendo implements EstadoElevadorInt {

    @Override
    public void movimentar(PainelElevador painel) {
        painel.avancar(-1);
    }

    @Override
    public void abrirPorta(PainelElevador painel) {
        // TODO: throw new IllegalState?
    }

    @Override
    public void fecharPorta(PainelElevador painel) {
        painel.alterarPorta(false);
    }

    @Override
    public String getStatus() {
        return "Descendo";
    }
}