package com.padroesprojeto.elevador.command;

import com.padroesprojeto.elevador.PainelElevador;

public class FecharPorta implements ComandoInt {
    private final PainelElevador painel;

    public FecharPorta(PainelElevador painel) {
        this.painel = painel;
    }
    public void execute() {
        painel.fecharPorta();
    }
}
