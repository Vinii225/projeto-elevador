package com.padroesprojeto.elevador;

import com.padroesprojeto.elevador.command.Botao;
import com.padroesprojeto.elevador.command.SolicitarAndar;
import com.padroesprojeto.elevador.model.Direcao;
import com.padroesprojeto.elevador.model.Requisicao;
import com.padroesprojeto.elevador.model.TipoRequisicao;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class LeitorCSV {

    public String carregarRequisicoes(String nomeArquivo, PainelElevador painel) {
        try (BufferedReader br = abrirArquivo(nomeArquivo)) {
            if (br == null) {
                return "Arquivo '" + nomeArquivo + "' não encontrado na raiz do projeto.";
            }

            br.readLine();
            String linha;
            Botao botao = null;
            int count = 0;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linha.split(",");
                int andar = Integer.parseInt(partes[0].trim());
                TipoRequisicao tipo = TipoRequisicao.valueOf(partes[1].trim().toUpperCase());
                Direcao direcao = partes.length > 2
                        ? Direcao.valueOf(partes[2].trim().toUpperCase())
                        : Direcao.NENHUMA;

                if (partes.length > 3 && !partes[3].trim().isEmpty()) {
                    double peso = Double.parseDouble(partes[3].trim());
                    if (peso > 0) {
                        painel.embarcarPassageiro(peso);
                    }
                }

                Requisicao req = new Requisicao(andar, tipo, direcao);
                SolicitarAndar cmd = new SolicitarAndar(painel, req);

                if (botao == null) {
                    botao = new Botao(cmd);
                } else {
                    botao.setComando(cmd);
                }

                botao.pressionar();
                count++;
            }

            return count + " requisições carregadas do CSV com sucesso!";

        } catch (IOException | IllegalArgumentException e) {
            return "Erro ao ler o CSV: " + e.getMessage();
        }
    }

    private BufferedReader abrirArquivo(String nomeArquivo) throws IOException {
        File arquivoRaiz = new File(nomeArquivo);
        if (arquivoRaiz.exists()) {
            return new BufferedReader(new FileReader(arquivoRaiz, StandardCharsets.UTF_8));
        }
        InputStream stream = getClass().getClassLoader().getResourceAsStream(nomeArquivo);
        if (stream != null) {
            return new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
        }
        return null;
    }
}