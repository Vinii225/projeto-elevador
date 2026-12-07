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

O projeto simula o controle de um elevador e está em desenvolvimento. Atualmente, `PainelElevador` mantém o andar, a porta, o estado e as requisições. A classe `Main` cria uma requisição interna para o terceiro andar e executa a movimentação usando a estratégia FCFS.

[Enunciado do projeto](docs/%5BPPS%5D-20262-projeto-elevador.pdf)

## Classes e padrões de projeto

A classe `Main` inicia a demonstração, e `PainelElevador` controla os dados e as operações do elevador. No pacote `model`, `Requisicao` representa uma chamada, enquanto `TipoRequisicao` e `Direcao` identificam seu tipo e sentido.

- **Command** — `Botao` executa um `ComandoInt`. `SolicitarAndar`, `AbrirPorta` e `FecharPorta` encaminham as ações ao painel.
- **Strategy** — `EscalonamentoInt` define a escolha do próximo andar. `FCFS` seleciona a primeira requisição. `SSTF` e `SCAN` ainda precisam ser implementados, assim como a seleção da estratégia.
- **State** — `EstadoElevadorInt`, `EstadoParado`, `EstadoSubindo` e `EstadoDescendo` definem o comportamento do painel em cada estado.
- **Observer** — `ObserverInt`, `PainelInterno` e `PainelExterno` estão definidos. A ligação para receber atualizações do elevador ainda está pendente.
- **Iterator** — previsto no diagrama para percorrer as requisições.
- **Chain of Responsibility** — prevista no diagrama para as validações de porta, peso e emergência.

## Estrutura do projeto

```text
projeto-elevador/
├── .gitignore
├── README.md
├── pom.xml
├── docs/
│   ├── [PPS]-20262-projeto-elevador.pdf
│   ├── DiagramaUML.png
│   └── ideacao.png
└── src/main/java/com/padroesprojeto/elevador/
    ├── Main.java
    ├── PainelElevador.java
    ├── command/
    │   ├── AbrirPorta.java
    │   ├── Botao.java
    │   ├── ComandoInt.java
    │   ├── FecharPorta.java
    │   └── SolicitarAndar.java
    ├── model/
    │   ├── Direcao.java
    │   ├── Requisicao.java
    │   └── TipoRequisicao.java
    ├── observer/
    │   ├── ObserverInt.java
    │   ├── PainelExterno.java
    │   └── PainelInterno.java
    ├── state/
    │   ├── EstadoDescendo.java
    │   ├── EstadoElevadorInt.java
    │   ├── EstadoParado.java
    │   └── EstadoSubindo.java
    └── strategy/
        ├── EscalonamentoInt.java
        ├── FCFS.java
        ├── SCAN.java
        └── SSTF.java
```

## Diagrama de classes

O diagrama representa a arquitetura planejada e inclui componentes ainda em desenvolvimento.

![Diagrama UML da Central de Elevador com os seis padrões de projeto](docs/DiagramaUML.png)

## Requisitos funcionais

A implementação está em desenvolvimento. Os itens abaixo descrevem os requisitos do enunciado e a solução planejada.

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
- **E2.** Compilar e executar a partir da raiz com JDK 21 e Maven.
- **E3.** Demonstrar as estratégias com o mesmo cenário. O exemplo do enunciado usa 10 pavimentos, começa no andar 5 com a porta aberta e inclui destinos internos para 1 e 8 e chamadas externas em 3 (subida) e 7 (descida). A simulação desse cenário ainda está pendente.

## Como executar

Com JDK 21 e Maven instalados, execute os comandos abaixo na raiz do projeto. A demonstração atual cria uma solicitação interna para o terceiro andar e imprime o andar, o estado e a situação da porta a cada passo.

```bash
mvn clean compile
java -cp target/classes com.padroesprojeto.elevador.Main
```
