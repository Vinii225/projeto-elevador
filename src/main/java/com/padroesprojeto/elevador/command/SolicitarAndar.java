package com.padroesprojeto.elevador.command;

import java.util.Objects;

public class Botao {

    private ComandoInt comando;

    public Botao(ComandoInt comando) {
        setComando(comando);
    }

    public void setComando(ComandoInt comando) {
        this.comando = Objects.requireNonNull(comando);
    }

    public void pressionar() {
        comando.execute();
    }
}