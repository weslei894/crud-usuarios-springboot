# CRUD Usuários API

API REST desenvolvida com Java e Spring Boot para gerenciamento de usuários.

## Tecnologias utilizadas

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

## Funcionalidades

- Listar usuários
- Cadastrar usuários
- Atualizar usuários
- Excluir usuários

## Endpoints

### Listar usuários

GET /usuarios

### Criar usuário

POST /usuarios

```json
{
  "nome": "João",
  "email": "joao@email.com"
}
