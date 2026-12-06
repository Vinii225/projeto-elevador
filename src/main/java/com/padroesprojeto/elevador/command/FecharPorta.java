package com.padroesprojeto.elevador.command;

public class FecharPorta implements Comando{
    private painel PainelElevador;

    public void execute() {
        System.out.println("fechou");
    }
}
