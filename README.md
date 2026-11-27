# Como iniciar o projeto

## 1. Tudo com Docker

**Pré-requisito:** Docker Desktop (ou Docker Engine) com Docker Compose.

Na raiz do projeto, execute:

```powershell
docker compose up --build
```

Esse comando cria e inicia a API, o PostgreSQL e o pgAdmin. Na primeira execução, a imagem da API é compilada.

Neste modo, **não altere `SPRING_DATASOURCE_URL`**: a API usa o nome `postgres` para encontrar o banco dentro da rede Docker.

- API: http://localhost:8080
- pgAdmin: http://localhost:15432
  - E-mail: `admin@admin.com`
  - Senha: `admin`

Para encerrar, pressione `Ctrl+C`. Para remover os containers depois, execute `docker compose down`.

## 2. Banco e pgAdmin no Docker; API na máquina local

**Pré-requisitos:** Docker Compose e Java 21. As dependências da API são gerenciadas pelo Maven Wrapper do projeto.

Na raiz do projeto, inicie somente o banco e o pgAdmin:

```powershell
docker compose up -d postgres pgadmin
```

O PostgreSQL ficará disponível em `localhost:5432`, com banco `concessionaria_db`, usuário `postgres` e senha `postgres`. O pgAdmin ficará em http://localhost:15432 (e-mail `admin@admin.com`, senha `admin`).

### Configuração obrigatória da API local

Como a API será executada fora do Docker, altere `SPRING_DATASOURCE_URL` para apontar ao banco publicado na máquina local. No PowerShell, execute esta linha no terminal em que iniciará a API:

Essa variável sobrescreve `spring.datasource.url` do `application.yaml` somente para os processos iniciados nesse terminal. **Não é necessário editar o YAML**; assim, a configuração original continua funcionando quando a API roda no Docker.

```powershell
$env:SPRING_DATASOURCE_URL = "jdbc:postgresql://localhost:5432/concessionaria_db"
```

Depois, na raiz do projeto e no mesmo terminal, inicie a API:

```powershell
.\mvnw.cmd spring-boot:run
```

API: http://localhost:8080

Para encerrar a API, pressione `Ctrl+C`. Para parar o banco e o pgAdmin:

```powershell
docker compose down
```

## 3. Sem Docker: banco e API na máquina local

**Pré-requisitos:** Java 21, PostgreSQL instalado e disponível em `localhost:5432`.

No PostgreSQL local, crie o banco `concessionaria_db` e configure o usuário `postgres` com senha `postgres`, conforme a configuração da aplicação. Por exemplo, conecte-se como administrador:

```powershell
psql -U postgres -h localhost
```

No prompt do PostgreSQL, execute:

```sql
ALTER USER postgres WITH PASSWORD 'postgres';
CREATE DATABASE concessionaria_db;
```

Saia do prompt com `\q`. Se o banco já existir, não execute novamente o comando `CREATE DATABASE`.

### Configuração obrigatória da API local

Como a API será executada fora do Docker, altere `SPRING_DATASOURCE_URL` para apontar ao PostgreSQL local. No PowerShell, execute esta linha no terminal em que iniciará a API:

Essa variável sobrescreve `spring.datasource.url` do `application.yaml` somente para os processos iniciados nesse terminal. **Não é necessário editar o YAML**; a configuração original da aplicação continua apontando para o PostgreSQL quando ela roda no Docker.

```powershell
$env:SPRING_DATASOURCE_URL = "jdbc:postgresql://localhost:5432/concessionaria_db"
```

Depois, na raiz do projeto e no mesmo terminal, inicie a API:

```powershell
.\mvnw.cmd spring-boot:run
```

API: http://localhost:8080

O Flyway cria/atualiza as tabelas da aplicação na inicialização. Para encerrar, pressione `Ctrl+C`.
