package com.padroesprojeto.elevador.command;

public class SolicitarAndar implements Comando {
    private painel PainelElevador;
    private requisicao requisicao;

    public void execute() {
        System.out.println("fechou");
    }
}
