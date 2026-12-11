package com.padroesprojeto.elevador.chain;

import com.padroesprojeto.elevador.PainelElevador;

public class ValidadorStatusCarga extends ValidadorCarga {

    @Override
    public String validar(PainelElevador painel) {
        double pesoTotal = painel.getPesoTotal();
        int qtd = painel.getQuantidadePassageiros();

        if (pesoTotal >= ValidadorPesoMaximo.PESO_MAXIMO_KG * 0.8) {
            return "ALERTA (acima de 80%): " + qtd + " pessoa(s) | " + pesoTotal + " / 600.0 kg";
        }
        return "NORMAL: " + qtd + " pessoa(s) | " + pesoTotal + " / 600.0 kg";
    }
}