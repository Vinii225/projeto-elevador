package com.padroesprojeto.elevador.strategy;

import com.padroesprojeto.elevador.PainelElevador;
import com.padroesprojeto.elevador.interator.IteradorRequisicao;
import com.padroesprojeto.elevador.model.Requisicao;

public class SCAN implements EscalonamentoInt {

    private int sentido = 1;

    @Override
    public int proximoAndar(PainelElevador painel) {
        if (painel.estaVazia()) {
            return painel.getAndarAtual();
        }

        IteradorRequisicao iterador = painel.criarItearadorRequisicoes();

        int andarAtual = painel.getAndarAtual();
        int proximoAndar = -1;

        while (iterador.hasNext()) {
            Requisicao requisicao = iterador.next();
            int andar = requisicao.getAndar();

            if (andar == andarAtual) {
                return andar;
            }

            if (sentido == 1 && andar > andarAtual) {
                if (proximoAndar == -1 || andar < proximoAndar) {
                    proximoAndar = andar;
                }
            } else if (sentido == -1 && andar < andarAtual) {
                if (proximoAndar == -1 || andar > proximoAndar) {
                    proximoAndar = andar;
                }
            }
        }

        if (proximoAndar != -1) {
            return proximoAndar;
        }

        sentido *= -1;
        return proximoAndar(painel);
    }
}