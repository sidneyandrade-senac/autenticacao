# Sistema de Autenticação e Gerenciamento de Clientes

Este é um sistema completo de autenticação e gerenciamento de clientes desenvolvido com Spring Boot, seguindo as melhores práticas de desenvolvimento e arquitetura MVC.

## ?? Funcionalidades

### ?? Autenticação e Autorização
- Login com JWT (JSON Web Token)
- Controle de acesso baseado em roles (ADMIN/USER)
- Autenticação stateless com Spring Security

### ?? Gerenciamento de Clientes
- **ADMIN**: Pode criar, editar, visualizar e desativar clientes
- **USER**: Pode apenas visualizar clientes
- Validação de CPF e Email únicos
- Paginação na listagem de clientes

## ??? Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.7**
- **Spring Security**
- **Spring Data JPA**
- **MySQL 8.0**
- **JWT (JSON Web Token)**
- **Maven**
- **JUnit 5**
- **Mockito**

## ?? Estrutura do Projeto

```
src/
??? main/
?   ??? java/com/autenticacao/
?   ?   ??? config/           # Configurações (Security, CORS, JWT)
?   ?   ??? controller/       # Controllers REST
?   ?   ??? dto/             # Data Transfer Objects
?   ?   ??? entity/          # Entidades JPA
?   ?   ??? enums/           # Enumerações
?   ?   ??? exception/       # Tratamento de exceções
?   ?   ??? repository/      # Repositories JPA
?   ?   ??? service/         # Serviços de negócio
?   ?   ??? util/            # Utilitários (JWT)
?   ??? resources/
?       ??? application.properties
?       ??? data.sql         # Script de inicialização
??? test/                    # Testes unitários e integração
```

## ?? Como Executar

### Pré-requisitos
- Java 21
- MySQL 8.0
- Maven 3.6+

### Configuração do Banco de Dados
1. Crie um schema chamado `veiculos` no MySQL
2. Configure as credenciais no `application.properties`:
   - Usuário: `root`
   - Senha: `root`

### Executando a Aplicação
```bash
# Clone o repositório
git clone [URL_DO_REPOSITORIO]

# Navegue até o diretório do projeto
cd autenticacao

# Execute a aplicação
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## ?? Usuários Padrão

O sistema vem com dois usuários pré-configurados:

| Username | Senha    | Role  |
|----------|----------|-------|
| admin    | admin123 | ADMIN |
| usuario  | admin123 | USER  |

## ?? API Endpoints

### Autenticação
```http
POST /api/v1/public/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

### Clientes (Requer Autenticação)
```http
# Listar clientes (ADMIN/USER)
GET /api/v1/clientes?page=0&size=10&sortBy=nome&sortDir=asc
Authorization: Bearer [TOKEN]

# Buscar cliente por ID (ADMIN/USER)
GET /api/v1/clientes/{id}
Authorization: Bearer [TOKEN]

# Criar cliente (ADMIN)
POST /api/v1/clientes
Authorization: Bearer [TOKEN]
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao@email.com",
  "cpf": "12345678901",
  "telefone": "11987654321",
  "endereco": "Rua das Flores, 123"
}

# Editar cliente (ADMIN)
PUT /api/v1/clientes/{id}
Authorization: Bearer [TOKEN]
Content-Type: application/json

{
  "nome": "João Silva Atualizado",
  "email": "joao.novo@email.com",
  "cpf": "12345678901",
  "telefone": "11987654321",
  "endereco": "Rua das Flores, 456"
}

# Desativar cliente (ADMIN)
DELETE /api/v1/clientes/{id}
Authorization: Bearer [TOKEN]
```

## ?? Executando Testes

```bash
# Executar todos os testes
mvn test

# Executar testes específicos
mvn test -Dtest=ClienteServiceTest
mvn test -Dtest=AuthControllerIntegrationTest
```

### Testes Implementados
- ? Cadastro de cliente
- ? Listar cliente pelo ID
- ? Criar token JWT
- ? Autenticar usuário
- ? Validações de negócio
- ? Testes de integração

## ?? Segurança

### JWT Configuration
- **Chave Secreta**: SENAC
- **Expiração**: 24 horas
- **Algoritmo**: HMAC SHA-256

### Validações
- **CPF**: Formato e unicidade
- **Email**: Formato e unicidade
- **Campos obrigatórios**: Nome, email, CPF
- **Campos opcionais**: Telefone, endereço

### CORS
- **Origem permitida**: `http://localhost:3000`
- **Métodos**: GET, POST, PUT, DELETE, OPTIONS
- **Headers**: Todos permitidos
- **Credentials**: Habilitado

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

## ?? Padrões de Resposta da API

### Sucesso
```json
{
  "status": 200,
  "mensagem": "Operação realizada com sucesso",
  "dados": { ... },
  "timestamp": "2025-11-05T10:30:00"
}
```

### Erro
```json
{
  "status": 400,
  "mensagem": "Erro na operação",
  "dados": null,
  "timestamp": "2025-11-05T10:30:00"
}
```

### Erro de Validação
```json
{
  "status": 400,
  "mensagem": "Dados inválidos",
  "dados": {
    "campo1": "Mensagem de erro",
    "campo2": "Outra mensagem de erro"
  },
  "timestamp": "2025-11-05T10:30:00"
}
```

## ?? Tratamento de Erros

O sistema possui tratamento global de exceções que retorna respostas padronizadas para:
- Erros de validação (400)
- Credenciais inválidas (401)
- Acesso negado (403)
- Recursos não encontrados (404)
- Erros internos (500)

## ?? Documentação Adicional

Para mais informações sobre Spring Boot e suas funcionalidades:
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [JWT Documentation](https://jwt.io/introduction/)

## ????? Desenvolvedor

Sistema desenvolvido seguindo as melhores práticas de desenvolvimento Java com Spring Boot.