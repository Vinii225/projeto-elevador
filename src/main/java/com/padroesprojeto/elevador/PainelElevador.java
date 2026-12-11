package com.padroesprojeto.elevador;

import com.padroesprojeto.elevador.interator.IteradorRequisicao;
import com.padroesprojeto.elevador.interator.ListaRequisicoes;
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
    private final ListaRequisicoes requisicoes;

    private PainelElevador(int totalPavimentos) {
        this.cabine = new Cabine(totalPavimentos);
        this.notificador = new NotificadorEventos();
        this.strategy = new FCFS();
        this.requisicoes = new ListaRequisicoes();
    }

    private final StringBuilder historico = new StringBuilder();
    private final ExportadorCSV exportador = new ExportadorCSV();

    public void registrarHistorico() {

        historico.append(cabine.getAndarAtual()).append(",");
        historico.append(getStatus()).append(",");
        historico.append(cabine.isPortaAberta()).append(",");
        historico.append(cabine.getDestino()).append(",");
        historico.append("\"").append(requisicoes).append("\"");
        historico.append("\n");
    }

    public void exportarHistorico() {
        exportador.exportar(historico.toString());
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
        requisicoes.adicionarIterador(requisicao);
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
        registrarHistorico();
        notifyObservers();
    }

    public void iniciarPercurso() {
        if (requisicoes.estaVazia()) {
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
        requisicoes.removerPorAndar(cabine.getAndarAtual());
        cabine.setEstado(new EstadoParado());
        abrirPorta();
    }

    public void definirAndarInicial(int andar) {cabine.setAndarAtual(andar);}

    public boolean estaVazia() {return requisicoes.estaVazia();}

    public void setStrategy(EscalonamentoInt strategy) {
        this.strategy = strategy;
    }

    public int getAndarAtual() {
        return cabine.getAndarAtual();
    }

    public int getTotalPavimentos() {
        return cabine.getTotalPavimentos();
    }

    public IteradorRequisicao criarItearadorRequisicoes() {
        return requisicoes.criarIterador();
    }

    public String getStatus() {
        return cabine.getEstado().getStatus();
    }

    public boolean isPortaAberta() {
        return cabine.isPortaAberta();
    }


}