package com.padroesprojeto.elevador.model;

public class    Requisicao {
    private final int andar;
    private final TipoRequisicao tipo;
    private final Direcao direcao;

    public Requisicao(int andar, TipoRequisicao tipo, Direcao direcao) {
        this.andar = andar;
        this.tipo = tipo;
        this.direcao = direcao;
    }

    public int getAndar() {
        return andar;
    }

    public TipoRequisicao getTipo() {
        return tipo;
    }

    public Direcao getDirecao() {
        return direcao;
    }

    @Override
    public String toString() {
        // Info: eis que vc n curte emoji mas aqui faz sentido colocar...
        if (direcao == Direcao.SUBIR) {
            return andar + "↑";
        } else if (direcao == Direcao.DESCER) {
            return andar + "↓";
        }
        return String.valueOf(andar);
    }
}
