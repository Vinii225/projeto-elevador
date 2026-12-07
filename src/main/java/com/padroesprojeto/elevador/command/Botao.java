package com.padroesprojeto.elevador.command;

import java.util.Objects;

import lombok.Setter;
public class Botao {
    private Comando comando;

    public Botao(Comando comando) {
        setComando(comando);
    }

    public setComando(Comando comando) {
        this.comando = Objects.requireNonNull(comando);
    }

    public void pressionar() {
        comando.execute();
    }
}
