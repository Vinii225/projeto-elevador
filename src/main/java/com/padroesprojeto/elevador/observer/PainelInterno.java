package com.padroesprojeto.elevador.observer;

public class PainelInterno implements ObserverInt {

    private int andarAtual;
    private String status;
    private String requisicoes;

    @Override
    public void update(int andar, String status, String requisicoes) {
        this.andarAtual = andar;
        this.status = status;
        this.requisicoes = requisicoes;
    }

    public String exibir() {
        return "Andar: " + andarAtual
            + " / Estado: " + status
            + " / Requisições: " + requisicoes;
    }
}