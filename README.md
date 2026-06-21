# Projeto: Integração Kafka com Spring Boot
Este projeto demonstra a implementação de um sistema orientado a eventos utilizando __Apache Kafka__ em modo __KRaft__ (sem Zookeeper), integrando uma API REST para envio de pedidos e um microsserviço consumidor para persistência em banco de dados H2.

---
### 🏗️ Arquitetura do Projeto
O sistema é composto por dois módulos principais rodando sobre uma infraestrutura Kafka:
* __Rest Producer__: API que recebe pedidos via POST e publica em um tópico Kafka.
* __Microsserviço Consumer__: Serviço que consome as mensagens, persiste no banco de dados H2 e envia uma confirmação para um tópico de resposta.

---
### 🛠️ Tecnologias Utilizadas
* __Java 25+__
* __Spring Boot 3.5.x__
* __Apache Kafka 3.7.1 (KRaft Mode)__
* __H2 Database (In-Memory)__
* __Docker & Docker Compose__
* __Lombok__

---
### 🚀 Como Executar
1. __Infraestrutura (Kafka)__
Certifique-se de estar na pasta do projeto onde se encontra o `docker-compose.yml` e execute:

```
Bash
docker-compose up -d
```

2. __Executando os Serviços__
Você pode iniciar os dois projetos pelo terminal ou pela sua IDE (Eclipse/IntelliJ/VS Code).
* __Producer__: Rodar `RestKafkaApplication`.
* __Consumer__: Rodar `MicrosservicoKafkaApplication`.

---
### 📌 Endpoints
__Salvar Pedido (Producer)__
* __URL__: `POST /api/salva-pedido`
* __Body (JSON)__:
```
JSON
{
  "codigo": "PED-001",
  "nomeProduto": "Notebook Gamer",
  "valor": 5500.00
}
```

__Banco de Dados (H2)__
* __Console__: `http://localhost:8080/h2-console`
* __JDBC URL__: `jdbc:h2:mem:testdb`

---
### 📝 Fluxo de Mensagens
1. O __Producer__ envia a mensagem para o tópico `SalvarPedido`.

2. O __Consumer__ lê a mensagem, transforma o JSON em `PedidoEntity` e salva no __H2__.

3. Após a gravação, o Consumer publica uma mensagem de confirmação no tópico `PedidoSalvo`.

---
### 🤝 Autor
Desenvolvido por Giliano Gomes Novais

_Bibliografia_:

* Apache Kafka Documentation (https://kafka.apache.org/documentation/)
* Spring Kafka Reference Guide (https://docs.spring.io/spring-kafka/reference/)

#### Dica para o seu repositório:
Como você vai colocar tudo junto, organize a estrutura de pastas assim:

```
Plaintext
/projeto-kafka-total
├── docker-compose.yml
├── README.md
├── rest-kafka/           (Projeto Producer)
└── microsservico-kafka/  (Projeto Consumer)
```