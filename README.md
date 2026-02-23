# 📌 Assinaturas Service

> Serviço responsável pelo gerenciamento de usuários, planos e
> assinaturas, incluindo regras de negócio, renovação automática,
> controle de concorrência e observabilidade distribuída.

------------------------------------------------------------------------

## 🏗️ Arquitetura

O projeto segue princípios de:

-   Clean Architecture
-   DDD tático
-   Separation of Concerns
-   RESTful API Design
-   Observabilidade (Tracing + Metrics)
-   Database versionado com Flyway

### 📦 Camadas

com.globo.assinaturas  
    ├── application \# Use cases   
    ├── domain \# Regras de negócio 
    │    
    ├── model │   
              └── service   
    ├── infrastructure \# Persistência,config, mensageria   
    └── web \# Controllers, DTOs, Exception Handler  

------------------------------------------------------------------------

## 🚀 Stack Tecnológica

### Backend

-   Java 21
-   Spring Boot 3.2.5
-   Spring Data JPA
-   Hibernate 6
-   PostgreSQL 16
-   Flyway
-   Kafka
-   Redis
-   Springdoc OpenAPI (Swagger)

### Observabilidade

-   Micrometer
-   Zipkin (Distributed Tracing)
-   Actuator
-   Prometheus-ready

### Infra

-   Docker
-   Docker Compose

------------------------------------------------------------------------

## 🧠 Principais Características

-   Controle de concorrência com @Version
-   Índice parcial para garantir apenas 1 assinatura ATIVA por usuário
-   Tratamento global de exceções com sealed classes
-   Logs correlacionados com traceId e spanId
-   Flyway versionando o schema
-   Configuração por profiles (local / docker)
-   Observabilidade distribuída com Zipkin

------------------------------------------------------------------------

# 🐳 Executando com Docker

## 📋 Pré-requisitos

-   Docker 24+
-   Docker Compose 2+

------------------------------------------------------------------------

## ▶️ Subir ambiente

``` bash
./app-run.sh
```

Ou manualmente:

``` bash
docker compose up --build -d
```

------------------------------------------------------------------------

## 🛑 Parar ambiente

``` bash
./app-stop.sh
```

Ou:

``` bash
docker compose down
```

------------------------------------------------------------------------

## 🔥 Reset completo (remove banco e volumes)

``` bash
docker compose down -v
docker compose up --build -d
```

------------------------------------------------------------------------

# 🌍 Endpoints

### Swagger

http://localhost:8080/api/v1/swagger-ui.html

### Actuator

http://localhost:8080/api/v1/actuator/health

### Zipkin

http://localhost:9411

------------------------------------------------------------------------

# 💳 Integração de Pagamento (Mockado com WireMock)

A integração com o serviço externo de pagamento está mockada utilizando
WireMock, permitindo simulação completa do gateway sem dependência
externa.

## 📁 Estrutura de Mocks

Os arquivos devem ser adicionados em:

    wiremock/mappings

Exemplo:

    wiremock
        └── mappings
            ├── pagamento-aprovado.json
            └── pagamento-recusado.json

------------------------------------------------------------------------

## 📝 Formato do JSON (Stub WireMock)

### Exemplo --- Pagamento Aprovado

``` json
{
  "request": {
    "method": "POST",
    "url": "/payments",
    "headers": {
      "Content-Type": {
        "equalTo": "application/json"
      }
    },
    "bodyPatterns": [
      {
        "matchesJsonPath": "$.assinaturaId"
      }
    ]
  },
  "response": {
    "status": 200,
    "jsonBody": {
      "status": "APROVADO",
      "transactionId": "123456789",
      "message": "Pagamento processado com sucesso"
    },
    "headers": {
      "Content-Type": "application/json"
    }
  }
}
```

------------------------------------------------------------------------

### Exemplo --- Pagamento Recusado

``` json
{
  "request": {
    "method": "POST",
    "url": "/payments"
  },
  "response": {
    "status": 402,
    "jsonBody": {
      "status": "RECUSADO",
      "message": "Saldo insuficiente"
    },
    "fixedDelayMilliseconds": 1500
  }
}
```

------------------------------------------------------------------------

# 🗄️ Banco de Dados

-   PostgreSQL 16
-   Schema versionado com Flyway
-   ddl-auto=validate
-   Nunca usar update em produção

------------------------------------------------------------------------

# 📊 Observabilidade

## Tracing

-   100% das requisições sampleadas
-   Correlation ID automático
-   Trace propagado via HTTP
-   Zipkin para visualização

## Logs

Padrão:

trace=`<traceId>`{=html} span=`<spanId>`{=html}

Exemplo:

2026-02-21 23:09:36 \[http-nio-8080-exec-7\] ERROR
trace=699a655fe022f47527b902c6f084251 span=527b902c6f084251 ...

------------------------------------------------------------------------

# 📨 Kafka

-   Producer configurado com acks=all
-   Retry configurado
-   Consumer com commit manual

------------------------------------------------------------------------

# 🧾 Regras de Negócio Importantes

### Assinatura

-   Um usuário pode ter múltiplas assinaturas
-   Apenas uma ATIVA
-   Após 3 falhas de renovação → SUSPENSA
-   Snapshot do valor do plano no momento da contratação

------------------------------------------------------------------------

# 🔐 Controle de Concorrência

Uso de:

@Version private Long version;

Evita sobrescrita concorrente de dados.

------------------------------------------------------------------------

# 🧪 Executando Local (sem Docker)

``` bash
./mvnw spring-boot:run
```

Profile padrão: local

------------------------------------------------------------------------

# 📈 Próximos Passos (Evolução Natural)

-   CI/CD pipeline
-   Testcontainers
-   Contract testing
-   Rate limiting
-   Circuit Breaker
-   Metrics customizadas
-   Kubernetes deployment
-   OpenTelemetry completo

------------------------------------------------------------------------

# 👨‍💻 Autor

Danilo Sousa\
Java Backend Engineer\
Clean Code • Microsserviços • Observabilidade • Cloud

------------------------------------------------------------------------

# 🏁 Status do Projeto

✔ Arquitetura estável\
✔ Observabilidade ativa\
✔ Banco versionado\
✔ Dockerizado\
✔ Pronto para evoluir
