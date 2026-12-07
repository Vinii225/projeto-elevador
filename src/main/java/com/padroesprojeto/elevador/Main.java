package com.padroesprojeto.elevador;

import com.padroesprojeto.elevador.command.*;
import com.padroesprojeto.elevador.model.*;

public class Main {

    public static void main(String[] args) {

        PainelElevador painel = new PainelElevador();

        Requisicao requisicao = new Requisicao(
            3, TipoRequisicao.INTERNA, Direcao.NENHUMA
        );

        Botao botao = new Botao(
            new SolicitarAndar(painel, requisicao)
        );

        botao.pressionar();

        while (!painel.getRequisicoes().isEmpty()) {

            painel.movimentar();

            System.out.printf(
                "Andar: %d | Estado: %s | Porta aberta: %b%n",
                painel.getAndarAtual(),
                painel.getStatus(),
                painel.isPortaAberta()
            );
        }
    }
}