# Notificação Service — Java 21 + Spring Boot + RabbitMQ + Twilio

Microserviço de notificações que consome mensagens do RabbitMQ e envia SMS via Twilio.

## Fluxo

```text
Backend (Tao Tenshin)
    |
    v
NotificacaoProducer
    |
    v
notificacoes.exchange ---- routing key ----> notificacoes.queue
                                              |
                                              v
                                       NotificacaoConsumer
                                              |
                                              v
                                          Twilio API -> SMS
```

## Conceitos

- **Producer:** produz/publica mensagens no Exchange.
- **Exchange:** recebe mensagens e decide para onde encaminhá-las.
- **Routing Key:** chave usada pelo Exchange para determinar a rota.
- **Binding:** ligação entre Exchange e Queue.
- **Queue:** armazena mensagens até que sejam consumidas.
- **Consumer:** recebe e processa mensagens da fila.

## Requisitos

- JDK 21
- Maven
- Docker Desktop
- Conta na Twilio (trial funciona)

## 1. Iniciar o RabbitMQ

```bash
docker compose up -d
```

Painel: http://localhost:15672 (guest/guest)

## 2. Configurar Twilio

No `application.properties` (ou via variáveis de ambiente):

```properties
twilio.account.sid=SEU_ACCOUNT_SID
twilio.auth.token=SEU_AUTH_TOKEN
twilio.phone.number=+1234567890
```

**Trial da Twilio:**
- Número de envio: o número fornecido pela Twilio no console
- Destino: precisa ser um número **verificado** no painel (Verified Caller IDs)

## 3. Executar o projeto

```bash
mvn spring-boot:run
```

Aplicação sobe na porta **8081**.

## 4. Enviar notificação (teste)

```bash
curl -X POST http://localhost:8081/notificacoes \
  -H "Content-Type: application/json" \
  -d '{"telefone":"+5511999990000","nomeCliente":"Maria","agendamentoId":1,"mensagem":"Ola Maria! Seu agendamento foi criado."}'
```

## Integração com o Backend

O projeto Backend (Tao Tenshin) precisa ter as mesmas configurações:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-amqp</artifactId>
</dependency>
```

E publicar mensagens usando os mesmos nomes de fila/exchange:

```java
rabbitTemplate.convertAndSend(
    "notificacoes.exchange",
    "notificacoes.routingkey",
    new NotificacaoMessage(telefone, nome, agendamentoId, mensagem)
);
```

## Estrutura

```text
src/main/java/sptech/school/notificacao
├── NotificacaoApplication.java
├── config
│   └── RabbitMQConfig.java
├── controller
│   └── NotificacaoController.java
├── consumer
│   └── NotificacaoConsumer.java
├── dto
│   └── NotificacaoMessage.java
└── producer
    └── NotificacaoProducer.java
```
