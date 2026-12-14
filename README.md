# Central de Comando de Elevador

- **Disciplina:** Padrões de Projeto de Software
- **Curso:** Sistemas para Internet
- **Período:** 5º período, semestre 2026.2
- **Professor:** Alex Sandro da Cunha Rêgo
- **Equipe 2**
  - Vinícius Ares (20242370007)
  - Maria Laura (20242370015)
  - Luana Gabriella (20242370026)

## Descrição

Aplicação de console em Java que simula o controle de um elevador para 10 pavimentos, numerados de 0 a 9. A cabine inicia no térreo, parada e com a porta aberta. O sistema registra chamadas internas e externas, permite escolher entre algoritmos de escalonamento, simula o deslocamento e exporta o histórico para CSV.

A classe `Main` inicializa o Singleton `PainelElevador`, configura SCAN como estratégia inicial, registra os painéis observadores e inicia o `MenuConsole`. Ao iniciar o menu, as requisições de `requisicoes.csv` são carregadas automaticamente.

[Enunciado do projeto](docs/%5BPPS%5D-20262-projeto-elevador.pdf)

## Padrões de projeto

O código implementa sete padrões GoF:

- **Singleton —** `PainelElevador` centraliza o controle do elevador. É inicializado por `PainelElevador.inicializar(int)` e acessado por `getInstance()`.
- **State —** `EstadoElevadorInt` define o comportamento dos estados `EstadoParado`, `EstadoSubindo` e `EstadoDescendo`. Os estados controlam movimentação e operação das portas; abrir a porta durante o movimento lança `IllegalStateException`.
- **Strategy —** `EscalonamentoInt` abstrai a escolha do próximo andar. `FCFS`, `SSTF` e `SCAN` implementam as estratégias selecionáveis pelo menu.
- **Command —** `Botao` executa objetos `ComandoInt`. `SolicitarAndar`, `AbrirPorta` e `FecharPorta` encapsulam ações do painel.
- **Observer —** `NotificadorEventos`, que implementa `SubjectInt`, notifica observadores `ObserverInt`. `PainelInterno` e `PainelExterno` recebem atualizações sobre andar, estado e requisições.
- **Iterator —** `ListaRequisicoes` fornece um `IteradorConcreto` por meio das interfaces `ColetaRequisicoes` e `IteradorRequisicao`, permitindo percorrer as solicitações.
- **Chain of Responsibility —** `ValidadorCarga` encadeia `ValidadorLimitePessoas`, `ValidadorPesoMaximo` e `ValidadorStatusCarga` para validar a carga antes da movimentação e apresentar seu status.

## Mapa de estados do elevador

O diagrama resume os três estados implementados pelo padrão State e suas transições principais.

![Diagrama dos estados Parado, Subindo e Descendo](docs/MapaEstadosElevador.svg)

O [arquivo-fonte Mermaid](docs/MapaEstadosElevador.mmd) e a [imagem vetorial SVG](docs/MapaEstadosElevador.svg) estão disponíveis em `docs/`.

## Regras implementadas

- O total de pavimentos é definido ao criar a cabine e não pode ser alterado depois.
- A cabine inicia no andar 0, parada e com a porta aberta.
- O elevador fecha a porta ao iniciar um percurso e a abre ao chegar ao destino.
- O State impede a abertura da porta enquanto o elevador está subindo ou descendo.
- O Chain bloqueia a movimentação com mais de 8 passageiros ou peso total superior a 600 kg. O status de carga sinaliza alerta a partir de 80% da capacidade (480 kg).
- O SCAN considera o sentido ativo, atende chamadas compatíveis no trajeto e segue até o extremo físico (andar 0 ou último andar) antes de inverter o sentido.
- FCFS atende pela ordem de chegada; SSTF escolhe a requisição com menor distância do andar atual.

**Limitação conhecida:** ao chegar a um pavimento, `PainelElevador` remove todas as requisições daquele andar. Se houver chamadas externas de sentidos diferentes no mesmo pavimento, ambas podem ser removidas juntas, mesmo que uma não tenha sido atendida no sentido solicitado.

## Atendimento dos requisitos do enunciado

### Requisitos funcionais

- **a) Um único elevador parametrizável:** `PainelElevador` usa Singleton para centralizar uma única central de comando. A quantidade de pavimentos é informada ao criar `Cabine`, fica armazenada em um atributo `final` e não pode ser alterada. A inicialização padrão ocorre no andar 0, parado e com a porta aberta.
- **b) Requisições internas:** `MenuConsole` registra destinos internos como `Requisicao` do tipo `INTERNA`. A `ListaRequisicoes` permite manter várias solicitações simultaneamente.
- **c) Botões internos e controle da porta:** `SolicitarAndar`, `AbrirPorta` e `FecharPorta` implementam ações encapsuladas pelo padrão Command. Os andares válidos são 0 até o último pavimento configurado.
- **d) Estado parado:** `EstadoParado` representa o elevador aguardando novas requisições.
- **e) Porta aberta quando parado:** ao chegar, o elevador fica em `EstadoParado` com a porta aberta. O comando de fechamento não deixa o elevador parado com a porta fechada: com requisições pendentes, ele inicia o percurso; sem requisições, a ação é bloqueada.
- **f) Sentido do percurso:** `PainelElevador.iniciarPercurso()` compara o andar atual com o destino e seleciona `EstadoSubindo` ou `EstadoDescendo`.
- **g) Porta fechada ao iniciar o percurso:** o início do percurso chama `alterarPorta(false)` antes de mudar para o estado de subida ou descida.
- **h) Controle automático da porta:** a porta fecha no início do percurso e abre ao chegar ao destino, sem depender de uma ação manual durante o deslocamento.
- **i) Atualização do painel durante o movimento:** `NotificadorEventos` distribui andar, estado e requisições para `PainelInterno` e `PainelExterno` por meio do padrão Observer.
- **j) Chegada ao destino:** `chegar()` remove as requisições atendidas daquele pavimento, muda o estado para `Parado` e abre a porta. A notificação ocorre após a atualização completa do estado.
- **k) Chamadas externas:** `MenuConsole` permite informar o pavimento e a direção (`SUBIR` ou `DESCER`). Essas solicitações são armazenadas como requisições do tipo `EXTERNA`.
- **l) Priorização por sentido:** a estratégia `SCAN` mantém o sentido ativo, atende requisições compatíveis no caminho e só inverte no extremo físico do elevador.
- **m) Algoritmos de escalonamento:** o projeto oferece FCFS, SSTF e SCAN, cada um implementado em uma classe própria.
- **n) Troca em tempo de execução:** `MenuConsole` permite selecionar FCFS, SSTF ou SCAN sem alteração no código da central. O padrão Strategy permite substituir o algoritmo por meio de `setStrategy()`.
- **o) Fim das solicitações:** quando a fila fica vazia, o elevador permanece no pavimento em que terminou, no estado `Parado` e com a porta aberta.
- **p) Requisito adicional:** foi adicionada a validação de carga da cabine. O sistema controla quantidade de passageiros e peso total, bloqueia o movimento acima dos limites e informa alerta a partir de 80% da capacidade. Essa funcionalidade usa o padrão Chain of Responsibility.

### Requisitos não funcionais

- **SOLID e separação de responsabilidades:** movimentação, estados, escalonamento, comandos, notificações, leitura/exportação CSV e validação de carga ficam distribuídos em classes próprias.
- **Encapsulamento:** os dados da cabine e das requisições são privados; o acesso ocorre por métodos de operação e consulta.
- **Tratamento de exceções:** o sistema usa exceções para parâmetros inválidos, tentativa de abrir a porta em movimento, carga excedida e fechamento da porta sem percurso pendente.
- **Reuso de classes:** os estados, comandos, estratégias, validadores e observadores são implementados por interfaces ou abstrações, permitindo substituição e reutilização.
- **Baixo acoplamento:** a central depende das abstrações `SubjectInt`, `ObserverInt`, `EscalonamentoInt`, `EstadoElevadorInt` e `ComandoInt` para as principais variações de comportamento.
- **Padrões de projeto:** são utilizados sete padrões GoF: Singleton, State, Strategy, Command, Observer, Iterator e Chain of Responsibility.
- **Saída pela interface:** as mensagens de console ficam concentradas em `MenuConsole`; as classes de domínio não imprimem diretamente no terminal.
- **Execução demonstrável:** o menu permite registrar chamadas, trocar estratégias, avançar passo a passo, atender a fila, controlar a porta, demonstrar a validação de carga e exportar o histórico.

## Arquivos CSV

### Entrada: `requisicoes.csv`

O arquivo de entrada usa o cabeçalho:

```csv
andar,tipo,direcao,peso
```

Cada linha informa o pavimento, o tipo (`INTERNA` ou `EXTERNA`), o sentido (`SUBIR`, `DESCER` ou `NENHUMA`) e, opcionalmente, o peso do passageiro em kg. `LeitorCSV` procura o arquivo na raiz do projeto e, como alternativa, no classpath.

O arquivo incluído contém chamadas para os andares 1, 3, 7, 8, 2 e 9. A simulação inicia no andar 0 com SCAN. Portanto, esse cenário não reproduz exatamente o exemplo-base do enunciado, que parte do andar 5.

A opção **3** do menu carrega novamente o CSV. Essa ação adiciona as requisições e os pesos às informações já carregadas; não limpa a fila nem a carga atual.

### Saída: `historico_elevador.csv`

A opção **0** exporta o histórico e encerra a aplicação. O arquivo contém andar, estado, situação da porta, destino e requisições pendentes. A exportação sobrescreve o arquivo existente. O histórico é registrado durante as operações de movimentação.

## Estrutura do projeto

```text
projeto-elevador/
├── README.md
├── pom.xml
├── requisicoes.csv
├── historico_elevador.csv
├── docs/
│   ├── [PPS]-20262-projeto-elevador.pdf
│   ├── DiagramaClassesAtual.svg
│   ├── MapaEstadosElevador.mmd
│   ├── MapaEstadosElevador.svg
│   ├── diagramas-extensao/
│   │   ├── class-diagram.svg
│   │   └── class-diagram2.svg
│   └── ideacao.png
└── src/main/java/com/padroesprojeto/elevador/
    ├── ExportadorCSV.java
    ├── LeitorCSV.java
    ├── Main.java
    ├── MenuConsole.java
    ├── PainelElevador.java
    ├── chain/
    │   ├── ValidadorCarga.java
    │   ├── ValidadorLimitePessoas.java
    │   ├── ValidadorPesoMaximo.java
    │   └── ValidadorStatusCarga.java
    ├── command/
    │   ├── AbrirPorta.java
    │   ├── Botao.java
    │   ├── ComandoInt.java
    │   ├── FecharPorta.java
    │   └── SolicitarAndar.java
    ├── interator/
    │   ├── ColetaRequisicoes.java
    │   ├── IteradorConcreto.java
    │   ├── IteradorRequisicao.java
    │   └── ListaRequisicoes.java
    ├── model/
    │   ├── Cabine.java
    │   ├── Direcao.java
    │   ├── Requisicao.java
    │   └── TipoRequisicao.java
    ├── observer/
    │   ├── NotificadorEventos.java
    │   ├── ObserverInt.java
    │   ├── PainelExterno.java
    │   ├── PainelInterno.java
    │   └── SubjectInt.java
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

O diagrama vetorial abaixo reflete os nomes reais das principais classes e interfaces, suas relações e os sete padrões. Métodos auxiliares e alguns atributos foram omitidos para manter a leitura clara.

![Diagrama atual de classes da Central de Comando de Elevador](docs/DiagramaClassesAtual.svg)

### Diagramas gerados pela extensão

Os arquivos em [`docs/diagramas-extensao/`](docs/diagramas-extensao/) são versões auxiliares do diagrama de classes geradas pela extensão da IDE. Eles foram mantidos separados do diagrama principal da entrega para deixar clara a origem de cada artefato:

- [`class-diagram.svg`](docs/diagramas-extensao/class-diagram.svg)
- [`class-diagram2.svg`](docs/diagramas-extensao/class-diagram2.svg)

## Requisitos de qualidade e execução

- As chamadas `System.out.print` e `System.out.println` estão concentradas em `MenuConsole`, a camada de interface com o usuário.
- As regras de estado, escalonamento, notificação e validação de carga estão separadas em classes e interfaces próprias.
- O código usa exceções para sinalizar situações como movimento bloqueado por carga, abertura de porta durante o movimento e parâmetros inválidos.
- **E1:** as requisições iniciais são carregadas automaticamente de `requisicoes.csv` quando o menu é iniciado.
- **E2:** o projeto usa Maven e pode ser compilado a partir da raiz com JDK 21.
- **E3:** o menu permite demonstrar registro de chamadas, troca de estratégia, movimento passo a passo, atendimento da fila, controle da porta e validação da carga. O CSV fornecido é um cenário de demonstração e não é idêntico ao cenário-base do enunciado.

## Como executar

Requisitos: JDK 21 e Maven instalados. Execute os comandos a partir da raiz do projeto:

```bash
mvn clean compile
java -cp target/classes com.padroesprojeto.elevador.Main
```

### Opções do menu

- **1.** Registrar destino interno.
- **2.** Registrar chamada externa com pavimento e direção.
- **3.** Carregar novamente as requisições de `requisicoes.csv`.
- **4.** Selecionar FCFS, SSTF ou SCAN.
- **5.** Avançar um passo da simulação.
- **6.** Atender todas as requisições pendentes.
- **7.** Tentar abrir a porta.
- **8.** Fechar a porta.
- **9.** Embarcar ou desembarcar passageiros.
- **0.** Exportar `historico_elevador.csv` e sair.
