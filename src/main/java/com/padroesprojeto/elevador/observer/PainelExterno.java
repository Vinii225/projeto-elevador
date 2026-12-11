package com.padroesprojeto.elevador.observer;

public class PainelExterno implements ObserverInt {

    private final int pavimento;
    private int andarAtual;
    private String status;

    public PainelExterno(int pavimento) {
        this.pavimento = pavimento;
    }

    @Override
    public void update(int andar, String status, String requisicoes) {
        this.andarAtual = andar;
        this.status = status;
    }

    public String exibir() {
        return "Painel Pavimento: " + pavimento
            + " / Elevador no andar: " + andarAtual
            + " / Estado: " + status;
    }
}