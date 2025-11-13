# 🧪 Roteiro de Testes - Sistema de Autenticação e Gerenciamento de Clientes

Este documento fornece um guia passo a passo para testar todas as funcionalidades do sistema.

## 📋 Pré-requisitos

### Software Necessário
- ✅ Java 21
- ✅ MySQL 8.0 (ou usar H2 para testes rápidos)
- ✅ Postman, Insomnia ou similar para testes de API
- ✅ Maven (incluído no projeto via wrapper)

### Configuração do Banco de Dados
```sql
-- 1. Criar schema no MySQL
CREATE SCHEMA veiculos;

-- 2. Configurar usuário e senha
-- User: root
-- Password: root
```

## 🚀 Passo 1: Executar a Aplicação

### 1.1 Compilar o Projeto
```bash
cd c:\SENAC\Projeto\autenticacao
.\mvnw.cmd clean compile
```

### 1.2 Executar Testes Unitários
```bash
.\mvnw.cmd test
```

### 1.3 Iniciar a Aplicação
```bash
.\mvnw.cmd spring-boot:run
```

**✅ Verificação:** A aplicação deve iniciar na porta 8080 e exibir no console:
```
Started AutenticacaoApplication in X.XX seconds
```

## 🔐 Passo 2: Testar Autenticação

### 2.1 Login com Usuário Admin

**Endpoint:** `POST http://localhost:8080/api/v1/public/auth/login`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
  "username": "admin",
  "password": "admin123"
}
```

**✅ Resposta Esperada (Status 200):**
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
  "timestamp": "2025-11-05T10:30:00"
}
```

**📝 Ação:** O token está no cookie `Set-Cookie: token=...` (httpOnly)

### 2.2 Login com Usuário Comum

**Endpoint:** `POST http://localhost:8080/api/v1/public/auth/login`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
  "username": "usuario",
  "password": "admin123"
}
```

**✅ Resposta Esperada (Status 200):**
```json
{
  "status": 200,
  "mensagem": "Login realizado com sucesso",
  "dados": {
    "token": null,
    "type": "Bearer",
    "username": "usuario",
    "role": "USER"
  },
  "timestamp": "2025-11-05T10:30:00"
}
```

### 2.3 Teste de Credenciais Inválidas

**Endpoint:** `POST http://localhost:8080/api/v1/public/auth/login`

**Body:**
```json
{
  "username": "admin",
  "password": "senhaErrada"
}
```

**❌ Resposta Esperada (Status 401):**
```json
{
  "status": 401,
  "mensagem": "Credenciais invalidas",
  "dados": null,
  "timestamp": "2025-11-05T10:30:00"
}
```

### 2.4 Logout

**Endpoint:** `POST http://localhost:8080/api/v1/public/auth/logout`

**Headers:**
```
Cookie: token=SEU_TOKEN_AQUI
```

**✅ Resposta Esperada (Status 200):**
```json
{
  "status": 200,
  "mensagem": "Logout realizado com sucesso",
  "dados": null,
  "timestamp": "2025-11-05T10:30:00"
}
```

## 📊 Passo 3: Testar Gerenciamento de Clientes (ADMIN)

**⚠️ Nota:** O cookie com token deve ser enviado automaticamente em todas as requisições.

### 3.1 Criar Cliente

**Endpoint:** `POST http://localhost:8080/api/v1/clientes`

**Headers:**
```
Content-Type: application/json
Cookie: token=SEU_TOKEN_ADMIN_AQUI
```

**Body:**
```json
{
  "nome": "João Silva",
  "email": "joao.silva@email.com",
  "telefone": "11987654321",
  "cpf": "12345678901",
  "endereco": "Rua das Flores, 123"
}
```

**✅ Resposta Esperada (Status 201):**
```json
{
  "status": 200,
  "mensagem": "Cliente criado com sucesso",
  "dados": {
    "id": 1,
    "nome": "João Silva",
    "email": "joao.silva@email.com",
    "telefone": "11987654321",
    "cpf": "12345678901",
    "endereco": "Rua das Flores, 123",
    "status": true,
    "dataCadastro": "2025-11-05T10:30:00"
  },
  "timestamp": "2025-11-05T10:30:00"
}
```

### 3.2 Criar Cliente sem Campos Opcionais

**Endpoint:** `POST http://localhost:8080/api/v1/clientes`

**Body:**
```json
{
  "nome": "Maria Santos",
  "email": "maria.santos@email.com",
  "cpf": "98765432109"
}
```

**✅ Resposta Esperada (Status 201):**
```json
{
  "status": 200,
  "mensagem": "Cliente criado com sucesso",
  "dados": {
    "id": 2,
    "nome": "Maria Santos",
    "email": "maria.santos@email.com",
    "telefone": null,
    "cpf": "98765432109",
    "endereco": null,
    "status": true,
    "dataCadastro": "2025-11-05T10:30:00"
  },
  "timestamp": "2025-11-05T10:30:00"
}
```

### 3.3 Teste de Email Duplicado

**Endpoint:** `POST http://localhost:8080/api/v1/clientes`

**Body:** (Use o mesmo email do teste 3.1)
```json
{
  "nome": "Pedro Oliveira",
  "email": "joao.silva@email.com",
  "cpf": "11122233344"
}
```

**❌ Resposta Esperada (Status 400):**
```json
{
  "status": 400,
  "mensagem": "Email ja esta em uso por outro cliente",
  "dados": null,
  "timestamp": "2025-11-05T10:30:00"
}
```

### 3.4 Teste de CPF Duplicado

**Endpoint:** `POST http://localhost:8080/api/v1/clientes`

**Body:** (Use o mesmo CPF do teste 3.1)
```json
{
  "nome": "Pedro Oliveira",
  "email": "pedro.oliveira@email.com",
  "cpf": "12345678901"
}
```

**❌ Resposta Esperada (Status 400):**
```json
{
  "status": 400,
  "mensagem": "CPF ja esta em uso por outro cliente",
  "dados": null,
  "timestamp": "2025-11-05T10:30:00"
}
```

### 3.5 Teste de Validação de Campos

**Endpoint:** `POST http://localhost:8080/api/v1/clientes`

**Body:**
```json
{
  "nome": "",
  "email": "email-invalido",
  "cpf": ""
}
```

**❌ Resposta Esperada (Status 400):**
```json
{
  "status": 400,
  "mensagem": "Dados invalidos",
  "dados": {
    "nome": "Nome e obrigatorio",
    "email": "Email deve ser valido",
    "cpf": "CPF e obrigatorio"
  },
  "timestamp": "2025-11-05T10:30:00"
}
```

### 3.6 Listar Clientes com Paginação

**Endpoint:** `GET http://localhost:8080/api/v1/clientes?page=0&size=10&sortBy=nome&sortDir=asc`

**Headers:**
```
Cookie: token=SEU_TOKEN_ADMIN_AQUI
```

**✅ Resposta Esperada (Status 200):**
```json
{
  "status": 200,
  "mensagem": "Clientes listados com sucesso",
  "dados": {
    "content": [
      {
        "id": 1,
        "nome": "João Silva",
        "email": "joao.silva@email.com",
        "telefone": "11987654321",
        "cpf": "12345678901",
        "endereco": "Rua das Flores, 123",
        "status": true,
        "dataCadastro": "2025-11-05T10:30:00"
      }
    ],
    "pageable": {
      "pageNumber": 0,
      "pageSize": 10
    },
    "totalElements": 1,
    "totalPages": 1,
    "first": true,
    "last": true
  },
  "timestamp": "2025-11-05T10:30:00"
}
```

### 3.7 Buscar Cliente por ID

**Endpoint:** `GET http://localhost:8080/api/v1/clientes/1`

**Headers:**
```
Cookie: token=SEU_TOKEN_ADMIN_AQUI
```

**✅ Resposta Esperada (Status 200):**
```json
{
  "status": 200,
  "mensagem": "Cliente encontrado",
  "dados": {
    "id": 1,
    "nome": "João Silva",
    "email": "joao.silva@email.com",
    "telefone": "11987654321",
    "cpf": "12345678901",
    "endereco": "Rua das Flores, 123",
    "status": true,
    "dataCadastro": "2025-11-05T10:30:00"
  },
  "timestamp": "2025-11-05T10:30:00"
}
```

### 3.8 Buscar Cliente Inexistente

**Endpoint:** `GET http://localhost:8080/api/v1/clientes/999`

**❌ Resposta Esperada (Status 400):**
```json
{
  "status": 400,
  "mensagem": "Cliente nao encontrado ou inativo",
  "dados": null,
  "timestamp": "2025-11-05T10:30:00"
}
```

### 3.9 Editar Cliente

**Endpoint:** `PUT http://localhost:8080/api/v1/clientes/1`

**Headers:**
```
Content-Type: application/json
Cookie: token=SEU_TOKEN_ADMIN_AQUI
```

**Body:**
```json
{
  "nome": "João Silva Santos",
  "email": "joao.santos@email.com",
  "telefone": "11999888777",
  "cpf": "12345678901",
  "endereco": "Av. Principal, 456"
}
```

**✅ Resposta Esperada (Status 200):**
```json
{
  "status": 200,
  "mensagem": "Cliente atualizado com sucesso",
  "dados": {
    "id": 1,
    "nome": "João Silva Santos",
    "email": "joao.santos@email.com",
    "telefone": "11999888777",
    "cpf": "12345678901",
    "endereco": "Av. Principal, 456",
    "status": true,
    "dataCadastro": "2025-11-05T10:30:00"
  },
  "timestamp": "2025-11-05T10:30:00"
}
```

### 3.10 Desativar Cliente

**Endpoint:** `DELETE http://localhost:8080/api/v1/clientes/1`

**Headers:**
```
Cookie: token=SEU_TOKEN_ADMIN_AQUI
```

**✅ Resposta Esperada (Status 200):**
```json
{
  "status": 200,
  "mensagem": "Cliente desativado com sucesso",
  "dados": null,
  "timestamp": "2025-11-05T10:30:00"
}
```

## 👤 Passo 4: Testar Permissões de Usuário Comum (USER)

**⚠️ Nota:** Use o cookie de token do usuário comum para todos os testes desta seção.

### 4.1 Listar Clientes (Permitido)

**Endpoint:** `GET http://localhost:8080/api/v1/clientes`

**Headers:**
```
Cookie: token=SEU_TOKEN_USER_AQUI
```

**✅ Resposta Esperada (Status 200):** Lista de clientes ativos

### 4.2 Buscar Cliente por ID (Permitido)

**Endpoint:** `GET http://localhost:8080/api/v1/clientes/1`

**Headers:**
```
Cookie: token=SEU_TOKEN_USER_AQUI
```

**✅ Resposta Esperada (Status 200):** Dados do cliente

### 4.3 Criar Cliente (Negado)

**Endpoint:** `POST http://localhost:8080/api/v1/clientes`

**Headers:**
```
Content-Type: application/json
Cookie: token=SEU_TOKEN_USER_AQUI
```

**Body:**
```json
{
  "nome": "Teste",
  "email": "teste@email.com",
  "cpf": "00000000000"
}
```

**❌ Resposta Esperada (Status 403):**
```json
{
  "status": 403,
  "mensagem": "Acesso negado",
  "dados": null,
  "timestamp": "2025-11-05T10:30:00"
}
```

### 4.4 Editar Cliente (Negado)

**Endpoint:** `PUT http://localhost:8080/api/v1/clientes/1`

**❌ Resposta Esperada (Status 403):** Acesso negado

### 4.5 Desativar Cliente (Negado)

**Endpoint:** `DELETE http://localhost:8080/api/v1/clientes/1`

**❌ Resposta Esperada (Status 403):** Acesso negado

## 🚫 Passo 5: Testar Acesso sem Token

### 5.1 Tentar Acessar Endpoint Protegido

**Endpoint:** `GET http://localhost:8080/api/v1/clientes`

**Headers:** (Sem Cookie)

**❌ Resposta Esperada (Status 401):** Acesso não autorizado

## ⏰ Passo 6: Testar Expiração de Token

### 6.1 Aguardar Expiração
**⚠️ Nota:** O token expira em 24 horas. Para teste rápido, você pode alterar a configuração `app.jwt.expiration` para um valor menor (ex: 60000 = 1 minuto).

### 6.2 Usar Token Expirado

**Endpoint:** `GET http://localhost:8080/api/v1/clientes`

**Headers:**
```
Cookie: token=TOKEN_EXPIRADO
```

**❌ Resposta Esperada (Status 401):** Token inválido ou expirado

## 🌐 Passo 7: Testar CORS

### 7.1 Verificar Headers CORS
Execute a aplicação e faça uma requisição do frontend na porta 3000. Os headers CORS devem estar presentes:

```
Access-Control-Allow-Origin: http://localhost:3000
Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS
Access-Control-Allow-Headers: *
Access-Control-Allow-Credentials: true
```

## 🎯 Passo 8: Cenários de Teste Completos

### 8.1 Fluxo Completo Admin
1. ✅ Login como admin
2. ✅ Criar 3 clientes
3. ✅ Listar clientes com paginação
4. ✅ Editar um cliente
5. ✅ Buscar cliente por ID
6. ✅ Desativar um cliente
7. ✅ Verificar que cliente desativado não aparece na listagem

### 8.2 Fluxo Completo User
1. ✅ Login como usuário comum
2. ✅ Listar clientes (apenas visualização)
3. ✅ Buscar cliente por ID
4. ❌ Tentar criar cliente (deve falhar)
5. ❌ Tentar editar cliente (deve falhar)
6. ❌ Tentar desativar cliente (deve falhar)

### 8.3 Fluxo de Validações
1. ❌ Tentar criar cliente com email duplicado
2. ❌ Tentar criar cliente com CPF duplicado
3. ❌ Tentar criar cliente com dados inválidos
4. ✅ Verificar mensagens de erro apropriadas

## 🔧 Comandos Úteis para Debugging

### Verificar Logs da Aplicação
```bash
# Os logs aparecem no console onde a aplicação está executando
# Procure por linhas com "ERROR", "WARN" ou exceções
```

### Reiniciar Aplicação
```bash
# Para parar: Ctrl+C no terminal
# Para iniciar novamente:
.\mvnw.cmd spring-boot:run
```

### Verificar Banco de Dados
```sql
-- Conectar no MySQL e verificar dados
USE veiculos;
SELECT * FROM usuario;
SELECT * FROM cliente;
```

## ✅ Checklist de Testes

### Autenticação
- [ ] Login admin com sucesso
- [ ] Login usuário com sucesso
- [ ] Login com credenciais inválidas
- [ ] Logout com sucesso
- [ ] Acesso sem token
- [ ] Token expirado

### CRUD Clientes (Admin)
- [ ] Criar cliente com todos os campos
- [ ] Criar cliente apenas com campos obrigatórios
- [ ] Listar clientes com paginação
- [ ] Buscar cliente por ID
- [ ] Editar cliente
- [ ] Desativar cliente
- [ ] Buscar cliente inexistente

### Validações
- [ ] Email duplicado
- [ ] CPF duplicado
- [ ] Campos obrigatórios
- [ ] Formato de email
- [ ] Formato de CPF

### Permissões (User)
- [ ] Listar clientes (permitido)
- [ ] Buscar por ID (permitido)
- [ ] Criar cliente (negado)
- [ ] Editar cliente (negado)
- [ ] Desativar cliente (negado)

### CORS
- [ ] Headers CORS corretos
- [ ] Requisições do frontend (porta 3000)

## 🎉 Resultado Esperado

Após executar todos os testes, você deve ter verificado:

1. ✅ **Autenticação JWT com Cookie httpOnly funcionando**
2. ✅ **Controle de acesso por roles**
3. ✅ **CRUD completo para administradores**
4. ✅ **Restrições para usuários comuns**
5. ✅ **Validações de dados**
6. ✅ **Paginação**
7. ✅ **Tratamento de erros**
8. ✅ **CORS configurado**

**🎊 Sistema 100% funcional e testado!**

---

## 📝 Como Evitar Corrupção de Encoding

### No VS Code:
1. Abra **Settings** (Ctrl+,)
2. Procure por "encoding"
3. Configure: `"files.encoding": "utf8"`
4. Configure: `"files.autoGuessEncoding": false`

### Ao Salvar Arquivos:
- **Sempre use UTF-8** (sem BOM)
- No VS Code: canto inferior direito mostra o encoding
- Se aparecer "UTF-8 with BOM", clique e escolha "UTF-8"

### Ao Criar Arquivos via PowerShell:
```powershell
# Use sempre -Encoding UTF8
[System.IO.File]::WriteAllText($path, $content, [System.Text.UTF8Encoding]::new($false))
```
