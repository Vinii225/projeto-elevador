package com.padroesprojeto.elevador.command;

public class AbrirPorta implements Comando {
    private painel PainelElevador;

    public void execute() {
        System.out.println("abriu");
    }
}
