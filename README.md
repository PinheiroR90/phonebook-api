# PhoneBook API

REST API para gerenciamento de contatos, desenvolvida com Java e Spring Boot.

O projeto permite cadastrar, consultar, atualizar e excluir contatos, utilizando PostgreSQL para persistência dos dados e Docker para facilitar a execução do ambiente.

## Tecnologias

- Java 21
- Spring Boot 3
- Spring Data JPA
- PostgreSQL 16
- Maven
- Docker e Docker Compose
- JUnit 5
- Mockito
## Arquitetura

A aplicação segue o padrão de arquitetura em camadas:

- **Controller:** responsável por receber e responder às requisições HTTP.
- **Service:** concentra as regras de negócio.
- **Repository:** realiza operações de persistência utilizando Spring Data JPA.
- **Entity:** representa as entidades persistidas no banco de dados.
- **DTO:** controla os dados recebidos e enviados pela API.
- **Exception:** centraliza o tratamento de erros.
## Funcionalidades

- [x] Cadastrar contatos.
- [x] Listar todos os contatos.
- [x] Consultar contato por ID.
- [x] Consultar contato por email.
- [x] Atualizar contatos.
- [x] Excluir contatos.
- [x] Validar dados de entrada.
- [x] Tratar exceções globalmente.
- [x] Utilizar DTOs para entrada e saída de dados.
- [x] Persistir dados no PostgreSQL.
- [x] Executar a aplicação com Docker Compose.
- [x] Testes unitários com JUnit e Mockito.
## Endpoints

Base URL local:

`http://localhost:8080`

| Método | Endpoint | Descrição | Status esperado |
|---|---|---|---|
| POST | `/contacts` | Cadastrar contato | 201 |
| GET | `/contacts` | Listar contatos | 200 |
| GET | `/contacts/{id}` | Buscar por ID | 200 |
| PUT | `/contacts/{id}` | Atualizar contato | 200 |
| DELETE | `/contacts/{id}` | Excluir contato | 204 |

### Exemplo de cadastro

**POST** `/contacts`

Request:

```json
{
  "name": "João Silva",
  "email": "joao@example.com",
  "phone": "85999999999"
}
```

Response:

```json
{
  "id": 1,
  "name": "João Silva",
  "email": "joao@example.com",
  "phone": "85999999999"
}
```

### Exemplo de consulta

**GET** `/contacts/1`

### Exemplo de atualização

**PUT** `/contacts/1`

```json
{
  "name": "João Silva Atualizado",
  "email": "joao@example.com",
  "phone": "85988888888"
}
```

### Exemplo de exclusão

**DELETE** `/contacts/1`

Resposta esperada: `204 No Content`.

### Códigos HTTP

- `200 OK`: operação realizada com sucesso.
- `201 Created`: recurso criado.
- `204 No Content`: operação concluída sem corpo de resposta.
- `400 Bad Request`: dados inválidos.
- `404 Not Found`: contato não encontrado.
## Executando o projeto

### Pré-requisitos

- Git
- Docker
- Docker Compose

### 1. Clonar o repositório

```bash
git clone https://github.com/SEU-USUARIO/phonebook-api.git
```

### 2. Entrar na pasta

```bash
cd phonebook-api
```

### 3. Configurar as variáveis de ambiente

Copie o arquivo de exemplo:

```bash
cp .env.example .env
```

Edite o `.env` com suas configurações locais.

### 4. Iniciar os containers

```bash
docker compose up --build -d
```

### 5. Verificar os containers

```bash
docker compose ps
```

### 6. Consultar os contatos

```bash
curl http://localhost:8080/contacts
```

### Encerrar a aplicação

```bash
docker compose down
```

Os dados do PostgreSQL permanecem no volume nomeado, mesmo após o encerramento dos containers.
## Executando os testes

Para executar os testes automatizados:

```bash
./mvnw clean test
```

Para gerar o pacote:

```bash
./mvnw clean package
```

Os testes utilizam JUnit 5 e Mockito para verificar o comportamento dos componentes da aplicação.