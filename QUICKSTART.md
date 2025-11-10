# 🚀 Guia Rápido de Inicialização - JTech Tasklist

## Iniciar o Projeto (Docker)

### 1. Configurar Variáveis de Ambiente
```bash
cp .env.example .env
```

### 2. Subir os Containers
```bash
# Produção (Frontend + Backend + Database)
docker-compose up -d

# Com pgAdmin para gerenciar banco
docker-compose --profile tools up -d
```

### 3. Verificar Status
```bash
docker-compose ps
```

### 4. Acessar Aplicação
- **Frontend**: http://localhost
- **Backend API**: http://localhost:8080
- **Swagger/OpenAPI**: http://localhost:8080/doc/tasklist/v1/api.html
- **pgAdmin**: http://localhost:5050 (usuário: admin@jtech.com / senha: admin)

## Comandos Úteis

### Ver Logs
```bash
docker-compose logs -f          # Todos os serviços
docker-compose logs -f backend  # Apenas backend
docker-compose logs -f frontend # Apenas frontend
```

### Parar Containers
```bash
docker-compose down
```

### Rebuild Completo
```bash
docker-compose down -v
docker-compose up -d --build
```

### Acessar Container
```bash
docker-compose exec backend bash
docker-compose exec frontend sh
docker-compose exec database psql -U postgres -d tasklist_db
```

## Estrutura de Arquivos Importantes

```
fullstack1/
├── docker-compose.yml                    # Orquestração principal
├── .env.example                          # Template de variáveis
├── init-db/
│   └── 01-init.sql                      # Schema inicial do banco
├── jtech-tasklist-backend/
│   ├── Dockerfile                       # Build do backend
│   └── src/main/resources/application.yml
└── jtech-tasklist-frontend/
    ├── Dockerfile                       # Build do frontend
    ├── nginx.conf                       # Config do Nginx
    └── src/
        ├── types/                       # Interfaces TypeScript
        ├── services/                    # HTTP Client e API
        ├── utils/                       # Funções auxiliares
        └── constants/                   # Constantes da aplicação
```

## Portas Padrão

| Serviço    | Porta | Variável         |
|------------|-------|------------------|
| Frontend   | 80    | FRONTEND_PORT    |
| Backend    | 8080  | BACKEND_PORT     |
| PostgreSQL | 5432  | DB_PORT          |
| pgAdmin    | 5050  | PGADMIN_PORT     |

## Troubleshooting

### Container não sobe
```bash
docker-compose logs <service-name>
docker-compose up -d --build --force-recreate
```

### Banco não conecta
```bash
docker-compose restart database
docker-compose logs database
```

### Limpar tudo e recomeçar
```bash
docker-compose down -v
docker system prune -a
docker-compose up -d --build
```

## Padrões de Projeto Implementados

### Backend
- ✅ Clean Architecture (Ports & Adapters)
- ✅ Hexagonal Architecture
- ✅ Repository Pattern
- ✅ Dependency Injection
- ✅ DTO Pattern

### Frontend
- ✅ Component-Based Architecture
- ✅ Composition API (Vue 3)
- ✅ TypeScript Interfaces
- ✅ Service Layer Pattern
- ✅ Store Pattern (Pinia)
- ✅ HTTP Client Abstraction

### DevOps
- ✅ Multi-stage Docker Builds
- ✅ Docker Compose Orchestration
- ✅ Health Checks
- ✅ Volume Persistence
- ✅ Network Isolation
- ✅ Environment Variables

## Próximos Passos

1. Implementar os controllers no backend
2. Criar componentes Vue no frontend
3. Configurar Pinia stores
4. Adicionar testes unitários
5. Implementar CI/CD

---

📚 **Documentação Completa**: Ver `DOCKER_README.md`
