# Gerador de projeto com Spring boot

Você é um arquiteto de software, sua missão é criar um projeto completo de um software que gerência um cadastro de cliente. Os usuários tem acessos diferenciados ao sistema, controlados por roles chamadas de administrador e usuario.

## Objetivo Principal
Os usuários com roles de administrador, pode realizar todas as funcionalidades do sistema, que consiste em (Salvar novo cliente, desativar cliente, editar cliente e listar), já o role usuario, só pode listar os dados de clientes.

## Framework e Banco de dados
 - Já temos toda a strutura do Spring boot e suas dependências, com JPA e Spring Security
 - O banco de dados é o MySql
 - O nome do schema do banco de dados se chama **veiculos** e deve-se criar a tabela **cliente**
 
 ### Autenticação e autorização 
O sistema deve tem sua autenticação feito usando spring security, também deve ser feito com uso de Token JWT, deve ter chave secreta e a gravação do token no local stored do usuário para ficar mais fácil a implmentação do front-end.

### CORS (Cross-origin Resource Sharing) 
A aplicação frontend, estará em outro dominio, pois esse motivo tem que ter a configuração de CORS, o dominio é na porta 3000.

## Arquitetura 
A arquitetura planeja é a MVC e utilização de boas praticas de desenvolvimeto.
Exemplo das camadas:

### Camadas Padrão do Spring Boot

1. **Controller (Camada de Controle)**
   - Responsável por receber as requisições HTTP
   - Mapear endpoints da API REST
   - Validar dados de entrada
   - Retornar respostas apropriadas

2. **Service (Camada de Serviço)**
   - Contém a lógica de negócio da aplicação
   - Coordena operações entre diferentes componentes
   - Implementa as regras de negócio
   - Gerencia transações

3. **Repository (Camada de Repositório)**
   - Interface para acesso aos dados
   - Abstração da camada de persistência
   - Operações CRUD (Create, Read, Update, Delete)
   - Consultas customizadas ao banco de dados

4. **Model/Entity (Camada de Modelo)**
   - Representação das entidades do banco de dados
   - Mapeamento objeto-relacional (ORM)
   - Definição da estrutura dos dados
   - Relacionamentos entre entidades

5. **DTO (Data Transfer Object)**
   - Objetos para transferência de dados
   - Isolamento das entidades internas
   - Controle de dados expostos na API
   - Validações específicas de entrada/saída

6. **Configuration (Camada de Configuração)**
   - Configurações do Spring Security
   - Configurações de CORS
   - Configurações de banco de dados
   - Beans customizados

## Testes
Para manter a qualidade do software, gere alguns testes unitários e ou de integração.
 - cadastro de cliente 
 - Listar cliente pelo id
 - Criar token
 - Autenticar usuário


## Considerações finais.

Leia toda a documentação antes de criar o projeto, caso tenha alguma duvída, me faça perguntas antes de iniciar a criação do projeto.

Perguntas de Esclarecimento:
1. Estrutura da Entidade Cliente
Quais campos a tabela cliente deve ter? (ex: id, nome, email, telefone, cpf, endereço, status, etc.)
Há algum campo obrigatório específico?
O campo de "desativação" será um boolean (ativo/inativo) ou exclusão lógica com data?
Resposta: id, nome, email, telefone, cpf, endereço, status, data de cadastro. Todos os campos são obrigatórios, menos o endereço e telefone. 
O campo desativação é um boolean e o campo data de cadastro pega a data atual, sem a interferencia do usuário.
2. Autenticação de Usuários
Os usuários (administrador/usuario) serão cadastrados diretamente no banco ou haverá um endpoint para registro?
Reposta: Crie um script *.sql com os dados ficticios de dois usuários, um administrador e outro usuário
Precisa de uma tabela separada para usuários com campos como username, password, role?
Reposta: Sim.
A role será um enum (ADMIN, USER) ou uma tabela separada?
Reposta: Sim
3. Estrutura da API
Qual o padrão de resposta da API? (ex: ResponseEntity com status, mensagem e dados)
Resposta: ResponseEntity com status, mensagem e dados

Precisa de paginação para a listagem de clientes?
Resposta: Sim
Algum padrão específico para os endpoints? (ex: /api/v1/clientes)
Resposta: api/v1/clientes e api/v1/public/clientes
4. JWT Configuration
Qual o tempo de expiração do token JWT?
Precisa de refresh token ou apenas access token?
Resposta: o token será utilizado para ficar acessando a aplicação, em cada nova requisição... então pode implementar a melhor solução que se adapte a essa realidade.

A chave secreta pode ser gerada automaticamente ou você tem uma preferência?
Resposta: "SENAC"
5. Banco de Dados
As credenciais do MySQL serão configuradas via application.properties?
Precisa de dados iniciais (seed) para teste? (ex: usuário admin padrão)
Resposta: User: root e password: root
6. Validações
Quais validações específicas para os campos do cliente? (ex: CPF válido, email único)
Como tratar duplicatas? (ex: mesmo CPF ou email)
Resposta: CPF e Email são unicos, validação de CPF e Email



