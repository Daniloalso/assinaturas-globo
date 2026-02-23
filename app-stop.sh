#!/bin/bash

echo "🛑 Parando ambiente assinaturas..."

cd "$(dirname "$0")"

docker compose down

if [ $? -eq 0 ]; then
  echo "✅ Ambiente parado com sucesso!"
else
  echo "❌ Erro ao parar ambiente."
fi