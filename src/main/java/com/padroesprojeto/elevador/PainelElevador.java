package com.padroesprojeto.elevador;

import java.util.ArrayList;
import java.util.List;

import com.padroesprojeto.elevador.model.Cabine;
import com.padroesprojeto.elevador.model.Requisicao;
import com.padroesprojeto.elevador.observer.NotificadorEventos;
import com.padroesprojeto.elevador.observer.ObserverInt;
import com.padroesprojeto.elevador.observer.SubjectInt;
import com.padroesprojeto.elevador.state.EstadoDescendo;
import com.padroesprojeto.elevador.state.EstadoParado;
import com.padroesprojeto.elevador.state.EstadoSubindo;
import com.padroesprojeto.elevador.strategy.EscalonamentoInt;
import com.padroesprojeto.elevador.strategy.FCFS;

public class PainelElevador {

    private static PainelElevador instancia;

    private final Cabine cabine;
    private final SubjectInt notificador;
    private EscalonamentoInt strategy;
    private final List<Requisicao> requisicoes;

    private PainelElevador(int totalPavimentos) {
        this.cabine = new Cabine(totalPavimentos);
        this.notificador = new NotificadorEventos();
        this.strategy = new FCFS();
        this.requisicoes = new ArrayList<>();
    }

    public static synchronized void inicializar(int totalPavimentos) {
        if (instancia != null) {
            throw new IllegalStateException("O PainelElevador já foi inicializado.");
        }
        instancia = new PainelElevador(totalPavimentos);
    }

    public static PainelElevador getInstance() {
        if (instancia == null) {
            throw new IllegalStateException("Inicialize o PainelElevador antes de usar.");
        }
        return instancia;
    }

    public void subscribe(ObserverInt observer) {
        notificador.subscribe(observer);
        observer.update(cabine.getAndarAtual(), getStatus(), requisicoes.toString());
    }

    public void unsubscribe(ObserverInt observer) {
        notificador.unsubscribe(observer);
    }

    private void notifyObservers() {
        notificador.notifyObservers(cabine.getAndarAtual(), getStatus(), requisicoes.toString());
    }

    public void solicitar(Requisicao requisicao) {
        requisicoes.add(requisicao);
        notifyObservers();
    }

    public void abrirPorta() {
        cabine.getEstado().abrirPorta(this);
        notifyObservers();
    }

    public void fecharPorta() {
        cabine.getEstado().fecharPorta(this);
        notifyObservers();
    }

    public void alterarPorta(boolean aberta) {
        cabine.setPortaAberta(aberta);
    }

    public void movimentar() {
        cabine.getEstado().movimentar(this);
        notifyObservers();
    }

    public void iniciarPercurso() {
        if (requisicoes.isEmpty()) {
            return;
        }

        int proximo = strategy.proximoAndar(this);
        cabine.setDestino(proximo);
        fecharPorta();

        if (proximo > cabine.getAndarAtual()) {
            cabine.setEstado(new EstadoSubindo());
        } else if (proximo < cabine.getAndarAtual()) {
            cabine.setEstado(new EstadoDescendo());
        } else {
            chegar();
        }
        notifyObservers();
    }

    public void avancar(int sentido) {
        cabine.setAndarAtual(cabine.getAndarAtual() + sentido);

        if (cabine.getAndarAtual() == cabine.getDestino()) {
            chegar();
        }
        notifyObservers();
    }

    private void chegar() {
        requisicoes.removeIf(r -> r.getAndar() == cabine.getAndarAtual());
        cabine.setEstado(new EstadoParado());
        abrirPorta();
    }

    public void setStrategy(EscalonamentoInt strategy) {
        this.strategy = strategy;
    }

    public int getAndarAtual() {
        return cabine.getAndarAtual();
    }

    public int getTotalPavimentos() {
        return cabine.getTotalPavimentos();
    }

    public List<Requisicao> getRequisicoes() {
        return requisicoes;
    }

    public String getStatus() {
        return cabine.getEstado().getStatus();
    }

    public boolean isPortaAberta() {
        return cabine.isPortaAberta();
    }
}