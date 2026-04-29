# 🐾 Petshop API Advanced

API RESTful para gerenciamento de petshop — donos, pets, serviços e agendamentos. Projeto desenvolvido com Java 25 e Spring Boot 4.0.6, aplicando boas práticas de mercado como autenticação JWT com RSA, documentação interativa com Swagger, validações avançadas e mapeamento automático com MapStruct.

---

## 🚀 Tecnologias

| Tecnologia | Versão | Finalidade |
|---|---|---|
| Java | 25 | Linguagem |
| Spring Boot | 4.0.6 | Framework principal |
| Spring Security | 7.0.5 | Autenticação e autorização |
| OAuth2 Resource Server | 7.0.5 | JWT com RSA |
| Spring Data JPA | 4.0.5 | ORM e persistência |
| PostgreSQL | 16 | Banco de dados |
| Flyway | 11.14.1 | Migrations e versionamento do banco |
| MapStruct | 1.5.5 | Mapeamento Entity ↔ DTO |
| Bean Validation | 3.1.1 | Validações de entrada |
| SpringDoc OpenAPI | 2.8.8 | Documentação Swagger |
| Lombok | 1.18.46 | Redução de boilerplate |
| Docker | — | Containerização do banco |

---

## 📋 Funcionalidades

- ✅ Cadastro e autenticação de usuários com JWT (RSA 2048 bits)
- ✅ CRUD completo de Donos com validação de CPF e e-mail únicos
- ✅ CRUD completo de Pets vinculados a Donos
- ✅ CRUD completo de Serviços (banho, tosa, consulta, etc.)
- ✅ CRUD completo de Agendamentos com controle de status
- ✅ Paginação e ordenação em todas as listagens
- ✅ Validações avançadas em todos os endpoints
- ✅ Documentação interativa via Swagger UI
- ✅ Tratamento global de erros com ProblemDetail

---

## 🏗️ Arquitetura

```
src/main/java/com/washiner/petshop_api_advanced/
├── config/          ← OpenApiConfig (Swagger + correção do Pageable)
├── controller/      ← Endpoints REST com anotações Swagger
├── domain/
│   ├── entity/      ← Entidades JPA
│   └── enums/       ← EspeciePet, StatusAgendamento, RoleUsuario
├── dto/
│   ├── request/     ← DTOs de entrada com validações Bean Validation
│   └── response/    ← DTOs de saída
├── exception/       ← Exceptions customizadas + GlobalExceptionHandler
├── mapper/          ← Interfaces MapStruct
├── repository/      ← Interfaces JpaRepository
├── security/        ← UserDetailsServiceImpl, TokenService, SecurityConfig
└── service/         ← Regras de negócio
```

---

## 🗄️ Modelo de dados

```
usuarios
├── id, nome, email, senha (BCrypt), role (USER/ADMIN)

donos
├── id, nome, email, telefone, cpf

pets
├── id, nome, especie, raca, peso
└── dono_id → donos

servicos
├── id, nome, descricao, preco

agendamentos
├── id, data_hora, status, observacao
├── pet_id → pets
└── servico_id → servicos
```

---

## ⚙️ Como executar

### Pré-requisitos
- Java 25
- Maven
- Docker Desktop

### 1. Clone o repositório
```bash
git clone https://github.com/washiner/petshop-api-advanced.git
cd petshop-api-advanced
```

### 2. Suba o banco de dados
```bash
docker compose up -d
```

### 3. Gere as chaves RSA (apenas na primeira vez)
```bash
# No Git Bash dentro do IntelliJ: Terminal → setinha → Git Bash
openssl genrsa -out src/main/resources/private.pem 2048
openssl rsa -in src/main/resources/private.pem -pubout -out src/main/resources/public.pem
```

### 4. Execute o projeto
```bash
mvn spring-boot:run
```

### 5. Acesse a documentação
```
http://localhost:8080/swagger-ui/index.html
```

---

## 🔐 Autenticação

A API usa JWT assinado com RSA 2048 bits. Para acessar os endpoints protegidos:

**1. Cadastre um usuário**
```http
POST /v1/usuarios
Content-Type: application/json

{
  "nome": "Washiner",
  "email": "washiner@petshop.com",
  "senha": "123456"
}
```

**2. Faça login**
```http
POST /v1/auth/login
Content-Type: application/json

{
  "email": "washiner@petshop.com",
  "senha": "123456"
}
```

**3. Use o token nas requisições**
```http
Authorization: Bearer {token}
```

No Swagger: clique em **Authorize 🔒** e cole o token.

---

## 📡 Endpoints

### Autenticação
| Método | Endpoint | Descrição | Auth |
|---|---|---|---|
| POST | /v1/auth/login | Realizar login | ❌ |

### Usuários
| Método | Endpoint | Descrição | Auth |
|---|---|---|---|
| POST | /v1/usuarios | Cadastrar usuário | ❌ |

### Donos
| Método | Endpoint | Descrição | Auth |
|---|---|---|---|
| POST | /v1/donos | Cadastrar dono | ✅ |
| GET | /v1/donos | Listar donos (paginado) | ✅ |
| GET | /v1/donos/{id} | Buscar por ID | ✅ |
| PUT | /v1/donos/{id} | Atualizar dono | ✅ |
| DELETE | /v1/donos/{id} | Deletar dono | ✅ |

### Pets
| Método | Endpoint | Descrição | Auth |
|---|---|---|---|
| POST | /v1/pets | Cadastrar pet | ✅ |
| GET | /v1/pets | Listar pets (paginado) | ✅ |
| GET | /v1/pets/{id} | Buscar por ID | ✅ |
| PUT | /v1/pets/{id} | Atualizar pet | ✅ |
| DELETE | /v1/pets/{id} | Deletar pet | ✅ |

### Serviços
| Método | Endpoint | Descrição | Auth |
|---|---|---|---|
| POST | /v1/servicos | Cadastrar serviço | ✅ |
| GET | /v1/servicos | Listar serviços (paginado) | ✅ |
| GET | /v1/servicos/{id} | Buscar por ID | ✅ |
| PUT | /v1/servicos/{id} | Atualizar serviço | ✅ |
| DELETE | /v1/servicos/{id} | Deletar serviço | ✅ |

### Agendamentos
| Método | Endpoint | Descrição | Auth |
|---|---|---|---|
| POST | /v1/agendamentos | Criar agendamento | ✅ |
| GET | /v1/agendamentos | Listar agendamentos (paginado) | ✅ |
| GET | /v1/agendamentos/{id} | Buscar por ID | ✅ |
| PATCH | /v1/agendamentos/{id}/status | Atualizar status | ✅ |
| DELETE | /v1/agendamentos/{id} | Deletar agendamento | ✅ |

---

## ✅ Validações

Todos os endpoints de criação e atualização validam os dados de entrada. Exemplo de resposta quando a validação falha:

```json
{
  "title": "Erro de validação",
  "status": 400,
  "campos": {
    "email": "E-mail inválido",
    "peso": "Peso deve ser maior que zero"
  }
}
```

---

## 🐳 Docker Compose

```yaml
services:
  postgres:
    image: postgres:16
    container_name: petshop_postgres
    environment:
      POSTGRES_DB: petshop_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
    ports:
      - "5432:5432"

  pgadmin:
    image: dpage/pgadmin4
    container_name: petshop_pgadmin
    environment:
      PGADMIN_DEFAULT_EMAIL: admin@admin.com
      PGADMIN_DEFAULT_PASSWORD: admin
    ports:
      - "5050:80"
    depends_on:
      - postgres
```

pgAdmin disponível em `http://localhost:5050`

---

## 👨‍💻 Autor

**Washiner** — desenvolvedor Java em formação, estudando nos intervalos do trabalho.
