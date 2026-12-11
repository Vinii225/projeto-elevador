package com.padroesprojeto.elevador.strategy;

import com.padroesprojeto.elevador.PainelElevador;
import com.padroesprojeto.elevador.interator.IteradorRequisicao;

public class FCFS implements EscalonamentoInt {

    @Override
    public int proximoAndar(PainelElevador painel) {

        IteradorRequisicao iterador = painel.criarItearadorRequisicoes();

        if (!iterador.hasNext()) {
            return painel.getAndarAtual();
        }

        return iterador.next().getAndar();

    }
}

//com a implementação do interator que eu fiz o fcfs não vai mais precisar sabervde nada da estrutura interna