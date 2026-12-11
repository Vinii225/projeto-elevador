package com.padroesprojeto.elevador.strategy;

import com.padroesprojeto.elevador.PainelElevador;
import com.padroesprojeto.elevador.interator.IteradorRequisicao;
import com.padroesprojeto.elevador.model.Direcao;
import com.padroesprojeto.elevador.model.Requisicao;
import com.padroesprojeto.elevador.model.TipoRequisicao;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SCAN implements EscalonamentoInt {

    private boolean subindo = true;

    @Override
    public int proximoAndar(PainelElevador painel) {
        int atual = painel.getAndarAtual();
        int ultimoAndar = painel.getTotalPavimentos() - 1;
        List<Requisicao> pendentes = coletarRequisicoes(painel);

        if (pendentes.isEmpty()) {
            return atual;
        }

        if (atual >= ultimoAndar) {
            subindo = false;
        } else if (atual <= 0) {
            subindo = true;
        }

        Direcao direcaoAtiva = subindo ? Direcao.SUBIR : Direcao.DESCER;

        boolean atenderNoAtual = pendentes.stream()
                .filter(r -> r.getAndar() == atual)
                .anyMatch(r -> atual == 0
                        || atual == ultimoAndar
                        || r.getTipo() == TipoRequisicao.INTERNA
                        || r.getDirecao() == direcaoAtiva);
        if (atenderNoAtual) {
            return atual;
        }

        Comparator<Integer> maisProximo = subindo ? Comparator.naturalOrder() : Comparator.reverseOrder();
        int extremo = subindo ? ultimoAndar : 0;


        return pendentes.stream()
                .filter(r -> subindo ? r.getAndar() > atual : r.getAndar() < atual)
                .filter(r -> r.getTipo() == TipoRequisicao.INTERNA || r.getDirecao() == direcaoAtiva)
                .map(Requisicao::getAndar)
                .min(maisProximo)
                .orElse(extremo);
    }

    private List<Requisicao> coletarRequisicoes(PainelElevador painel) {
        List<Requisicao> lista = new ArrayList<>();
        IteradorRequisicao iterador = painel.criarItearadorRequisicoes();
        while (iterador.hasNext()) {
            lista.add(iterador.next());
        }
        return lista;
    }
}