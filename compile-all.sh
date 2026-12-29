#!/usr/bin/env bash
# compile-all.sh — Compila todos os arquivos .java do repositório estudos-java
#
# Uso:
#   ./compile-all.sh              # compila todos os .java (gera .class na mesma pasta)
#   ./compile-all.sh clean        # remove todos os .class gerados
#   ./compile-all.sh run Arquivo  # compila tudo e executa a classe informada (ex.: Fatorial2)
#
# Observação: arquivos com System.console().readLine() devem ser executados
# diretamente no terminal (não em IDEs em modo padrão).

set -e

# Cores (opcional)
VERDE='\033[0;32m'
VERMELHO='\033[0;31m'
AMARELO='\033[1;33m'
NC='\033[0m'

# Verifica se está na raiz do repositório
if [ ! -d "01-basico" ] || [ ! -d "10-lacos-e-flag" ]; then
    echo -e "${VERMELHO}Erro: execute este script dentro da pasta ~/estudos-java${NC}"
    exit 1
fi

# Modo clean
if [ "$1" = "clean" ]; then
    echo -e "${AMARELO}Removendo arquivos .class...${NC}"
    find . -name "*.class" -type f -delete
    echo -e "${VERDE}Limpeza concluída.${NC}"
    exit 0
fi

# Compilação
echo -e "${AMARELO}Compilando todos os arquivos .java...${NC}"
TOTAL=0
OK=0
FALHAS=0
FALHAS_LISTA=()

while IFS= read -r -d '' arquivo; do
    TOTAL=$((TOTAL + 1))
    echo -n "  Compilando $arquivo ... "
    if javac "$arquivo" 2>/tmp/javac_err.log; then
        echo -e "${VERDE}OK${NC}"
        OK=$((OK + 1))
    else
        echo -e "${VERMELHO}FALHA${NC}"
        FALHAS=$((FALHAS + 1))
        FALHAS_LISTA+=("$arquivo")
        echo "    --- erro ---"
        sed 's/^/    /' /tmp/javac_err.log
    fi
done < <(find . -name "*.java" -type f -print0 | sort -z)

echo
echo -e "${AMARELO}Resumo:${NC} total=$TOTAL | ${VERDE}OK=$OK${NC} | ${VERMELHO}FALHAS=$FALHAS${NC}"

if [ "$FALHAS" -gt 0 ]; then
    echo -e "${VERMELHO}Arquivos com falha:${NC}"
    for f in "${FALHAS_LISTA[@]}"; do
        echo "  - $f"
    done
    exit 1
fi

# Modo run (opcional): ./compile-all.sh run NomeDaClasse
if [ "$1" = "run" ] && [ -n "$2" ]; then
    CLASSE="$2"
    ARQUIVO_CLASSE=$(find . -name "${CLASSE}.java" -type f | head -n 1)
    if [ -z "$ARQUIVO_CLASSE" ]; then
        echo -e "${VERMELHO}Arquivo ${CLASSE}.java não encontrado.${NC}"
        exit 1
    fi
    DIR=$(dirname "$ARQUIVO_CLASSE")
    echo
    echo -e "${AMARELO}Executando ${CLASSE} (em $DIR)...${NC}"
    (cd "$DIR" && java "$CLASSE")
fi

echo -e "${VERDE}Compilação concluída com sucesso.${NC}"
