<h1 align="center">LDTS_t05g04 – Foralands</h1>

Foralands é um jogo roguelike/survival 2D desenvolvido em Java, inspirado no jogo *Forager*. A navegação e renderização do ambiente são feitas em modo de texto através da biblioteca Lanterna.

Nesta primeira fase, o objetivo principal foi estabelecer uma arquitetura sólida, modular e escalável que prepara o nosso projeto para expansão futura com diversas funcionalidades que queremos implementar.

><p align="center">
>This project was developed by Afonso Cabral (up202405418@up.pt), Henrique Pereira (up202404170@up.pt) and Pedro Monteiro (up202405590@up.pt) for LDTS 2025/2026
></p>

## Table of Contents
- [Controls](#controls)
- [Funcionalidades Implementadas](#funcionalidades-implementadas)
- [Funcionalidades Planeadas](#funcionalidades-planeadas)
- [Design Arquitetural](#design-arquitetural)
    - [Model-View-Controller (MVC)](#padrão-arquitetural-model-view-controller-mvc)
    - [State Pattern](#design-pattern-state-pattern)
- [Preparação para o Escalonamento](#preparação-para-o-escalonamento)
- [Code Smells](#code-smells)
- [Testing](#testing)
- [Auto-Avaliação](#auto-avaliação)

---

## Controls

| Key | Action |
| :---: | :--- |
| **W** | Move o jogador para **Cima** |
| **A** | Move o jogador para a **Esquerda** |
| **S** | Move o jogador para **Baixo** |
| **D** | Move o jogador para a **Direita** |
| **ESC** | Sair do jogo / Retornar ao menu |

---

## Funcionalidades Implementadas

* **Arquitetura Sólida:** Implementação do padrão arquitetural MVC (Model-View-Controller) integrado com o State Pattern.
* **Mundo do Jogo:** Renderização da Ilha, do herói e de elementos como árvores utilizando caractéres e cores personalizadas.
* **Movimento:** Sistema de input fluido que permite a movimentação em quatro direções.
* **Lógica de Jogo:** Sistema de colisões que impede o herói de atravessar obstáculos ou sair dos limites do mapa.

---

## Funcionalidades Planeadas

* **Inventário e Economia:** Sistema de Inventário, recolha de recursos e compra de ferramentas e itens como poções numa loja.
* **Exploração:** Navegação entre diferentes ilhas e *dungeons* utilizando um barco ou portais.
* **Sistema de Missões:** O progresso do jogo será feita através de um sistema de missões que surgem à medida que o jogador progride. A conclusão destes objetivos dará oportunidade para desbloquear novas ilhas e dungeons.
* **Monstros:** Implementação de inimigos com comportamento básico dentro das *dungeons*.
* **Mecânicas RPG:** Sistema de combate e de atributos do jogador.

---

## Design Arquitetural

<p align="center">
  <img src="docs/uml/Foralands_UML.png" alt="Diagrama UML" />
</p>

### Padrão Arquitetural: Model-View-Controller (MVC)

A estrutura base do projeto segue o padrão MVC , comum em jogos com *Graphical User Interfaces (GUI)*. Esta separação permite testar cada componente isoladamente e facilita a manutenção e expansão futura

<p align="center">
  <img src="docs/uml/Foralands_MVC.png" alt="Diagrama UML" />
</p>


* **Model:** Classes simples que apenas guardam dados (`Hero`, `Tree`, `Island`). Podem conter alguma lógica de jogo e regras.
* **Controller:** Classes que gerem/chamam a lógica e input (`HeroController`, `IslandController`). Alteram o estado dos Modelos.
* **View:** Classes responsáveis apenas por desenhar no ecrã (`HeroViewer`, `IslandViewer`), dependendo da interface `GUI`.


---

### Design Pattern: State Pattern

#### O Problema
Durante o desenvolvimento, tornou-se claro que o jogo necessitava de múltiplos modos de funcionamento: **Jogo** (Gameplay) e, futuramente, **Menu**, **Inventário** ou **Game Over**.
Sem uma estrutura pensada, a gestão destes modos ficaria concentrada num único loop principal de condicionais. Esta abordagem violaria o **Single Responsibility Principle** e criaria um código difícil de manter.

#### A Solução
Aplicámos o **State Pattern** para encapsular cada modo de jogo num objeto independente.
Criámos uma classe abstrata `State<T>` que define o comportamento genérico. Cada estado concreto (`GameState`, `MenuState`) agrupa o seu próprio Modelo, Controlador e Visualizador.

Desta forma, o loop principal do jogo (`Game.java`) não precisa de saber qual estado está ativo. Ele apenas a executa através do método `state.step()`.

<p align="center">
  <img src="docs/uml/Foralands_state.png" alt="State Pattern Example" />
</p>

#### Implementação
O seguinte conjunto de classes demonstra a concretização do padrão:

* **`State<T>`** (`src/main/java/com/foralands/states/State.java`): Classe abstrata que gere a execução entre Controller e Viewer.
* **`GameState`** (`src/main/java/com/foralands/states/GameState.java`): Estado principal do ciclo do jogo. Instancia o `IslandController` e o `GameViewer`.


#### Consequências

**Vantagens:**
* **Extensibilidade:** Adicionar um novo ecrã (ex: "Loja") implica apenas criar uma nova classe `ShopState`, sem tocar no código do Game ou dos outros estados.
* **Organização:** Respeita o *Open/Closed Principle* e o jogo fica aberto para novos estados, mas fechado para modificação da lógica.
* **Coerência:** Cada estado gere apenas as suas próprias regras e inputs.

**Desvantagens:**
* Aumento do número de classes no projeto, o que exige uma estrutura de pacotes bem organizada para evitar confusão.
* Foi necessário pensar durante algum tempo sobre a estrutura inicial de forma a tornar-se escalável e segura.

---

## Preparação para o Escalonamento

Desde as fases iniciais do projeto, tivemos em especial atenção a modularização da arquitetura, garantindo que o código fosse facilmente extensível e sustentável.

A estrutura do projeto segue uma separação clara entre **Model**, **View** e **Control**. A organização em pastas (`model`, `view`, `control`, `gui`, `states`) reforça esta modularidade.

Por exemplo, a adição de novos elementos ao jogo (como monstros) pode ser realizada criando classes dentro de `model.game.elements` acompanhadas dos respetivos Viewers e Controllers, sem necessidade de alterar a estrutura existente.

Esta abordagem facilita:
1.  **Escalonamento:** Introdução de novos módulos (novas mecânicas, novos mapas).
2.  **Substituição:** Possibilidade de trocar componentes independentes, como substituir o sistema de GUI (Lanterna) por outra biblioteca.
3.  **Reutilização:** A lógica principal pode ser reutilizada, uma vez que o controlador geral atribui responsabilidades a subcontroladores especializados (ex.: `HeroController`, `IslandController`).

---

## Code Smells 

Durante o desenvolvimento, identificámos e analisámos os seguintes *Code Smells*:

### Object-Oriented Abusers (Switch Statements)
*  Existem cadeias de `if/else` ou `switch` nos Controladores e noutras classes para detetar o input do jogador (`UP`, `DOWN`, `QUIT`).
*  Para a complexidade atual, esta solução é simples e legível. No entanto, se o número de comandos crescer, planeamos refatorizar para o Command Pattern.

---

## Testing

A estratégia de testes focou-se em garantir a robustez da lógica central e a proteção contra regressões.

* **Ferramentas:** JUnit 5, Mockito e Jqwik.
* **Unit Testing:** Testes unitários para garantir a criação correta de objetos.
* **Mocking:** Utilização do Mockito para testar os Controladores (`HeroControllerTest`) e Viewers, isolando-os.
* **Property-Based Testing:** Utilização do Jqwik para testar invariantes.

> **Screenshot do Coverage Report:**

<p align="center">
  <img src="docs/uml/Foraland_tests.png" alt="Test Coverage" />
</p>

---

## Auto-Avaliação

| Membro | Contribuição |
| :--- | :---: |
| **Afonso Cabral** | 33% |
| **Henrique Pereira** | 33% |
| **Pedro Monteiro** | 33% |
