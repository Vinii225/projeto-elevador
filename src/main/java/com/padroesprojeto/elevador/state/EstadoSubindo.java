package com.padroesprojeto.elevador.state;

import com.padroesprojeto.elevador.PainelElevador;

public class EstadoSubindo implements EstadoElevadorInt {

    @Override 
    public void movimentar(PainelElevador painel) {
        painel.avancar(1);
    }

    @Override 
    public void abrirPorta(PainelElevador painel) {
        throw new IllegalStateException("Não é possível abrir a porta com o elevador em movimento.");
    }

    @Override
    public void fecharPorta(PainelElevador painel) {
    painel.alterarPorta(false);
    }
    
    @Override 
    public String getStatus() {
        return "Subindo";
    }
}
