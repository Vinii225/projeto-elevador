package com.padroesprojeto.elevador.chain;

import com.padroesprojeto.elevador.PainelElevador;

public class ValidadorLimitePessoas extends ValidadorCarga {

    private static final int MAX_PASSAGEIROS = 8;

    @Override
    public String validar(PainelElevador painel) {
        int qtd = painel.getQuantidadePassageiros();
        if (qtd > MAX_PASSAGEIROS) {
            throw new IllegalStateException(
                    "Lotação excedida! " + qtd + " pessoas na cabina (máximo: " + MAX_PASSAGEIROS + ")."
            );
        }
        return (proximo != null) ? proximo.validar(painel) : "Lotação aprovada.";
    }
}