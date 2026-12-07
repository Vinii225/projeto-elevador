package com.padroesprojeto.elevador.strategy;

import com.padroesprojeto.elevador.PainelElevador;

public class FCFS implements EscalonamentoInt {

    @Override
    public int proximoAndar(PainelElevador painel) {

        if (painel.getRequisicoes().isEmpty()) {
            return painel.getAndarAtual();
        }

        return painel.getRequisicoes()
                     .get(0)
                     .getAndar();
    }
}