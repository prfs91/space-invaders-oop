# Configuração do ambiente

Este manual explica como preparar uma máquina para desenvolver o **space-invaders-oop** no VS Code: os programas, as extensões, como clonar e abrir o projeto, como configurar o Git e como compilar e executar o jogo.

> Diferente do Eclipse, o VS Code não cria projeto Java nem pastas sozinho: ele abre uma pasta, e a configuração fica nos arquivos de `.vscode/`: `settings.json` (código-fonte em `src/`, arquivos compilados em `bin/`, que o Git ignora), `launch.json` (execução com F5) e `tasks.json` (tarefas de compilar e executar).

## Sumário

1. [Programas](#1-programas)
2. [Extensões do VS Code](#2-extensões-do-vs-code)
3. [Clonar e abrir o projeto](#3-clonar-e-abrir-o-projeto)
4. [Configurar o Git](#4-configurar-o-git)
5. [Compilar e executar](#5-compilar-e-executar)
6. [Problemas comuns](#6-problemas-comuns)

## 1. Programas

Instale antes, fora do VS Code. Eles não são instalados pelo `requirements.txt`.

| Programa | Para quê | Versão |
|---|---|---|
| JDK (Java Development Kit) | `javac` compila e `java` executa o jogo | 21 ou 25 (LTS) |
| Visual Studio Code | editor do projeto | atual |
| Git | versionamento e envio ao GitHub | 2.30 ou mais nova |

### Linux (Ubuntu/Debian)

```bash
sudo apt update
sudo apt install openjdk-21-jdk git
sudo snap install code --classic
```

### Windows (PowerShell)

```powershell
winget install EclipseAdoptium.Temurin.21.JDK
winget install Git.Git
winget install Microsoft.VisualStudioCode
```

O Git para Windows também instala o **Git Bash**, um terminal com os comandos do Linux.

### macOS (Homebrew)

```bash
brew install --cask temurin@21
brew install git
brew install --cask visual-studio-code
```

### Conferir a instalação

Feche e abra o terminal e rode:

```bash
java -version
javac -version
git --version
code --version
```

Cada comando deve responder com a versão instalada.

## 2. Extensões do VS Code

| Extensão | ID | Para quê | Uso |
|---|---|---|---|
| Extension Pack for Java (Microsoft) | `vscjava.vscode-java-pack` | linguagem Java, depurador e painel Java Projects | obrigatória |
| GitHub Pull Requests (GitHub) | `github.vscode-pull-request-github` | issues e pull requests dentro do VS Code | recomendada |
| Markdown Preview Mermaid Support (Matt Bierner) | `bierner.markdown-mermaid` | mostra os diagramas Mermaid da documentação | recomendada |
| Portuguese (Brazil) Language Pack (Microsoft) | `ms-ceintl.vscode-language-pack-pt-br` | VS Code em português | opcional |

O Extension Pack for Java já instala junto as extensões de que precisa (suporte à linguagem da Red Hat, depurador e outras). Não é preciso instalá-las separadamente.

### Jeito 1: pelas recomendações do projeto (mais simples)

O arquivo `.vscode/extensions.json` recomenda as extensões acima. Ao abrir a pasta, o VS Code pergunta se você quer instalá-las: clique em **Instalar**. Se o aviso não aparecer:

1. `Ctrl+Shift+P` → **Extensões: Mostrar Extensões Recomendadas**.
2. Na seção **Recomendações do espaço de trabalho**, clique no ícone de nuvem ("Instalar Extensões Recomendadas do Espaço de Trabalho").

### Jeito 2: pelo `requirements.txt`, no terminal do VS Code

No `requirements.txt`, as linhas com `#` são informativas e as linhas sem `#` são os IDs das extensões. Abra o terminal integrado (`` Ctrl+` ``) na pasta do projeto:

Linux, macOS e Git Bash:

```bash
grep -v '^#' requirements.txt | grep -v '^$' | xargs -L1 code --install-extension
```

Windows (PowerShell):

```powershell
Get-Content requirements.txt | Where-Object { $_ -and -not $_.StartsWith('#') } | ForEach-Object { code --install-extension $_ }
```

Se o VS Code usa um **perfil** (o ícone da engrenagem, no canto inferior esquerdo, mostra uma sigla), o terminal instala no perfil padrão. Informe o perfil com `--profile`:

```bash
grep -v '^#' requirements.txt | grep -v '^$' | xargs -L1 code --profile "NOME DO PERFIL" --install-extension
```

### Jeito 3: manualmente

Abra a aba **Extensões** (`Ctrl+Shift+X`), busque pelo ID da tabela e clique em **Instalar**.

### Conferir

Na busca da aba Extensões, digite `@installed`: as extensões da tabela devem aparecer.

## 3. Clonar e abrir o projeto

### Pelo VS Code

1. `Ctrl+Shift+P` → **Git: Clonar**.
2. Informe a URL `https://github.com/prfs91/space-invaders-oop.git`.
3. Escolha a pasta onde o projeto vai ficar e clique em **Abrir** quando o VS Code perguntar.

### Pelo terminal

```bash
git clone https://github.com/prfs91/space-invaders-oop.git
cd space-invaders-oop
code .
```

### Confiar na pasta

Na primeira vez, o VS Code abre a pasta em **Modo Restrito**. Na faixa do topo, clique em **Gerenciar** → **Confiar**. Sem isso, as extensões, o depurador e as tarefas ficam desligados.

## 4. Configurar o Git

Rode dentro da pasta do projeto:

```bash
git config user.name "seu-usuario-do-github"
git config user.email "ID+usuario@users.noreply.github.com"
```

- Use o e-mail **noreply** do GitHub (em **Settings → Emails**, opção *Keep my email addresses private*), para o seu e-mail pessoal não aparecer nos commits.
- Para valer em todos os repositórios da máquina, acrescente `--global` depois de `git config`.

Confira:

```bash
git config user.name
git config user.email
git branch --show-current
```

O último comando deve mostrar `main`. Se mostrar `master`, renomeie com `git branch -M main`.

## 5. Compilar e executar

O ponto de partida do jogo é a classe `space_invaders.Main` (`src/space_invaders/Main.java`). A configuração para executar e compilar pelo VS Code está em dois arquivos do projeto:

- `.vscode/launch.json`: a configuração **Space Invaders**, usada pelo F5;
- `.vscode/tasks.json`: as tarefas **Compilar** e **Executar**.

> Execute sempre a partir da **raiz do projeto** (a pasta que contém `src/`): os comandos e as configurações usam caminhos relativos a ela.

### Pelo VS Code

| Atalho | O que faz |
|---|---|
| `F5` | executa o jogo com o depurador (permite usar pontos de parada) |
| `Ctrl+F5` | executa o jogo sem o depurador |
| `Ctrl+Shift+B` | roda a tarefa **Compilar** (gera os `.class` em `bin/`) |
| **Terminal** → **Executar Tarefa...** → **Executar** | compila e executa pelo terminal |

Na primeira vez, espere a extensão Java terminar de carregar o projeto (acompanhe pela barra de status) antes de apertar F5. Com F5, as mensagens do programa (`System.out`) aparecem no **Console de Depuração**.

### Pelo terminal

Na raiz do projeto:

```bash
javac -encoding UTF-8 -sourcepath src -d bin src/space_invaders/Main.java
java -cp bin space_invaders.Main
```

- `javac` compila: a partir do `Main`, ele segue os `import` e compila as classes usadas, gravando os `.class` em `bin/`.
- `java` executa: `-cp bin` informa onde estão os `.class` (o *classpath*) e `space_invaders.Main` é a classe com o `main`, pelo nome completo (pacote + classe).

Os mesmos comandos funcionam no Linux, no macOS, no Git Bash e no PowerShell.

## 6. Problemas comuns

**F5 pede para escolher um depurador ou não encontra a configuração "Space Invaders"**
O arquivo `.vscode/launch.json` não existe ou a extensão Java ainda está carregando o projeto. Confira o arquivo e espere o carregamento terminar.

**`Ctrl+Shift+B` pergunta qual tarefa rodar**
A tarefa **Compilar** não está marcada como padrão. Em `.vscode/tasks.json`, ela precisa ter `"group": { "kind": "build", "isDefault": true }`.

**`error: file not found: src/space_invaders/Main.java` no `javac`**
O terminal não está na raiz do projeto. Entre na pasta do projeto (`cd`) e rode de novo.

**`Error: Could not find or load main class space_invaders.Main` no `java`**
O projeto ainda não foi compilado ou o comando foi rodado fora da raiz. Compile antes (`Ctrl+Shift+B` ou o `javac`) e execute da raiz.

**`javac` ou `javadoc`: comando não encontrado, mas o F5 funciona**
A extensão Java compila e executa pelo F5 com o Java que vem embutido nela, mas o terminal e as tarefas precisam do JDK instalado no sistema. Instale o JDK completo (seção 1). No Linux, use o pacote `openjdk-21-jdk`, e não uma versão `-headless`, que não abre janelas Swing.