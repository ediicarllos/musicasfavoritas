# API de Músicas Favoritas

API REST simples para gerenciar suas músicas favoritas, feita com *Spring Boot e Java*.
Permite adicionar, listar, atualizar e remover músicas, com validação de dados e armazenamento em banco de dados (H2).


# Tecnologias Usadas

Java 17
Spring Boot
Spring Web
Spring Data JPA
Hibernate
H2 Database (em memória)
Maven
Lombok
VS Code / Postman (para testes)


# Como rodar a API

Executar a API
> ./mvnw spring-boot:run

> A API será iniciada em:
http://localhost:8080/api/musicas


# 1. Pré-requisitos

- *Java 17 ou superior* instalado
- (Opcional) Maven, se quiser compilar o projeto


# 2. Clonar ou baixar o projeto

git clone https://github.com/ediicarllos/musicasfavoritas.git
cd musicasfavoritas


*Rotas da API*
GET
/api/musicas
Lista todas as músicas

GET
/api/musicas/{id}
Busca uma música por ID

POST
/api/musicas
Adiciona uma nova música

PUT
/api/musicas/{id}
Atualiza uma música existente

DELETE
/api/musicas/{id}
Remove uma música




# Exemplos de Requisições e Respostas

*1. Adicionar uma música (POST)*

Requisição:
[http](http://localhost:8080/api/musicas)
POST /api/musicas
Content-Type: application/json

{
  "titulo": "Bohemian Rhapsody",
  "artista": "Queen",
  "genero": "Rock"
}

Resposta (201 Created):
json
{
  "id": 1,
  "titulo": "Bohemian Rhapsody",
  "artista": "Queen",
  "genero": "Rock"
}
✅ O campo id é gerado automaticamente.




*2. Listar todas as músicas (GET)*

Requisição:
[http](http://localhost:8080/api/musicas)
GET /api/musicas

Resposta (200 OK):
json
[
  {
    "id": 1,
    "titulo": "Bohemian Rhapsody",
    "artista": "Queen",
    "genero": "Rock"
  },
  {
    "id": 2,
    "titulo": "Imagine",
    "artista": "John Lennon",
    "genero": "Pop"
  }
]




*3. Buscar música por ID (GET)*

Requisição:
[http](http://localhost:8080/api/musicas/1)
GET /api/musicas/1

Resposta (200 OK):
json
{
  "id": 1,
  "titulo": "Bohemian Rhapsody",
  "artista": "Queen",
  "genero": "Rock"
}
❌ Se o ID não existir: 404 Not Found 




*4. Atualizar uma música (PUT)*

Requisição:
[http](http://localhost:8080/api/musicas/1)
PUT /api/musicas/1
Content-Type: application/json
{
  "titulo": "Another One Bites the Dust",
  "artista": "Queen",
  "genero": "Disco"
}

Resposta (200 OK):
json
{
  "id": 1,
  "titulo": "Another One Bites the Dust",
  "artista": "Queen",
  "genero": "Disco"
}
❌ Se o ID não existir: 404 Not Found 




*5. Remover uma música (DELETE)*

Requisição:
[http](http://localhost:8080/api/musicas/1)
DELETE /api/musicas/1

Resposta:
Status: 204 No Content
Corpo: vazio
❌ Se o ID não existir: 404 Not Found




# Validação de Dados

A API valida os campos obrigatórios:

titulo → obrigatório, máximo 100 caracteres
artista → obrigatório, máximo 100 caracteres
genero → obrigatório, máximo 50 caracteres
Exemplo de erro (400 Bad Request):

Se você enviar:
json
{
  "titulo": "",
  "artista": "Queen",
  "genero": "Rock"
}

A resposta será:
json
{
  "timestamp": "2025-08-28T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Título é obrigatório"
}

*Acesse o banco de dados H2 (em memória)*
A API usa o banco H2 Database para armazenar as músicas.

Acesse o console do H2 para ver os dados:
http://localhost:8080/h2-console


Use estas configurações:
JDBC URL: jdbc:h2:mem:musicadb
User: sa
Password: (deixe em branco)
Driver: org.h2.Driver
Você verá a tabela MUSICAS com todos os registros.