#!/usr/bin/env bash
# setup.sh — Cria README.md da raiz e de cada pasta do repositório estudos-java

set -e

if [ ! -d "01-basico" ] || [ ! -d "10-lacos-e-flag" ]; then
    echo "Erro: execute este script dentro da pasta ~/estudos-java"
    exit 1
fi

echo "Criando .gitignore (se não existir)..."
if [ ! -f .gitignore ]; then
cat > .gitignore << 'FIM_GITIGNORE'
# Arquivos compilados Java
*.class
*.jar
*.war
*.ear

# Build / IDEs
build/
target/
out/
bin/
.idea/
*.iml
.vscode/
.settings/
.project
.classpath

# Sistema
.DS_Store
Thumbs.db
*~

# Logs
*.log
FIM_GITIGNORE
fi

echo "Criando README.md da raiz..."
cat > README.md << 'FIM_README_RAIZ'
# Estudos Java

Repositório com exercícios e pequenos programas em Java desenvolvidos durante meus estudos de lógica de programação e linguagem Java.

## Objetivo

- Praticar sintaxe, estruturas de controle, entrada/saída e boas práticas.
- Registrar a evolução ao longo do tempo.
- Servir como material de consulta pessoal.

## Organização

| Pasta | Tema | Exercícios |
|-------|------|------------|
| `01-basico` | Primeiro contato | `OlaJava` |
| `02-entrada-saida` | Leitura e operações básicas | `Ex01`, `Ex02` |
| `03-media-e-notas` | Médias e conceitos | `Ex03`, `Ex07`, `MediaPonderadaConceito` |
| `04-descontos-e-salarios` | Percentuais, descontos e salários | `Ex04`, `Ex05`, `Ex06`, `Ex13`, `Ex14` |
| `05-geometria` | Áreas | `Ex08`, `Ex09` |
| `06-conversoes` | Conversões de unidades e temperatura | `Ex10`, `Ex15` |
| `07-veiculo` | Preço final de veículo | `Ex12` |
| `08-idade` | Cálculo de idade | `CalculoIdade` |
| `09-condicionais` | Estruturas condicionais | `DeltaBaskara`, `DiferencaMaiorMenor`, `DivisiveisPor2e3`, `DivisiveisPor2Ou3`, `FaixaPermitida`, `MaiorValor`, `MenorValor`, `ReajusteSalario` |
| `10-lacos-e-flag` | Laços, flag e fatorial | `Fatorial`, `Fatorial2`, `FatorialBig`, `MediaNotasTurmaFlag` |

## Como compilar e executar

    javac NomeDoArquivo.java
    java NomeDoArquivo

> Alguns programas usam `System.console().readLine()`, que funciona melhor executando diretamente no terminal (não em IDEs em modo padrão).

## Ambiente

- Linguagem: Java
- Sistema: Fedora Linux
FIM_README_RAIZ

echo "Criando READMEs das pastas..."

cat > 01-basico/README.md << 'FIM_R1'
# 01 - Básico

## `OlaJava.java`
Primeiro programa em Java: imprime uma saudação no console.

**Conceitos:** estrutura de classe, método `main`, `System.out.println`.
FIM_R1

cat > 02-entrada-saida/README.md << 'FIM_R2'
# 02 - Entrada e Saída

## `Ex01.java`
Lê dois números `double` e exibe a subtração do primeiro pelo segundo.

## `Ex02.java`
Lê numerador e denominador e exibe a divisão.

**Conceitos:** `System.console().readLine()`, `Double.parseDouble`, operadores aritméticos.

**Observação:** em `Ex02`, se o denominador for zero, o resultado será `Infinity` ou `NaN` (comportamento de `double`).
FIM_R2

cat > 03-media-e-notas/README.md << 'FIM_R3'
# 03 - Média e Notas

## `Ex03.java`
Média aritmética simples de três notas.

## `Ex07.java`
Média ponderada com pesos 1, 2 e 3 (divisão por 6).

## `MediaPonderadaConceito.java`
Média ponderada (pesos 2, 3 e 5) e atribuição de conceito A–E conforme faixas.

**Conceitos:** média aritmética e ponderada, `if/else if`, `printf`.
FIM_R3

cat > 04-descontos-e-salarios/README.md << 'FIM_R4'
# 04 - Descontos e Salários

## `Ex04.java`
Desconto de 10% sobre um preço.

## `Ex05.java`
Acréscimo de 5% e desconto de 7% sobre o salário.

## `Ex06.java`
Salário + comissão de 4% sobre as vendas.

## `Ex13.java`
Valor da hora (1/10 do salário mínimo), salário bruto, imposto de 3% e salário a receber.

## `Ex14.java`
Valor do quilowatt (1/5 do salário mínimo), valor a pagar e desconto de 15%.

**Conceitos:** percentuais, operações sequenciais, formatação monetária com `printf("%.2f")`.
FIM_R4

cat > 05-geometria/README.md << 'FIM_R5'
# 05 - Geometria

## `Ex08.java`
Área do triângulo: `(base * altura) / 2`.

## `Ex09.java`
Área do quadrado: `lado * lado`.

**Conceitos:** fórmulas geométricas, entrada `double`.
FIM_R5

cat > 06-conversoes/README.md << 'FIM_R6'
# 06 - Conversões

## `Ex10.java`
Conversão de pés para polegadas (×12), jardas (÷3) e milhas (÷5280).

## `Ex15.java`
Conversão de Celsius para Fahrenheit: `(9 * C) / 5 + 32`.

**Conceitos:** fatores de conversão, fórmulas.
FIM_R6

cat > 07-veiculo/README.md << 'FIM_R7'
# 07 - Veículo

## `Ex12.java`
Calcula lucro do distribuidor, impostos e preço final de um veículo a partir do preço de fábrica e percentuais.

**Conceitos:** percentuais, `Scanner`, `printf`.
FIM_R7

cat > 08-idade/README.md << 'FIM_R8'
# 08 - Idade

## `CalculoIdade.java`
Calcula idade em anos, meses, dias e semanas a partir do ano de nascimento e ano atual.

**Conceitos:** `Scanner`, operações aritméticas, saída formatada.

**Observação:** dias e semanas são aproximados (365 e 52 por ano), sem considerar anos bissextos ou meses exatos.
FIM_R8

cat > 09-condicionais/README.md << 'FIM_R9'
# 09 - Condicionais

## `DeltaBaskara.java`
Calcula o delta de uma equação do 2º grau e informa quantas raízes reais existem.

## `DiferencaMaiorMenor.java`
Diferença entre o maior e o menor de dois inteiros.

## `DivisiveisPor2e3.java`
Lê 4 inteiros e exibe os divisíveis por 2 **e** 3 simultaneamente.

## `DivisiveisPor2Ou3.java`
Lê 4 inteiros e exibe os divisíveis por 2 **ou** 3.

## `FaixaPermitida.java`
Verifica se um valor está entre 1 e 9 inclusive.

## `MaiorValor.java`
Maior de três inteiros.

## `MenorValor.java`
Menor de três inteiros.

## `ReajusteSalario.java`
Aumento de 30% para salários abaixo de R$ 5000,00.

**Conceitos:** `if/else if/else`, operadores lógicos (`&&`, `||`), arrays, flags booleanas.
FIM_R9

cat > 10-lacos-e-flag/README.md << 'FIM_R10'
# 10 - Laços e Flag

## `Fatorial.java`
Fatorial com `while` e `int` (versão básica).

## `Fatorial2.java`
Fatorial com `long`, validação de entrada (`try/catch`) e tratamento de negativo.

## `FatorialBig.java`
Fatorial com `BigInteger`, sem limite de tamanho.

## `MediaNotasTurmaFlag.java`
Média de notas usando flag (valor negativo encerra a leitura) e proteção contra divisão por zero.

**Conceitos:** `while`, `for`, flag/sentinela, `try/catch`, `BigInteger`, cast `(double)`.

**Observação:** `int` estoura em `13!`; `long` estoura em `21!`; para valores maiores, use `BigInteger`.
FIM_R10

echo "Concluído! READMEs criados com sucesso."
find . -maxdepth 2 -name "README.md" | sort
