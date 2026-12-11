package com.padroesprojeto.elevador;

import java.io.FileWriter;
import java.io.IOException;

public class ExportadorCSV {

    private final StringBuilder historico = new StringBuilder();

    public void registrar(int andarAtual, String status, boolean portaAberta, int destino, String requisicoes) {
        historico.append(andarAtual).append(",")
                .append(status).append(",")
                .append(portaAberta).append(",")
                .append(destino).append(",")
                .append("\"").append(requisicoes).append("\"")
                .append("\n");
    }

    public String exportar() {
        try (FileWriter arquivo = new FileWriter("historico_elevador.csv")) {
            arquivo.write("Andar,Estado,Porta Aberta,Destino,Requisicoes\n");
            arquivo.write(historico.toString());
            return "Histórico exportado com sucesso!";
        } catch (IOException e) {
            return "Erro ao exportar o histórico: " + e.getMessage();
        }
    }
}