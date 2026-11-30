# space-invaders-oop

Jogo **Space Invaders** em **Java** com interface gráfica **Swing**, desenvolvido como projeto final da disciplina **Programação Orientada a Objetos (POO)** da UFPA, ministrada pelo professor Bruno Merlin.

> **Status:** em desenvolvimento. O andamento, etapa por etapa, está nas [issues do repositório](https://github.com/prfs91/space-invaders-oop/issues).

## Por que "oop"?

**OOP** é a sigla de *Object-Oriented Programming*, Programação Orientada a Objetos em inglês. O nome resume a proposta: um jogo construído para pôr em prática os conceitos da disciplina.

## A ideia do jogo

Extraterrestres (ETs) saem das naves espaciais no topo da tela querendo invadir a Terra. O jogador controla a nave espacial, no fundo da tela, e precisa eliminar os ETs com mísseis antes que algum deles chegue à Terra, desviando das bombas que eles soltam.

Regras do enunciado:

- A tela tem tamanho fixo de **800 x 600 px**, com um cabeçalho de 60 px que mostra o placar e o nível.
- Cada nível começa com **4 linhas de 12 ETs**, que andam juntos de um lado para o outro e descem 50 px sempre que chegam a uma borda.
- Em 30% das vezes que um ET se desloca, ele solta uma bomba.
- A nave anda 30 px para a esquerda ou para a direita com as setas do teclado e dispara mísseis com a tecla **espaço**.
- O jogo roda em ciclos de 100 ms e pode ser pausado e retomado com a tecla **P**.
- Um míssil que encosta num ET elimina o ET e soma ponto no placar.
- Uma bomba que atinge a nave, ou um ET que alcança a altura da nave, encerra o jogo.
- Eliminados todos os ETs, o jogo passa de nível: no nível 1 os ETs andam a cada 10 ciclos, e eles ficam mais rápidos a cada nível, até andarem a cada ciclo no nível 9.
- No fim do jogo aparece o **PlacarBoard**, com os 10 melhores jogos e o nome de cada jogador, gravado em arquivo.

## Proposta técnica

- Java puro, sem bibliotecas externas, com interface gráfica Swing.
- Conceitos da disciplina que o projeto vai aplicar: classes e encapsulamento, herança e classes abstratas, interfaces, polimorfismo, programação por eventos (inclusive eventos próprios), threads, exceções, streams e serialização.

## Ambiente de desenvolvimento

Para trabalhar no projeto você vai precisar de:

- **JDK** 21 ou 25 (LTS)
- **Visual Studio Code** com a extensão **Extension Pack for Java**
- **Git**

O passo a passo para instalar os programas e as extensões, clonar o repositório e configurar o Git está em [docs/CONFIGURACAO_DO_AMBIENTE.md](docs/CONFIGURACAO_DO_AMBIENTE.md). Os programas e as extensões também estão listados em [requirements.txt](requirements.txt).

## Autoria

Desenvolvido por [prfs91](https://github.com/prfs91) para a disciplina de Programação Orientada a Objetos.