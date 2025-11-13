# 📚 Documentação - Sistema de Autenticação JWT

Bem-vindo à documentação completa do **Sistema de Autenticação JWT com Spring Boot**!

Este índice organiza todos os documentos disponíveis para facilitar a navegação e o aprendizado.

---

## 🎯 Visão Geral

Este projeto é um sistema completo de autenticação JWT desenvolvido com **Spring Boot 3.5.7** e **Java 21**, implementando autenticação baseada em **Cookie httpOnly** para máxima segurança.

**Principais características:**
- 🔐 Autenticação JWT com Cookie httpOnly
- 👥 Controle de acesso baseado em roles (ADMIN/USER)
- 📊 CRUD completo de clientes com paginação
- 🛡️ Spring Security com validação de tokens
- 🌐 CORS configurado para integração frontend
- ✅ Validações de dados e tratamento de erros

---

## 📖 Documentação Disponível

### 1. 🎨 [Guia de Integração Frontend](FRONTEND.md)

**Público-alvo:** Desenvolvedores frontend (React, Vanilla JS)

**Conteúdo:**
- ✅ Conceitos fundamentais de autenticação com cookies
- ✅ O que é `withCredentials` e por que usar
- ✅ Implementação passo a passo com React e Axios
- ✅ Exemplos completos com Vanilla JavaScript
- ✅ Proteção de rotas e gerenciamento de sessão
- ✅ Segurança XSS e sanitização de dados
- ✅ Troubleshooting e solução de problemas comuns

**Ideal para:** Desenvolvedores que precisam integrar o frontend com a API de autenticação.

---

### 2. 🧪 [Roteiro de Testes Completo](ROTEIRO_TESTES.md)

**Público-alvo:** Testadores, QA, desenvolvedores

**Conteúdo:**
- ✅ Pré-requisitos e configuração do ambiente
- ✅ Testes de autenticação (login, logout, tokens)
- ✅ Testes de CRUD de clientes (criar, listar, editar, desativar)
- ✅ Validação de permissões por role (ADMIN vs USER)
- ✅ Testes de validação de dados e erros
- ✅ Verificação de CORS e expiração de tokens
- ✅ Cenários completos de fluxos de usuário
- ✅ Checklist de testes e comandos úteis

**Ideal para:** Garantir que todas as funcionalidades estão funcionando corretamente.

---

### 3. 🔐 [JWT: HMAC SHA-256 vs RSA](JWT_HMAC_vs_RSA.md)

**Público-alvo:** Desenvolvedores, arquitetos de software

**Conteúdo:**
- ✅ Comparação detalhada entre HMAC e RSA
- ✅ Justificativa da escolha de HMAC SHA-256
- ✅ Quando usar cada abordagem
- ✅ Nossa implementação atual (código completo)
- ✅ Exemplo de implementação RSA (para comparação)
- ✅ Fluxos de autenticação ilustrados
- ✅ Vantagens e desvantagens de cada método

**Ideal para:** Entender decisões arquiteturais e quando migrar para RSA.

---

## 🚀 Início Rápido

### Para Desenvolvedores Backend:

1. **Clone o repositório**
   ```bash
   git clone https://github.com/sidneyandrade-senac/autenticacao.git
   cd autenticacao
   ```

2. **Configure o banco de dados**
   ```sql
   CREATE SCHEMA veiculos;
   ```

3. **Execute a aplicação**
   ```bash
   .\mvnw.cmd spring-boot:run
   ```

4. **Siga o** [Roteiro de Testes](ROTEIRO_TESTES.md) para validar

### Para Desenvolvedores Frontend:

1. **Leia o** [Guia de Integração Frontend](FRONTEND.md)
2. **Configure seu projeto React/Vanilla JS**
3. **Implemente a autenticação com Cookie httpOnly**
4. **Teste as requisições com `withCredentials: true`**

---

## 🛠️ Tecnologias Utilizadas

### Backend
- ☕ **Java 21** - Linguagem de programação
- 🍃 **Spring Boot 3.5.7** - Framework principal
- 🔐 **Spring Security** - Segurança e autenticação
- 🎫 **JJWT 0.12.6** - Geração e validação de JWT
- 💾 **MySQL 8.0** - Banco de dados
- 🧪 **JUnit 5** - Testes unitários

### Frontend (Exemplos)
- ⚛️ **React** - Biblioteca UI
- 📡 **Axios** - Cliente HTTP
- 🔄 **React Router** - Navegação

---

## 📂 Estrutura do Projeto

```
autenticacao/
├── src/
│   ├── main/
│   │   ├── java/com/autenticacao/
│   │   │   ├── config/         # Configurações (Security, CORS)
│   │   │   ├── controller/     # REST Controllers
│   │   │   ├── model/          # Entidades JPA
│   │   │   ├── repository/     # Repositories Spring Data
│   │   │   ├── service/        # Lógica de negócio
│   │   │   ├── security/       # JWT, filtros, autenticação
│   │   │   ├── dto/            # Data Transfer Objects
│   │   │   └── exception/      # Tratamento de exceções
│   │   └── resources/
│   │       └── application.properties
│   └── test/                   # Testes unitários
├── doc/                        # 📚 Documentação (você está aqui!)
│   ├── README.md               # Este arquivo
│   ├── FRONTEND.md             # Guia frontend
│   ├── ROTEIRO_TESTES.md       # Roteiro de testes
│   └── JWT_HMAC_vs_RSA.md      # Comparação HMAC vs RSA
├── pom.xml                     # Dependências Maven
└── mvnw.cmd                    # Maven Wrapper (Windows)
```

---

## 🔗 Links Úteis

### Documentação Externa
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Security Reference](https://docs.spring.io/spring-security/reference/index.html)
- [JWT.io - Introduction to JWT](https://jwt.io/introduction)
- [JJWT Library](https://github.com/jwtk/jjwt)
- [React Documentation](https://react.dev/)
- [Axios Documentation](https://axios-http.com/docs/intro)

### Ferramentas Recomendadas
- [Postman](https://www.postman.com/) - Testar APIs
- [MySQL Workbench](https://www.mysql.com/products/workbench/) - Gerenciar banco de dados
- [VS Code](https://code.visualstudio.com/) - Editor de código
- [IntelliJ IDEA](https://www.jetbrains.com/idea/) - IDE Java

---

## 📝 Credenciais de Teste

A aplicação vem com dois usuários pré-cadastrados:

| Username | Password | Role | Permissões |
|----------|----------|------|------------|
| `admin` | `admin123` | ADMIN | Todas (criar, ler, editar, deletar) |
| `usuario` | `admin123` | USER | Apenas leitura (listar, buscar) |

---

## 🎓 Informações do Projeto

**Instituição:** SENAC  
**Disciplina:** Desenvolvimento de Aplicações Web  
**Objetivo:** Projeto educacional para aprendizado de autenticação JWT com Spring Boot  
**Autor:** Sidney Andrade  

---

## 🤝 Contribuindo

Este é um projeto educacional. Sugestões e melhorias são bem-vindas!

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/MinhaFeature`)
3. Commit suas mudanças (`git commit -m 'Adiciona MinhaFeature'`)
4. Push para a branch (`git push origin feature/MinhaFeature`)
5. Abra um Pull Request

---

## 📞 Suporte

**Encontrou algum problema?**
- Consulte a seção [Troubleshooting](FRONTEND.md#troubleshooting) no guia frontend
- Revise o [Roteiro de Testes](ROTEIRO_TESTES.md) para verificar configurações
- Verifique os logs da aplicação no console

---

## ✅ Checklist de Aprendizado

Após estudar toda a documentação, você deverá ser capaz de:

- [ ] Entender como funciona autenticação JWT
- [ ] Configurar Spring Security com JWT
- [ ] Implementar Cookie httpOnly no backend
- [ ] Integrar frontend com API usando `withCredentials`
- [ ] Proteger rotas por roles (ADMIN/USER)
- [ ] Validar tokens JWT
- [ ] Implementar CRUD completo com paginação
- [ ] Tratar erros e validações
- [ ] Configurar CORS corretamente
- [ ] Testar todas as funcionalidades
- [ ] Compreender diferenças entre HMAC e RSA
- [ ] Proteger aplicação contra XSS

---

## 🎯 Próximos Passos

Após dominar o conteúdo desta documentação:

1. 📚 Implemente **Refresh Tokens** para sessões longas
2. 🔄 Adicione **rotação de tokens** para maior segurança
3. 📧 Implemente **recuperação de senha** via email
4. 👥 Adicione **cadastro de novos usuários**
5. 🔐 Implemente **autenticação multi-fator (MFA)**
6. 📊 Adicione **logs de auditoria** de acesso
7. 🌐 Migre para **microserviços** (considere RSA)
8. ☁️ Faça **deploy** na nuvem (AWS, Azure, Heroku)

---

**🎊 Bons estudos e boa sorte no aprendizado!**

**🎓 Projeto Educacional - SENAC**  
**Sistema de Autenticação JWT com Spring Boot**
