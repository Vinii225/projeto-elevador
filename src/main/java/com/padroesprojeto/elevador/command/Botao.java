package com.padroesprojeto.elevador.command;

import lombok.Setter;

@Setter 
public class Botao {
    private comando Comando;

    public void pressionar() {
        System.out.println("pressionado");
    }
}
