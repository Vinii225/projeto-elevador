package com.padroesprojeto.elevador;

import java.util.ArrayList;
import java.util.List;

import com.padroesprojeto.elevador.model.*;
import com.padroesprojeto.elevador.state.*;
import com.padroesprojeto.elevador.strategy.*;

public class PainelElevador {

    private int andarAtual = 0;
    private int destino;
    private boolean portaAberta = false;

    private EstadoElevadorInt estado = new EstadoParado();
    private EscalonamentoInt strategy = new FCFS();

    private List<Requisicao> requisicoes = new ArrayList<>();

    public void solicitar(Requisicao requisicao) {
        requisicoes.add(requisicao);
    }

    public void abrirPorta() {
        estado.abrirPorta(this);
    }

    public void fecharPorta() {
        estado.fecharPorta(this);
    }

    public void alterarPorta(boolean aberta) {
        portaAberta = aberta;
    }

    public void movimentar() {
        estado.movimentar(this);
    }

    public void iniciarPercurso() {
        if (requisicoes.isEmpty()) {
            return;
        }

        destino = strategy.proximoAndar(this);

        fecharPorta();

        if (destino > andarAtual) {
            estado = new EstadoSubindo();
        } else if (destino < andarAtual) {
            estado = new EstadoDescendo();
        } else {
            chegar();
        }
    }

    public void avancar(int sentido) {
        andarAtual += sentido;

        if (andarAtual == destino) {
            chegar();
        }
    }

    private void chegar() {
        requisicoes.remove(0);
        estado = new EstadoParado();
        abrirPorta();
    }

    public int getAndarAtual() {
        return andarAtual;
    }

    public List<Requisicao> getRequisicoes() {
        return requisicoes;
    }

    public String getStatus() {
        return estado.getStatus();
    }

    public boolean isPortaAberta() {
        return portaAberta;
    }
}