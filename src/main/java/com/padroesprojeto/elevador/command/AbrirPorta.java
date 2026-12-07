package com.padroesprojeto.elevador.command;

import com.padroesprojeto.elevador.PainelElevador;

public class AbrirPorta implements ComandoInt {
    private final PainelElevador painel;

    public AbrirPorta(PainelElevador painel) {
        this.painel = painel;
    }

    public void execute() {
        painel.abrirPorta();
    }
}
