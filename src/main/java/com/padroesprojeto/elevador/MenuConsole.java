package com.padroesprojeto.elevador;

import com.padroesprojeto.elevador.command.*;
import com.padroesprojeto.elevador.model.*;
import com.padroesprojeto.elevador.observer.*;
import com.padroesprojeto.elevador.strategy.*;

import java.util.Scanner;

public class MenuConsole {

    private final PainelElevador painel;
    private final PainelInterno painelInterno;
    private final PainelExterno painelExterno;
    private final Botao botao;
    private final LeitorCSV leitorCSV;
    private final Scanner scanner;
    private String estrategiaAtual = "SCAN";

    public MenuConsole(PainelElevador painel, PainelInterno painelInterno, PainelExterno painelExterno) {
        this.painel = painel;
        this.painelInterno = painelInterno;
        this.painelExterno = painelExterno;
        this.botao = new Botao(new AbrirPorta(painel));
        this.leitorCSV = new LeitorCSV();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {

        System.out.println("[INICIALIZAÇÃO] " + leitorCSV.carregarRequisicoes("requisicoes.csv", painel));
        int opcao = -1;

        while (opcao != 0) {
            exibirPainel();
            exibirOpcoes();

            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Digite apenas números.");
                continue;
            }
            opcao = scanner.nextInt();
            processarOpcao(opcao);
        }

        scanner.close();
    }

    private void processarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> solicitarInterno();
            case 2 -> solicitarExterno();
            case 3 -> System.out.println(leitorCSV.carregarRequisicoes("requisicoes.csv", painel));
            case 4 -> trocarEstrategia();
            case 5 -> moverUmPasso();
            case 6 -> atenderTodas();
            case 7 -> tentarAbrirPorta();
            case 8 -> fecharPorta();
            case 9 -> gerenciarPassageiros();
            case 0 -> {
                System.out.println(painel.exportarHistorico());
                System.out.println("Simulação encerrada.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    private void solicitarInterno() {
        System.out.print("Qual andar você gostaria de ir? (0 a 9): ");
        int andar = scanner.nextInt();
        if (andarValido(andar)) {
            Requisicao req = new Requisicao(andar, TipoRequisicao.INTERNA, Direcao.NENHUMA);
            botao.setComando(new SolicitarAndar(painel, req));
            botao.pressionar();
        }
    }

    private void solicitarExterno() {
        System.out.print("Em qual andar você está? (0 a 9): ");
        int andar = scanner.nextInt();
        if (andarValido(andar)) {
            System.out.print("Direção (1 - SUBIR | 2 - DESCER): ");
            Direcao direcao = (scanner.nextInt() == 1) ? Direcao.SUBIR : Direcao.DESCER;

            Requisicao req = new Requisicao(andar, TipoRequisicao.EXTERNA, direcao);
            botao.setComando(new SolicitarAndar(painel, req));
            botao.pressionar();
        }
    }

    private void trocarEstrategia() {
        System.out.println("Escolha a estratégia: 1 - FCFS | 2 - SSTF | 3 - SCAN");
        switch (scanner.nextInt()) {
            case 1 -> {
                painel.setStrategy(new FCFS());
                estrategiaAtual = "FCFS";
            }
            case 2 -> {
                painel.setStrategy(new SSTF());
                estrategiaAtual = "SSTF";
            }
            case 3 -> {
                painel.setStrategy(new SCAN());
                estrategiaAtual = "SCAN";
            }
            default -> System.out.println("Opção inválida.");
        }
        System.out.println("Estratégia alterada para: " + estrategiaAtual);
    }

    private void moverUmPasso() {
        if (painel.estaVazia()) {
            System.out.println("Nenhuma requisição na fila.");
            return;
        }
        try {
            painel.movimentar();
        } catch (IllegalStateException e) {
            System.out.println("[BLOQUEADO PELO CHAIN/STATE]: " + e.getMessage());
        }
    }

    private void atenderTodas() {
        if (painel.estaVazia()) {
            System.out.println("Nenhuma requisição na fila.");
            return;
        }
        try {
            while (!painel.estaVazia()) {
                painel.movimentar();
                exibirPainel();
            }
        } catch (IllegalStateException e) {
            System.out.println("[BLOQUEADO PELO CHAIN/STATE]: " + e.getMessage());
        }
    }

    private void tentarAbrirPorta() {
        try {
            botao.setComando(new AbrirPorta(painel));
            botao.pressionar();
            System.out.println("Porta aberta.");
        } catch (IllegalStateException e) {
            System.out.println("[BLOQUEADO PELO STATE]: " + e.getMessage());
        }
    }

    private void fecharPorta() {
        try {
            botao.setComando(new FecharPorta(painel));
            botao.pressionar();
            System.out.println("Comando de fechamento executado.");
        } catch (IllegalStateException e) {
            System.out.println("[BLOQUEADO PELO STATE]: " + e.getMessage());
        }
    }

    private void gerenciarPassageiros() {
        System.out.println("Status atual: " + painel.getResumoCarga());
        System.out.println("1 - Embarcar passageiro (informar peso em kg)");
        System.out.println("2 - Desembarcar último passageiro");
        System.out.println("3 - Desembarcar todos os passageiros");
        System.out.print("Escolha: ");
        int acao = scanner.nextInt();

        switch (acao) {
            case 1 -> {
                System.out.print("Peso do passageiro (kg): ");
                double peso = scanner.nextDouble();
                try {
                    painel.embarcarPassageiro(peso);
                    System.out.println("Passageiro embarcado! " + painel.getResumoCarga());
                } catch (IllegalArgumentException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
            case 2 -> {
                painel.desembarcarUltimo();
                System.out.println("Último passageiro desembarcou. " + painel.getResumoCarga());
            }
            case 3 -> {
                painel.desembarcarTodos();
                System.out.println("Cabina vazia. " + painel.getResumoCarga());
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    private boolean andarValido(int andar) {
        if (andar < 0 || andar >= painel.getTotalPavimentos()) {
            System.out.println("Andar inválido! Escolha entre 0 e " + (painel.getTotalPavimentos() - 1) + ".");
            return false;
        }
        return true;
    }

    private void exibirPainel() {
        System.out.println("\n==================================================");
        System.out.println("Estratégia: " + estrategiaAtual + " | Porta: " + (painel.isPortaAberta() ? "ABERTA" : "FECHADA"));
        System.out.println("Carga (Chain): " + painel.getResumoCarga());
        System.out.println("[INTERNO] " + painelInterno.exibir());
        System.out.println("[EXTERNO] " + painelExterno.exibir());
        System.out.println("==================================================");
    }

    private void exibirOpcoes() {
        System.out.println("\n--- MENU DO ELEVADOR ---");
        System.out.println("1. [Interno] Escolher andar de destino");
        System.out.println("2. [Externo] Chamar elevador em um andar");
        System.out.println("3. [CSV] Carregar requisições do arquivo (requisicoes.csv)");
        System.out.println("4. [Strategy] Trocar algoritmo (FCFS / SSTF / SCAN)");
        System.out.println("5. [Simular] Mover 1 passo (testar porta em movimento)");
        System.out.println("6. [Simular] Atender todas as requisições da fila");
        System.out.println("7. [Porta] Abrir porta (testa bloqueio do State)");
        System.out.println("8. [Porta] Fechar porta");
        System.out.println("9. [Chain] Embarcar / Desembarcar passageiros (Cálculo de Peso)");
        System.out.println("0. Exportar histórico CSV e Sair");
        System.out.print("Escolha uma opção: ");
    }
}
