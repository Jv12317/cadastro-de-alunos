# Cadastro de Alunos - SENAI

API REST para gerenciamento de alunos, desenvolvida com **Spring Boot 3.3**, **Maven**, **Java 17** e **MySQL 8**.

Projeto exemplo do Material Didático SENAI — Spring Boot com Java.

---

## Pré-requisitos

| Ferramenta              | Versão Mínima |
|-------------------------|---------------|
| JDK                     | 17+           |
| Apache Maven            | 3.8+          |
| MySQL Server            | 8.0+          |
| Postman ou Insomnia     | Última estável|

---

## Configuração do Banco de Dados

1. Acesse o MySQL:
```bash
mysql -u root -p
```

2. Execute o script de criação:
```sql
CREATE DATABASE senai_alunos
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;
```

3. Edite o arquivo `src/main/resources/application.properties` e substitua a senha:
```properties
spring.datasource.password=sua_senha_aqui
```

---

## Executando a Aplicação

```bash
cd cadastro-alunos
mvn spring-boot:run
```

A aplicação iniciará em **http://localhost:8080**.

---

## Testando a API com cURL

### Criar um aluno (POST)
```bash
curl -X POST http://localhost:8080/api/alunos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João da Silva",
    "email": "joao.silva@senai.br",
    "cpf": "123.456.789-00",
    "dataNascimento": "2000-05-15",
    "turma": "DS-2026-A",
    "curso": "Desenvolvimento de Sistemas"
  }'
```

### Listar todos os alunos (GET)
```bash
curl http://localhost:8080/api/alunos
```

### Buscar por ID (GET)
```bash
curl http://localhost:8080/api/alunos/1
```

### Buscar por nome (GET)
```bash
curl "http://localhost:8080/api/alunos/buscar?nome=João"
```

### Atualizar aluno (PUT)
```bash
curl -X PUT http://localhost:8080/api/alunos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João da Silva Santos",
    "email": "joao.santos@senai.br",
    "cpf": "123.456.789-00",
    "dataNascimento": "2000-05-15",
    "turma": "DS-2026-B",
    "curso": "Desenvolvimento de Sistemas"
  }'
```

### Excluir aluno (DELETE)
```bash
curl -X DELETE http://localhost:8080/api/alunos/1
```

---

## Estrutura do Projeto

```
cadastro-alunos/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/br/com/senai/cadastroalunos/
│   │   │   ├── CadastroAlunosApplication.java
│   │   │   ├── config/
│   │   │   │   ├── CorsConfig.java
│   │   │   │   └── RestTemplateConfig.java
│   │   │   ├── controller/
│   │   │   │   └── AlunoController.java
│   │   │   ├── exception/
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── model/
│   │   │   │   └── Aluno.java
│   │   │   ├── repository/
│   │   │   │   └── AlunoRepository.java
│   │   │   └── service/
│   │   │       └── AlunoService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── criar-banco.sql
│   └── test/java/br/com/senai/cadastroalunos/
│       └── CadastroAlunosApplicationTests.java
```

---

## Endpoints da API

| Método | URI                       | Descrição                  |
|--------|---------------------------|----------------------------|
| GET    | /api/alunos               | Listar todos os alunos     |
| GET    | /api/alunos/{id}          | Buscar aluno por ID        |
| GET    | /api/alunos/buscar?nome=  | Buscar alunos por nome     |
| POST   | /api/alunos               | Criar novo aluno           |
| PUT    | /api/alunos/{id}          | Atualizar aluno existente  |
| DELETE | /api/alunos/{id}          | Excluir aluno              |

---

**SENAI — Serviço Nacional de Aprendizagem Industrial**
Curso: Desenvolvimento de Sistemas | 2026
