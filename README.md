# Central de Comando de Elevador

- **Disciplina:** Padrões de Projeto de Software
- **Curso:** Sistemas para Internet
- **Período:** 5º período, semestre 2026.2
- **Professor:** Alex Sandro da Cunha Rêgo
- **Equipe 2 - (Nome e Matrícula)**
  - Vinícius Ares (20242370007)
  - Maria Laura (20242370015)
  - Luana Gabriella (20242370026)


## Descrição da solução

A central simula um único elevador, com quantidade de pavimentos definida na inicialização. O elevador começa parado no térreo. Os botões da cabina registram destinos e acionam as portas, enquanto os botões dos pavimentos registram chamadas de subida ou descida. A central escolhe a próxima parada conforme a estratégia configurada e informa aos painéis o andar atual, o sentido de deslocamento e as solicitações pendentes.

[Enunciado do projeto](docs/%5BPPS%5D-20262-projeto-elevador.pdf)

## Classes e padrões de projeto

A classe `Main` é o ponto de entrada da aplicação. A `CentralElevador` vai coordenar as requisições, as portas e o movimento. O código atual contém os esboços de Command e Strategy. O diagrama abaixo mostra também os componentes previstos para a implementação.

- **Command** — `Botao` aciona a interface `Comando`. As classes `SolicitarAndar`, `AbrirPorta` e `FecharPorta` representam as ações dos botões.
- **Strategy** — a central vai delegar a escolha da próxima parada à interface `escalonamento`. As classes `fcfs` e `sstf` estão esboçadas, e o SCAN está previsto no diagrama.
- **State** — `EstadoElevador` vai organizar o comportamento da central quando ela estiver parada, subindo ou descendo.
- **Observer** — a central vai notificar `PainelInterno` e `PainelExterno` quando houver atualização.
- **Iterator** — `ListaRequisicoes` vai fornecer um iterador para percorrer as solicitações sem expor sua coleção interna.
- **Chain of Responsibility** — os validadores de porta, peso e emergência vão verificar em sequência se o elevador pode se mover.

## Estrutura do projeto

```text
projeto-elevador/
├── .gitignore
├── README.md
├── pom.xml
├── docs/
│   ├── [PPS]-20262-projeto-elevador.pdf
│   └── ideacao.png
└── src/main/java/com/padroesprojeto/elevador/
    ├── CentralElevador.java
    ├── Main.java
    ├── command/
    │   ├── AbrirPorta.java
    │   ├── Botao.java
    │   ├── Comando.java
    │   ├── FecharPorta.java
    │   └── SolicitarAndar.java
    └── strategy/
        ├── escalonamento.java
        ├── fcfs.java
        └── sstf.java
```

## Diagrama de classes

![Diagrama UML da Central de Elevador com os seis padrões de projeto](docs/Diagrama%20UML%20da%20Central%20de%20Elevador.png)

## Requisitos funcionais

A implementação está em desenvolvimento. Os itens abaixo descrevem como a equipe pretende atender ao enunciado.

- **a.** Configurar a quantidade fixa de pavimentos na criação da central e iniciar o elevador parado no térreo.
- **b.** Registrar múltiplos destinos da cabina na lista de requisições.
- **c.** Disponibilizar botões do térreo (`0`) ao último pavimento e comandos para abrir e fechar a porta.
- **d–e.** Aguardar solicitações no estado parado, com a porta aberta.
- **f–h.** Escolher o sentido com base no andar atual e no destino, fechar a porta automaticamente antes do movimento e abri-la na chegada.
- **i–j.** Atualizar os painéis a cada mudança de andar ou estado. Na chegada, remover a solicitação atendida e exibir a lista atualizada.
- **k.** Registrar chamadas externas com o pavimento de origem e o sentido solicitado.
- **l–n.** Selecionar a estratégia por configuração ou em tempo de execução. O FCFS atende pela ordem de chegada, o SSTF escolhe a requisição mais próxima e o SCAN atende as solicitações no caminho até o extremo do sentido atual antes de inverter.
- **o.** Permanecer no último pavimento atendido quando a lista ficar vazia.
- **p.** Validar sobrecarga e condição de emergência antes da partida, usando a cadeia de validadores prevista no diagrama.

## Requisitos de qualidade e execução

O enunciado pede pelo menos cinco padrões implementados, além de encapsulamento, princípios SOLID, reuso, baixo acoplamento e tratamento de exceções. A atualização dos painéis via Observer é a solução prevista para substituir as mensagens provisórias com `System.out.println()`.

- **E1.** Carregar automaticamente a configuração e as requisições iniciais por CSV. A leitura e os arquivos de cenário estão pendentes.
- **E2.** Compilar e executar a partir da raiz com JDK 17 e Maven.
- **E3.** Demonstrar as estratégias com o mesmo cenário. O exemplo do enunciado usa 10 pavimentos, começa no andar 5 com a porta aberta e inclui destinos internos para 1 e 8 e chamadas externas em 3 (subida) e 7 (descida). A simulação desse cenário ainda está pendente.

## Como executar

Na raiz do projeto, execute os comandos abaixo em ordem. Rode o segundo após a compilação concluir com sucesso.

```bash
mvn clean compile
java -cp target/classes com.padroesprojeto.elevador.Main
```

**Estado atual** — Uma compilação limpa ainda falha por referências a tipos indefinidos, como `strategy`, `painel` e `comando`. A classe `Main` ainda é um ponto de entrada provisório.
