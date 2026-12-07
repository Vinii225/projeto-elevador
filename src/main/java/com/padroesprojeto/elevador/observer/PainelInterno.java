package com.padroesprojeto.elevador.observer;

public class PainelInterno implements ObserverInt {

    private int andarAtual;
    private String status;

    @Override
    public void update(int andar, String status) {
        this.andarAtual = andar;
        this.status = status;
    }

    public String exibir() {
        return "Andar: " + andarAtual
            + " / Estado: " + status;
    }
}