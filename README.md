# WorkShop-Mongo

API REST desenvolvida com **Java, Spring Boot e MongoDB**, criada para aplicar conceitos de desenvolvimento de APIs e persistência de dados utilizando um banco de dados NoSQL.

O projeto implementa operações de **CRUD de usuários**, seguindo uma arquitetura organizada em camadas e utilizando o **Spring Data MongoDB** para comunicação com o banco de dados.

## 🚀 Tecnologias

* **Java**
* **Spring Boot**
* **Spring Data MongoDB**
* **MongoDB**
* **Maven**
* **Git / GitHub**

## 📋 Funcionalidades

A aplicação possui endpoints para gerenciamento de usuários:

* Listagem de usuários
* Busca de usuário por ID
* Cadastro de usuário
* Atualização de usuário
* Exclusão de usuário

## 🏗️ Arquitetura

O projeto utiliza uma arquitetura dividida em camadas:

```text
src
└── main
    ├── java
    │   └── com.mrblue.workshopmongo
    │       ├── config
    │       ├── entities
    │       ├── repositories
    │       ├── resources
    │       └── services
    │
    └── resources
        └── application.properties
```

### Entities

Responsáveis pela representação dos documentos armazenados no MongoDB.

### Repositories

Responsáveis pelo acesso aos dados através do **Spring Data MongoDB**.

### Services

Responsáveis pelas regras de negócio da aplicação.

### Resources

Responsáveis pelos endpoints da API REST e pela comunicação com as requisições HTTP.

### Config

Contém configurações da aplicação, incluindo a inicialização de dados.

## 🗄️ MongoDB

O projeto utiliza o **MongoDB** como banco de dados NoSQL.

A conexão com o banco é configurada no arquivo `application.properties`:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/workshop_mongo
```

É necessário ter uma instância do MongoDB em execução para utilizar a aplicação.

## 🔗 Endpoints

### Usuários

|  Método  | Endpoint      | Descrição                  |
| :------: | ------------- | -------------------------- |
|   `GET`  | `/users`      | Retorna todos os usuários  |
|   `GET`  | `/users/{id}` | Retorna um usuário pelo ID |
|  `POST`  | `/users`      | Cadastra um novo usuário   |
|   `PUT`  | `/users/{id}` | Atualiza um usuário        |
| `DELETE` | `/users/{id}` | Remove um usuário          |

### Exemplo de usuário

```json
{
    "name": "Maria Brown",
    "email": "maria@gmail.com"
}
```

## ▶️ Como executar

### Pré-requisitos

Antes de executar o projeto, certifique-se de possuir:

* Java instalado
* MongoDB instalado e em execução
* Git instalado

### 1. Clone o repositório

```bash
git clone https://github.com/MrBlue2041/WorkShop-Mongo.git
```

### 2. Acesse o diretório

```bash
cd WorkShop-Mongo
```

### 3. Execute a aplicação

No Windows:

```bash
./mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw spring-boot:run
```

Após iniciar a aplicação, a API estará disponível localmente.

## 📚 Conceitos praticados

Durante o desenvolvimento deste projeto foram trabalhados conceitos como:

* Programação Orientada a Objetos
* Desenvolvimento de APIs REST
* Arquitetura em camadas
* Injeção de dependência
* Spring Data MongoDB
* Persistência de dados NoSQL
* Operações CRUD
* Tratamento de exceções
* Versionamento com Git

## 🎯 Objetivo do projeto

Este projeto faz parte dos meus estudos em **desenvolvimento backend com Java**, com foco em **Spring Boot e bancos de dados NoSQL**.

O projeto também representa a aplicação prática dos conceitos de APIs REST em conjunto com o MongoDB, ampliando os conhecimentos adquiridos anteriormente com bancos de dados relacionais.

## 🔮 Próximos passos

* [ ] Implementar testes automatizados
* [ ] Adicionar validações
* [ ] Melhorar o tratamento de exceções
* [ ] Adicionar documentação com Swagger/OpenAPI
* [ ] Implementar paginação
* [ ] Implementar autenticação e autorização

## 👨‍💻 Autor

**Juliano Ferreira**

[GitHub](https://github.com/MrBlue2041)
