package com.padroesprojeto.elevador.strategy;

import com.padroesprojeto.elevador.PainelElevador;
import com.padroesprojeto.elevador.interator.IteradorRequisicao;
import com.padroesprojeto.elevador.model.Requisicao;

public class SSTF implements EscalonamentoInt{

    @Override
    public int proximoAndar(PainelElevador painel) {

        IteradorRequisicao iterador = painel.criarItearadorRequisicoes();

        int andarAtual = painel.getAndarAtual();
        int menorDistancia = Integer.MAX_VALUE;
        int proximoAndar = andarAtual;

        while (iterador.hasNext()) {
            Requisicao requisicao = iterador.next();

            int distancia = Math.abs( //usei o math para retrona o valor absoluto
                    requisicao.getAndar() - andarAtual
            );

            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                proximoAndar = requisicao.getAndar();
            }
        }

        return proximoAndar;
    }

}