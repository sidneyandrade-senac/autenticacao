# ?? Sistema de Autentica??o e Gerenciamento de Clientes

Este ? um sistema completo de autentica??o e gerenciamento de clientes desenvolvido com Spring Boot, seguindo as melhores pr?ticas de desenvolvimento e arquitetura MVC.

---

## ? Funcionalidades

### ?? Autentica??o e Autoriza??o
- Login com JWT (JSON Web Token)
- **Cookie httpOnly** para m?xima seguran?a
- Controle de acesso baseado em roles (ADMIN/USER)
- Autentica??o stateless com Spring Security
- Logout com remo??o de cookie

### ?? Gerenciamento de Clientes
- **ADMIN**: Pode criar, editar, visualizar e desativar clientes
- **USER**: Pode apenas visualizar clientes
- Valida??o de CPF e Email ?nicos
- Pagina??o na listagem de clientes
- Soft delete (desativa??o l?gica)

---

## ??? Tecnologias Utilizadas

- **Java 21** - Linguagem de programa??o
- **Spring Boot 3.5.7** - Framework principal
- **Spring Security** - Seguran?a e autentica??o
- **Spring Data JPA** - Persist?ncia de dados
- **MySQL 8.0** - Banco de dados relacional
- **JJWT 0.12.6** - Gera??o e valida??o de JWT
- **Maven** - Gerenciador de depend?ncias
- **JUnit 5** - Framework de testes
- **Mockito** - Mock para testes

---

## ?? Estrutura do Projeto

```
src/
ÃÄÄ main/
³   ÃÄÄ java/com/autenticacao/
³   ³   ÃÄÄ config/           # Configura??es (Security, CORS, JWT)
³   ³   ÃÄÄ controller/       # Controllers REST
³   ³   ÃÄÄ dto/             # Data Transfer Objects
³   ³   ÃÄÄ entity/          # Entidades JPA
³   ³   ÃÄÄ enums/           # Enumera??es
³   ³   ÃÄÄ exception/       # Tratamento de exce??es
³   ³   ÃÄÄ repository/      # Repositories JPA
³   ³   ÃÄÄ service/         # Servi?os de neg?cio
³   ³   ÀÄÄ util/            # Utilit?rios (JWT)
³   ÀÄÄ resources/
³       ÃÄÄ application.properties
³       ÀÄÄ data.sql         # Script de inicializa??o
ÃÄÄ test/                    # Testes unit?rios e integra??o
ÀÄÄ doc/                     # ?? Documenta??o completa
    ÃÄÄ README.md            # ?ndice da documenta??o
    ÃÄÄ FRONTEND.md          # Guia de integra??o frontend
    ÃÄÄ ROTEIRO_TESTES.md    # Roteiro completo de testes
    ÀÄÄ JWT_HMAC_vs_RSA.md   # Compara??o de algoritmos
```

---

## ?? Como Executar

### Pr?-requisitos
- ? Java 21
- ?? MySQL 8.0
- ?? Maven 3.6+

### Configura??o do Banco de Dados
```sql
-- 1. Criar schema no MySQL
CREATE SCHEMA veiculos;

-- 2. Configurar credenciais no application.properties
-- User: root
-- Password: root
```

### Executando a Aplica??o
```bash
# Clone o reposit?rio
git clone https://github.com/sidneyandrade-senac/autenticacao.git

# Navegue at? o diret?rio do projeto
cd autenticacao

# Compile o projeto
.\mvnw.cmd clean compile

# Execute a aplica??o
.\mvnw.cmd spring-boot:run
```

A aplica??o estar? dispon?vel em: `http://localhost:8080`

---

## ?? Usu?rios Padr?o

O sistema vem com dois usu?rios pr?-configurados:

| Username | Senha    | Role  | Permiss?es |
|----------|----------|-------|------------|
| `admin`    | `admin123` | ADMIN | Todas (CRUD completo) |
| `usuario`  | `admin123` | USER  | Apenas leitura |

---

## ?? API Endpoints

### ?? Autentica??o

#### Login
```http
POST /api/v1/public/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

**Resposta:**
```json
{
  "status": 200,
  "mensagem": "Login realizado com sucesso",
  "dados": {
    "token": null,
    "type": "Bearer",
    "username": "admin",
    "role": "ADMIN"
  },
  "timestamp": "2025-11-13T10:30:00"
}
```
**Nota:** O token ? enviado no cookie `Set-Cookie: token=...` (httpOnly)

#### Logout
```http
POST /api/v1/public/auth/logout
Cookie: token=SEU_TOKEN_AQUI
```

### ?? Clientes (Requer Autentica??o)

**Nota:** O cookie com token ? enviado automaticamente pelo navegador.

#### Listar Clientes (ADMIN/USER)
```http
GET /api/v1/clientes?page=0&size=10&sortBy=nome&sortDir=asc
Cookie: token=SEU_TOKEN_AQUI
```

#### Buscar Cliente por ID (ADMIN/USER)
```http
GET /api/v1/clientes/{id}
Cookie: token=SEU_TOKEN_AQUI
```

#### Criar Cliente (ADMIN)
```http
POST /api/v1/clientes
Cookie: token=SEU_TOKEN_AQUI
Content-Type: application/json

{
  "nome": "Jo?o Silva",
  "email": "joao@email.com",
  "cpf": "12345678901",
  "telefone": "11987654321",
  "endereco": "Rua das Flores, 123"
}
```

#### Editar Cliente (ADMIN)
```http
PUT /api/v1/clientes/{id}
Cookie: token=SEU_TOKEN_AQUI
Content-Type: application/json

{
  "nome": "Jo?o Silva Atualizado",
  "email": "joao.novo@email.com",
  "cpf": "12345678901",
  "telefone": "11987654321",
  "endereco": "Rua das Flores, 456"
}
```

#### Desativar Cliente (ADMIN)
```http
DELETE /api/v1/clientes/{id}
Cookie: token=SEU_TOKEN_AQUI
```

---

## ?? Executando Testes

```bash
# Executar todos os testes
.\mvnw.cmd test

# Executar testes espec?ficos
.\mvnw.cmd test -Dtest=ClienteServiceTest
.\mvnw.cmd test -Dtest=AuthControllerIntegrationTest

# Executar testes com relat?rio de cobertura
.\mvnw.cmd test jacoco:report
```

### Testes Implementados
- ? Cadastro de cliente
- ? Listar cliente pelo ID
- ? Criar token JWT
- ? Autenticar usu?rio
- ? Valida??es de neg?cio
- ? Testes de integra??o

---

## ?? Seguran?a

### JWT Configuration
- **Algoritmo**: HMAC SHA-256 (chave sim?trica)
- **Armazenamento**: Cookie httpOnly (n?o acess?vel via JavaScript)
- **Expira??o**: 24 horas (86400000 ms)
- **Chave Secreta**: Configurada em `application.properties`

### Valida??es
- **CPF**: Formato e unicidade
- **Email**: Formato (@) e unicidade
- **Campos obrigat?rios**: Nome, email, CPF
- **Campos opcionais**: Telefone, endere?o

### CORS
- **Origem permitida**: `http://localhost:*` (todas as portas)
- **M?todos**: GET, POST, PUT, DELETE, OPTIONS
- **Headers**: Todos permitidos (*)
- **Credentials**: Habilitado (permite cookies)

### Prote??o XSS
- Cookie httpOnly impede acesso via JavaScript
- React automaticamente escapa valores renderizados
- Valida??o rigorosa de entrada de dados

---

## ?? Modelo de Dados

### Usuario
```sql
CREATE TABLE usuario (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'USER') NOT NULL
);
```

### Cliente
```sql
CREATE TABLE cliente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    telefone VARCHAR(20),
    cpf VARCHAR(11) UNIQUE NOT NULL,
    endereco TEXT,
    status BOOLEAN NOT NULL DEFAULT TRUE,
    data_cadastro DATETIME NOT NULL
);
```

---

## ?? Padr?es de Resposta da API

### Sucesso (2xx)
```json
{
  "status": 200,
  "mensagem": "Opera??o realizada com sucesso",
  "dados": { ... },
  "timestamp": "2025-11-13T10:30:00"
}
```

### Erro de Cliente (4xx)
```json
{
  "status": 400,
  "mensagem": "Erro na opera??o",
  "dados": null,
  "timestamp": "2025-11-13T10:30:00"
}
```

### Erro de Valida??o (400)
```json
{
  "status": 400,
  "mensagem": "Dados inv?lidos",
  "dados": {
    "nome": "Nome ? obrigat?rio",
    "email": "Email deve ser v?lido"
  },
  "timestamp": "2025-11-13T10:30:00"
}
```

### Erro de Autentica??o (401)
```json
{
  "status": 401,
  "mensagem": "Credenciais inv?lidas",
  "dados": null,
  "timestamp": "2025-11-13T10:30:00"
}
```

### Erro de Autoriza??o (403)
```json
{
  "status": 403,
  "mensagem": "Acesso negado",
  "dados": null,
  "timestamp": "2025-11-13T10:30:00"
}
```

---

## ?? Tratamento de Erros

O sistema possui tratamento global de exce??es (`GlobalExceptionHandler`) que retorna respostas padronizadas para:

- ? Erros de valida??o (400 Bad Request)
- ? Credenciais inv?lidas (401 Unauthorized)
- ? Acesso negado (403 Forbidden)
- ? Recursos n?o encontrados (404 Not Found)
- ? Conflito de dados (409 Conflict)
- ? Erros internos (500 Internal Server Error)

---

## ?? Documenta??o Completa

Este README fornece uma vis?o t?cnica do projeto. Para documenta??o completa e guias detalhados, acesse:

?? **[doc/README.md](doc/README.md)** - ?ndice completo da documenta??o com:
- ?? Guia de integra??o frontend (React, Vanilla JS)
- ?? Roteiro completo de testes
- ?? Compara??o HMAC vs RSA
- ?? Tutoriais passo a passo
- ? Checklists e refer?ncias

---

## ?? Refer?ncias Externas

### Documenta??o Oficial
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [Spring Data JPA Documentation](https://spring.io/projects/spring-data-jpa)
- [JWT Documentation](https://jwt.io/introduction/)
- [JJWT Library](https://github.com/jwtk/jjwt)

### Ferramentas Recomendadas
- [Postman](https://www.postman.com/) - Testar APIs REST
- [MySQL Workbench](https://www.mysql.com/products/workbench/) - Gerenciar banco de dados
- [IntelliJ IDEA](https://www.jetbrains.com/idea/) - IDE Java recomendada
- [VS Code](https://code.visualstudio.com/) - Editor de c?digo

---

## ?? Informa??es Acad?micas

**Institui??o:** SENAC  
**Disciplina:** Desenvolvimento de Aplica??es Web  
**Objetivo:** Projeto educacional para aprendizado de:
- Autentica??o JWT com Spring Boot
- Cookie httpOnly para seguran?a
- Spring Security e controle de acesso
- Arquitetura REST API
- Boas pr?ticas de desenvolvimento

**Autor:** Sidney Andrade  
**Ano:** 2025

---

## ?? Contribuindo

Este ? um projeto educacional. Sugest?es e melhorias s?o bem-vindas!

1. Fa?a um fork do projeto
2. Crie uma branch (`git checkout -b feature/MinhaFeature`)
3. Commit suas mudan?as (`git commit -m 'Adiciona MinhaFeature'`)
4. Push para a branch (`git push origin feature/MinhaFeature`)
5. Abra um Pull Request

---

## ?? Licen?a

Este projeto ? de c?digo aberto para fins educacionais.

---

## ?? Suporte

**Problemas ou d?vidas?**
1. Consulte a [documenta??o completa](doc/README.md)
2. Verifique o [roteiro de testes](doc/ROTEIRO_TESTES.md)
3. Revise o [guia de troubleshooting](doc/FRONTEND.md#troubleshooting)
4. Abra uma issue no GitHub

---

**?? Desenvolvido com ?? para aprendizado em Spring Boot!**

**?? Projeto Educacional - SENAC**
