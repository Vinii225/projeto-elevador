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
        if (painel.estaVazia()) {
            throw new IllegalStateException(
                    "Não há requisições pendentes para iniciar um percurso."
            );
        }
        painel.iniciarPercurso();
    }

    @Override
    public String getStatus() {
        return "Parado";
    }
}
