#!/bin/bash

# Cores para o terminal
GREEN='\033[0;32m'
RED='\033[0;31m'
NC='\033[0m' # Sem cor

echo "=================================================="
echo " Testando Endpoints do Projeto Pay (Hexagonal)"
echo "=================================================="

# 1. Inserir um funcionário válido
echo -e "\n${GREEN}[1/3] Testando inserção de funcionário válido...${NC}"
curl -i -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "cpf": "52998224725",
    "salary": 7500.00
  }'

# 2. Consultar o funcionário inserido
echo -e "\n\n${GREEN}[2/3] Testando consulta do funcionário pelo CPF...${NC}"
curl -i -X GET http://localhost:8080/api/employees/52998224725

# 3. Testar inserção com CPF inválido
echo -e "\n\n${RED}[3/3] Testando inserção com CPF inválido (deve retornar 400)...${NC}"
curl -i -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "cpf": "11111111111",
    "salary": 7500.00
  }'

echo -e "\n\n=================================================="
echo " Testes concluídos."
echo "=================================================="
