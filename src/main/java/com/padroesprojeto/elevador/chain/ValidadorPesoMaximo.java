package com.padroesprojeto.elevador.chain;

import com.padroesprojeto.elevador.PainelElevador;

public class ValidadorPesoMaximo extends ValidadorCarga {

    public static final double PESO_MAXIMO_KG = 600.0;

    @Override
    public String validar(PainelElevador painel) {
        double pesoTotal = painel.getPesoTotal();
        if (pesoTotal > PESO_MAXIMO_KG) {
            throw new IllegalStateException(
                    "Sobrecarga de peso! Total calculado: " + pesoTotal + " kg (limite: " + PESO_MAXIMO_KG + " kg)."
            );
        }
        return (proximo != null) ? proximo.validar(painel) : "Peso aprovado.";
    }
}