package com.padroesprojeto.elevador.chain;

import com.padroesprojeto.elevador.PainelElevador;

public abstract class ValidadorCarga {

    protected ValidadorCarga proximo;

    public ValidadorCarga definirProximo(ValidadorCarga proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public abstract String validar(PainelElevador painel);
}