# 🏫 Projeto Sala de Aula 3D (Computação Gráfica - A3)

Aplicação gráfica 3D interativa de uma sala de aula desenvolvida em **Java** e **OpenGL (JOGL/NEWT)** para a disciplina de Computação Gráfica e Realidade Virtual (Avaliação A3).

---

## 📋 Pré-requisitos

Para compilar e executar o projeto em qualquer sistema operacional (Windows, Linux, macOS), certifique-se de ter instalado:

- **Java JDK**: Versão 17 ou 21.
- **Apache Maven**: Versão 3.8+ (gerencia automaticamente as dependências nativas do JOGL e NEWT).
- **Driver de Vídeo**: Suporte nativo a OpenGL 2.0+.

---

## 📂 Estrutura do Projeto

O projeto foi construído sob uma **arquitetura modular orientada a objetos**, separando a inicialização do ambiente, controle da câmera e renderização das primitivas 3D:

```text
projeto-saladeaula/
├── pom.xml                                  # Configurações do Maven e dependências JOGL
├── .gitignore                              # Filtro de arquivos compilados e temporários
└── src/main/java/com/projeto/saladeaula/
    ├── Main.java                            # Ponto de entrada (GLWindow e FPSAnimator 60 FPS)
    ├── Camera.java                          # Controle de navegação e colisões sólidas (fronteiras)
    ├── Cenario.java                         # Gerenciador da cena OpenGL (GLEventListener)
    └── objetos/                             # Módulos geométricos da cena 3D
        ├── Chao.java                        # Piso bege claro com grelha
        ├── Paredes.java                     # Paredes em 2 tons (com fechamento das 4 paredes)
        ├── Teto.java                        # Teto modular com painéis de iluminação
        ├── QuadroBranco.java                # Lousa frontal com suporte e moldura
        ├── Porta.java                       # Porta de madeira com visor e maçaneta
        ├── Projetor.java                    # Projetor suspenso no teto com gaiola/grade metálica
        ├── ArCondicionado.java              # Unidade split na parede esquerda
        ├── MesaProfessor.java               # Bancada retangular do professor
        ├── CadeiraProfessor.java            # Cadeira estofada giratória do professor
        ├── Computador.java                  # Gabinete, monitor widescreen, teclado e mouse
        └── CarteiraAluno.java               # Carteira universitária com prancheta e porta-livros
```

---

## 🎮 Controles de Navegação

A navegação interativa pelo cenário 3D utiliza as seguintes teclas:

- **`W` / `S`**: Avançar / Recuar (Eixo Z).
- **`A` / `D`**: Mover para a Esquerda / Direita (Eixo X).
- **`Q` / `E`**: Elevar / Baixar a câmera (Eixo Y).
- **Setas Direcionais (`←` `↑` `→` `↓`)**: Rotação da visão (Eixos X e Y).

*Nota: A câmera possui limitação física de fronteira para manter o observador no interior da sala.*

---

## 🚀 Como Executar

### Via VS Code:
1. Abra a pasta `projeto-saladeaula` no VS Code.
2. Abra a classe `Main.java` em `src/main/java/com/projeto/saladeaula/`.
3. Pressione **`Ctrl + F5`** (ou `F5` para depurar).

### Via Linha de Comando (Maven):
```bash
mvn clean compile exec:java -Dexec.mainClass="com.projeto.saladeaula.Main"
```

---

## 📝 Documentação Detalhada

> Mais detalhes teóricos sobre as transformações geométricas 3D (translação, rotação, projeção em perspectiva), pipeline do OpenGL e justificativas arquiteturais do código estão apresentados no **Relatório Técnico** da A3.
