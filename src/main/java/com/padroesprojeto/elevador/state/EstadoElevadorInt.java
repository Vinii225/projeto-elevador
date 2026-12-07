package com.padroesprojeto.elevador.state;

import com.padroesprojeto.elevador.PainelElevador;

public interface EstadoElevadorInt {

    void movimentar(PainelElevador painel);
    
    void abrirPorta(PainelElevador painel);

    void fecharPorta(PainelElevador painel);

    String getStatus();
}
