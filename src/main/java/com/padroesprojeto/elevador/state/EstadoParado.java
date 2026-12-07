package com.padroesprojeto.elevador.state;

import com.padroesprojeto.elevador.PainelElevador;

public class EstadoParado implements EstadoElevadorInt {
    
    @Override 
    public void movimentar(PainelElevador painel) {
        painel.iniciarPercurso();
    }

    @Override 
    public void abrirPorta(PainelElevador painel) {
        painel.alterarPorta(true);
    }

    @Override 
    public void fecharPorta(PainelElevador painel) {
        painel.alterarPorta(false);
    }

    @Override
    public String getStatus() {
        return "Parado";
    }
}
