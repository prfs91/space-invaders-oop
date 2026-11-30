# Configuração do ambiente

Este manual explica como preparar uma máquina para desenvolver o **space-invaders-oop** no VS Code: os programas, as extensões, como clonar e abrir o projeto e como configurar o Git.

> Diferente do Eclipse, o VS Code não cria projeto Java nem pastas sozinho: ele abre uma pasta, e a configuração do projeto fica em `.vscode/settings.json` (código-fonte em `src/`, arquivos compilados em `bin/`, que o Git ignora).

## Sumário

1. [Programas](#1-programas)
2. [Extensões do VS Code](#2-extensões-do-vs-code)
3. [Clonar e abrir o projeto](#3-clonar-e-abrir-o-projeto)
4. [Configurar o Git](#4-configurar-o-git)
5. [Problemas comuns](#5-problemas-comuns)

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

## 5. Problemas comuns

**`fatal: not in a git directory` no `git config`, ou `detected dubious ownership` no `git status`**
A pasta está num disco montado (por exemplo, em `/media/...`) cujo dono não é o seu usuário, e o Git se recusa a usá-la. Libere a pasta e recarregue o VS Code (`Ctrl+Shift+P` → **Desenvolvedor: Recarregar Janela**):

```bash
git config --global --add safe.directory /caminho/completo/da/pasta/space-invaders-oop
```

**`Extension 'xxx' not found` ao instalar pelo `requirements.txt`**
Alguma linha sem `#` não é um ID de extensão, ou há um comentário na mesma linha do ID. Deixe nas linhas sem `#` somente os IDs, um por linha.

**O terminal diz `already installed`, mas o VS Code mostra o botão Instalar**
A janela usa um perfil diferente do padrão. Instale pelo Jeito 1 ou use `--profile` (seção 2).

**Faixa "Modo Restrito" e nada de Java funcionando**
A pasta não foi marcada como confiável. Clique em **Gerenciar** → **Confiar**.

**O VS Code não encontra o JDK**
Confira `javac -version` no terminal. Se o JDK estiver instalado, feche e abra o VS Code e, se preciso, aponte o JDK em `Ctrl+Shift+P` → **Java: Configure Java Runtime**.

**`code: command not found` (macOS)**
No VS Code, `Ctrl+Shift+P` → **Shell Command: Install 'code' command in PATH**.

**Acentos aparecendo errado num arquivo**
O arquivo foi salvo em outra codificação. Clique na codificação na barra de status → **Salvar com Codificação** → **UTF-8**.