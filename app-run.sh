#!/bin/bash

echo "🚀 Subindo ambiente assinaturas..."

# Garante que está na raiz do projeto
cd "$(dirname "$0")"

# Builda e sobe os containers
docker compose up --build -d

if [ $? -eq 0 ]; then
  echo "✅ Ambiente iniciado com sucesso!"
  echo ""
  echo "Swagger:  http://localhost:8080/api/v1/swagger-ui.html"
  echo "Zipkin:   http://localhost:9411"
  echo "Actuator: http://localhost:8080/api/v1/actuator/health"
else
  echo "❌ Erro ao subir ambiente."
fi