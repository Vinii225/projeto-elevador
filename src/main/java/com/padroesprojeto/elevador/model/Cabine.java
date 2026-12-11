package com.padroesprojeto.elevador.model;

import com.padroesprojeto.elevador.state.EstadoElevadorInt;
import com.padroesprojeto.elevador.state.EstadoParado;

public class Cabine {

    private int andarAtual;
    private int destino;
    private final int totalPavimentos;
    private boolean portaAberta;
    private EstadoElevadorInt estado;

    public Cabine(int totalPavimentos) {
        if (totalPavimentos <= 0) {
            throw new IllegalArgumentException("O total de pavimentos deve ser maior que zero.");
        }
        this.totalPavimentos = totalPavimentos;
        this.andarAtual = 0;
        this.portaAberta = true;
        this.estado = new EstadoParado();
    }

    public int getAndarAtual() { return andarAtual; }

    public void setAndarAtual(int andarAtual) {
        if (andarAtual < 0 || andarAtual >= totalPavimentos) {
            throw new IllegalArgumentException("Pavimento inválido: " + andarAtual);
        }
        this.andarAtual = andarAtual;
    }

    public int getDestino() { return destino; }
    public void setDestino(int destino) { this.destino = destino; }
    public int getTotalPavimentos() { return totalPavimentos; }
    public boolean isPortaAberta() { return portaAberta; }
    public void setPortaAberta(boolean portaAberta) { this.portaAberta = portaAberta; }
    public EstadoElevadorInt getEstado() { return estado; }
    public void setEstado(EstadoElevadorInt estado) { this.estado = estado; }
}