package com.padroesprojeto.elevador;

import com.padroesprojeto.elevador.observer.PainelExterno;
import com.padroesprojeto.elevador.observer.PainelInterno;
import com.padroesprojeto.elevador.strategy.SCAN;

public class Main {

    public static void main(String[] args) {

        PainelElevador.inicializar(10);
        PainelElevador painel = PainelElevador.getInstance();
        painel.setStrategy(new SCAN());
        painel.definirAndarInicial(0);

        PainelInterno painelInterno = new PainelInterno();
        PainelExterno painelTerreo = new PainelExterno(0);
        painel.subscribe(painelInterno);
        painel.subscribe(painelTerreo);

        MenuConsole menu = new MenuConsole(painel, painelInterno, painelTerreo);
        menu.iniciar();
    }
}