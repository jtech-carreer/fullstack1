# 📋 Task Manager API - Desafio Técnico JTech

API RESTful completa para gerenciamento de tarefas (TODO List) desenvolvida com Java, Spring Boot e arquitetura limpa.

---

## 📖 1. Visão Geral do Projeto

Esta API foi desenvolvida como solução para o **Desafio Técnico Fullstack da JTech**, com o objetivo de demonstrar competências em:

- Desenvolvimento de APIs RESTful com Spring Boot
- Aplicação de princípios de Clean Architecture (Arquitetura Hexagonal)
- Implementação de operações CRUD completas
- Persistência de dados com JPA/Hibernate e PostgreSQL
- Validação robusta de dados com Bean Validation
- Tratamento centralizado de exceções
- Testes unitários com alta cobertura (JUnit 5 + Mockito)
- Containerização com Docker e Docker Compose

A aplicação permite criar, listar, buscar, atualizar e deletar tarefas, com suporte a diferentes status (PENDING, IN_PROGRESS, COMPLETED, CANCELLED).

---

## 🛠️ 2. Stack Utilizada

### Backend
- **Java 21** - LTS mais recente
- **Spring Boot 3.5.5** - Framework principal
- **Spring Data JPA** - Camada de persistência
- **Hibernate** - ORM para mapeamento objeto-relacional
- **PostgreSQL 16** - Banco de dados relacional
- **Lombok** - Redução de boilerplate
- **Bean Validation (Hibernate Validator)** - Validação de dados
- **Gradle 8.11** - Gerenciamento de dependências e build

### Frontend
- **Vue.js 3.5** - Framework progressivo
- **TypeScript 5.8** - Tipagem estática
- **Vite 7** - Build tool e dev server
- **Vue Router 4** - Roteamento SPA
- **Nginx 1.27** - Servidor web e reverse proxy

### DevOps
- **Docker & Docker Compose** - Containerização e orquestração
- **Multi-stage builds** - Otimização de imagens

### Testes
- **JUnit 5** - Framework de testes
- **Mockito** - Mocks e stubs
- **AssertJ** - Assertions fluentes
- **Spring Boot Test** - Testes de integração
- **MockMvc** - Testes de controllers

---

## 🚀 3. Como Rodar Localmente

### Pré-requisitos
- **Docker** (versão 20.10+)
- **Docker Compose** (versão 2.0+)

### Passo a Passo

1. **Clone o repositório:**
```bash
git clone https://github.com/raulinrivs/fullstack1.git
cd fullstack1
```

2. **Inicie a aplicação com Docker Compose:**
```bash
docker-compose -f docker-compose.dev.yml up -d
```

Isso irá iniciar 3 containers:
- **PostgreSQL** na porta `5432`
- **Backend (Spring Boot)** na porta `8080`
- **Frontend (Vue.js + Nginx)** na porta `80`

3. **Aguarde os containers subirem (30-60 segundos):**
```bash
docker-compose -f docker-compose.dev.yml ps
```

4. **Acesse a aplicação:**
- **Frontend:** http://localhost
- **Backend API:** http://localhost:8080/tasks
- **Swagger UI:** http://localhost:8080/doc/tasklist/v1/api.html
- **Health Check:** http://localhost:8080/actuator/health

### Verificação Rápida

Teste a API diretamente:
```bash
# Listar todas as tarefas
curl http://localhost:8080/tasks

# Criar uma nova tarefa
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Minha primeira tarefa","description":"Testar a API","status":"PENDING"}'
```

### Parar a aplicação:
```bash
docker-compose -f docker-compose.dev.yml down
```

---

## 🧪 4. Como Rodar os Testes

A aplicação possui **24 testes unitários** cobrindo Use Cases e Controllers.

### Opção 1: Com Docker (Recomendado)

```bash
# Build da imagem com os testes
docker-compose -f docker-compose.dev.yml build backend

# Os testes são executados automaticamente durante o build
# Resultado aparece nos logs do build
```

### Opção 2: Localmente (requer Java 21)

```bash
cd jtech-tasklist-backend

# Executar todos os testes
./gradlew test

# Executar testes com relatório de cobertura
./gradlew test jacocoTestReport

# Ver relatório HTML
open build/reports/tests/test/index.html
```

### Estrutura de Testes

**CreateTasklistUseCaseTest.java** (10 testes)
- Testa a camada de lógica de negócio
- Mocks do repository
- Validações de regras de negócio

**CreateTasklistControllerTest.java** (14 testes)
- Testa os endpoints REST
- MockMvc para simular requisições HTTP
- Validações de status codes e payloads

---

## 📁 5. Estrutura de Pastas

```
fullstack1/
├── jtech-tasklist-backend/           # Backend Spring Boot
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/br/com/jtech/tasklist/
│   │   │   │   ├── adapters/              # Camada de Adaptadores
│   │   │   │   │   ├── input/
│   │   │   │   │   │   ├── controllers/  # REST Controllers
│   │   │   │   │   │   │   └── CreateTasklistController.java
│   │   │   │   │   │   └── protocols/    # DTOs (Request/Response)
│   │   │   │   │   │       ├── TasklistRequest.java
│   │   │   │   │   │       └── TasklistResponse.java
│   │   │   │   │   └── output/
│   │   │   │   │       └── repositories/  # Spring Data JPA
│   │   │   │   │           ├── TasklistRepository.java
│   │   │   │   │           └── entities/
│   │   │   │   │               └── TasklistEntity.java
│   │   │   │   ├── application/           # Camada de Aplicação
│   │   │   │   │   └── core/
│   │   │   │   │       ├── domains/      # Modelos de Domínio
│   │   │   │   │       │   ├── Tasklist.java
│   │   │   │   │       │   └── TaskStatus.java
│   │   │   │   │       └── usecases/     # Lógica de Negócio
│   │   │   │   │           └── CreateTasklistUseCase.java
│   │   │   │   └── config/               # Configurações
│   │   │   │       └── infra/
│   │   │   │           ├── handlers/
│   │   │   │           │   └── GlobalExceptionHandler.java
│   │   │   │           └── swagger/
│   │   │   │               └── OpenAPI30Configuration.java
│   │   │   └── resources/
│   │   │       └── application.yml       # Configurações Spring
│   │   └── test/                         # Testes Unitários
│   │       └── java/br/com/jtech/tasklist/
│   │           ├── application/core/usecases/
│   │           │   └── CreateTasklistUseCaseTest.java
│   │           └── adapters/input/controllers/
│   │               └── CreateTasklistControllerTest.java
│   ├── build.gradle                      # Dependências Gradle
│   └── Dockerfile                        # Multi-stage build
│
├── jtech-tasklist-frontend/             # Frontend Vue.js
│   ├── src/
│   │   ├── components/                   # Componentes Vue
│   │   │   ├── TaskManagerView.vue      # Página principal
│   │   │   ├── TaskCard.vue             # Card de tarefa
│   │   │   ├── TaskModal.vue            # Modal criar/editar
│   │   │   └── ConfirmModal.vue         # Modal de confirmação
│   │   ├── services/                     # Camada de serviços
│   │   │   ├── httpClient.ts            # Cliente HTTP tipado
│   │   │   └── taskApi.ts               # API de tarefas
│   │   ├── types/                        # Definições TypeScript
│   │   │   ├── task.types.ts
│   │   │   ├── api.types.ts
│   │   │   └── components.types.ts
│   │   └── utils/                        # Utilitários
│   │       ├── validators.ts
│   │       └── helpers.ts
│   ├── package.json
│   ├── nginx.conf                        # Configuração Nginx
│   └── Dockerfile
│
├── init-db/                              # Scripts PostgreSQL
│   └── 01-init.sql
├── docker-compose.dev.yml                # Orquestração Docker
└── README.md
```

### Arquitetura Hexagonal (Ports & Adapters)

```
┌─────────────────────────────────────────────────────────┐
│          ADAPTERS (Input) - Fronteira Externa           │
│    Controllers REST | DTOs | Validação Bean Validation  │
│                     ↓ converte para domínio             │
├─────────────────────────────────────────────────────────┤
│            APPLICATION (Core) - Regras de Negócio       │
│      Domain Models | Use Cases | Business Logic         │
│                     ↓ converte para entidade            │
├─────────────────────────────────────────────────────────┤
│          ADAPTERS (Output) - Persistência               │
│         JPA Entities | Repositories | PostgreSQL        │
└─────────────────────────────────────────────────────────┘
```

---

## 🎯 6. Decisões Técnicas

### Por que PostgreSQL em vez de H2?

**Escolhemos PostgreSQL** pelos seguintes motivos:

1. **Cenário Real de Produção**: H2 é apenas para testes/desenvolvimento. PostgreSQL reflete ambientes reais.
2. **Recursos Avançados**: Suporte a UUID nativo, JSONB, índices complexos, CTEs.
3. **Consistência**: Garantias ACID robustas e transações confiáveis.
4. **Facilidade com Docker**: PostgreSQL containerizado é trivial de configurar e não adiciona complexidade.
5. **Demonstração de Competência**: Mostra conhecimento em bancos relacionais de produção.

### Arquitetura Hexagonal (Clean Architecture)

**Motivo da escolha:**

- **Separação de Responsabilidades**: Domain não depende de frameworks
- **Testabilidade**: Lógica de negócio isolada e facilmente testável
- **Flexibilidade**: Trocar PostgreSQL por MongoDB não afeta o core
- **Manutenibilidade**: Mudanças em infraestrutura não impactam regras de negócio
- **Padrão da Empresa**: Respeita a estrutura pré-existente do projeto

### Builder Pattern + Lombok

- **Imutabilidade**: Objetos criados de forma segura
- **Legibilidade**: Código fluente e autoexplicativo
- **Menos Boilerplate**: `@Builder`, `@Getter`, `@Setter` reduzem código

### Factory Methods (Static `of()`)

```java
public static Tasklist of(TasklistEntity entity) { ... }
public static Tasklist of(TasklistRequest request) { ... }
```

**Vantagens:**
- Encapsula conversões entre camadas
- Nome semântico claro (`of`)
- Facilita testes e manutenção

### Transações com @Transactional

- **Atomicidade**: Rollback automático em exceptions
- **Otimização**: `readOnly = true` para queries
- **Consistência**: Garantia de integridade dos dados

### Bean Validation (JSR-380)

```java
@NotBlank(message = "Title is required")
@Size(max = 255, message = "Title must not exceed 255 characters")
private String title;
```

**Benefícios:**
- Validação declarativa
- Mensagens customizadas
- Integração automática com Spring (`@Valid`)

### GlobalExceptionHandler

- Tratamento centralizado de exceções
- Respostas HTTP padronizadas
- Logs estruturados
- Evita stack traces expostos ao cliente

### Docker Multi-stage Build

```dockerfile
FROM gradle:8.11-jdk21 AS builder  # Build
FROM eclipse-temurin:21-jre-alpine  # Runtime
```

**Vantagens:**
- Imagem final leve (apenas JRE + JAR)
- Build reproduzível
- Segurança (sem ferramentas de build em produção)

---

## 🚀 7. Melhorias Futuras

### Backend

1. **Paginação e Ordenação**
   ```java
   GET /tasks?page=0&size=20&sort=createdAt,desc
   ```
   - Implementar `Pageable` do Spring Data
   - Evitar retornar milhares de registros

2. **Filtros Avançados**
   ```java
   GET /tasks?status=PENDING&title=estudo
   ```
   - Query Methods ou Specifications do JPA
   - Busca por múltiplos critérios

3. **Autenticação e Autorização**
   - Spring Security + JWT
   - Tarefas por usuário (multitenancy)
   - Roles (ADMIN, USER)

4. **Soft Delete**
   ```java
   @Column(name = "deleted_at")
   private LocalDateTime deletedAt;
   ```
   - Não deletar fisicamente
   - Permitir recuperação

5. **Auditoria**
   - `@CreatedBy`, `@LastModifiedBy` com Spring Data JPA Auditing
   - Rastreabilidade de mudanças

6. **Cache**
   - Redis para `findAll()`
   - `@Cacheable` do Spring Cache

7. **Tratamento de Exceções Customizado**
   ```java
   public class TaskNotFoundException extends RuntimeException { }
   ```
   - Exceções específicas do domínio
   - HTTP 404 correto (atualmente 500)

8. **Validações de Negócio**
   - Não permitir status COMPLETED → PENDING
   - Validar datas (due date, reminders)

9. **Testes de Integração**
   - `@SpringBootTest` com Testcontainers
   - Testar com PostgreSQL real

10. **Cobertura de Testes**
    - Objetivo: 80%+ com JaCoCo
    - Testes de domínio (Tasklist.java)

### Frontend

1. **State Management**
   - Pinia para estado global
   - Cache de tarefas

2. **Otimistic Updates**
   - Atualizar UI antes da resposta do servidor
   - Melhor UX

3. **Drag & Drop**
   - Reordenar tarefas
   - Mudar status arrastando

4. **Busca e Filtros**
   - Search bar com debounce
   - Filtros por data, prioridade

5. **Dark Mode**
   - Tema escuro/claro
   - Persistir preferência no localStorage

### DevOps

1. **CI/CD Pipeline**
   - GitHub Actions
   - Testes automatizados em PRs
   - Deploy automático

2. **Monitoramento**
   - Prometheus + Grafana
   - Logs centralizados (ELK Stack)

3. **Healthchecks Robustos**
   - Verificar conexão com DB
   - Endpoint `/actuator/health` detalhado

4. **Documentação Automatizada**
   - OpenAPI/Swagger completo
   - Exemplos de requisições

---

## 📞 Contato

**Desenvolvedor:** Mateus  
**GitHub:** [@raulinrivs](https://github.com/raulinrivs)  
**Projeto:** Desafio Técnico JTech - Fullstack Developer

---

## 📄 Licença

Este projeto foi desenvolvido como parte de um processo seletivo e é de propriedade da JTech Soluções em Informática.

---

**Desenvolvido com ☕ e muito aprendizado!**
