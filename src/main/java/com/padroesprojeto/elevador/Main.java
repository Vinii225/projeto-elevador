
package com.padroesprojeto.elevador;

import com.padroesprojeto.elevador.command.*;
import com.padroesprojeto.elevador.model.*;
import com.padroesprojeto.elevador.observer.*;
import com.padroesprojeto.elevador.strategy.SCAN;
import com.padroesprojeto.elevador.strategy.SSTF;

public class Main {

    public static void main(String[] args) {

        PainelElevador.inicializar(10);
        PainelElevador painel = PainelElevador.getInstance();

        painel.setStrategy(new SCAN());
        painel.definirAndarInicial(5);

        PainelInterno painelInterno = new PainelInterno();
        PainelExterno painelTerreo = new PainelExterno(0);

        painel.subscribe(painelInterno);
        painel.subscribe(painelTerreo);

        Requisicao requisicao1 = new Requisicao(
                1, TipoRequisicao.INTERNA, Direcao.NENHUMA
        );

        Botao botao1 = new Botao(
                new SolicitarAndar(painel, requisicao1)
        );

        botao1.pressionar();

        painel.solicitar(new Requisicao(
                3, TipoRequisicao.EXTERNA, Direcao.SUBIR
        ));

        painel.solicitar(new Requisicao(
                7, TipoRequisicao.EXTERNA, Direcao.DESCER
        ));

        Requisicao requisicao8 = new Requisicao(
                8, TipoRequisicao.INTERNA, Direcao.NENHUMA
        );

        Botao botao8 = new Botao(
                new SolicitarAndar(painel, requisicao8)
        );

        botao8.pressionar();

        while (!painel.estaVazia()) {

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

        painel.exportarHistorico();

    }
}
