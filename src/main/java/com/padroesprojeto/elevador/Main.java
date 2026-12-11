package com.padroesprojeto.elevador;

import com.padroesprojeto.elevador.command.*;
import com.padroesprojeto.elevador.model.*;
import com.padroesprojeto.elevador.observer.*;

public class Main {

    public static void main(String[] args) {

        PainelElevador.inicializar(10);
        PainelElevador painel = PainelElevador.getInstance();

        PainelInterno painelInterno = new PainelInterno();
        PainelExterno painelTerreo = new PainelExterno(0);

        painel.subscribe(painelInterno);
        painel.subscribe(painelTerreo);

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

            System.out.println(painelInterno.exibir());
            System.out.println(painelTerreo.exibir());
        }
    }
}