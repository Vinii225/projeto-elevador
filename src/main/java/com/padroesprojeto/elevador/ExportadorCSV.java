
package com.padroesprojeto.elevador;

import java.io.FileWriter;
import java.io.IOException;

public class ExportadorCSV {

    public void exportar(String conteudo) {

        try {
            FileWriter arquivo = new FileWriter("historico_elevador.csv");

            arquivo.write("Andar,Estado,Porta Aberta,Destino,Requisicoes\n");
            arquivo.write(conteudo);

            arquivo.close();

            System.out.println("Histórico exportado com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao exportar o histórico.");
        }
    }
}
