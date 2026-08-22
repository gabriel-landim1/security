# 🔐 Security Lab

API REST desenvolvida com **Spring Boot**, com foco no estudo e aplicação de conceitos de **autenticação e segurança em aplicações backend**.

O projeto utiliza **Spring Security**, **JWT (JSON Web Tokens)**, **Spring Data JPA** e **H2 Database**, além de **Docker** para conteinerização da aplicação.

---

## 🚀 Tecnologias

| Tecnologia | Utilização |
| :--- | :--- |
| ☕ **Java 17** | Linguagem principal |
| 🌱 **Spring Boot** | Desenvolvimento da API REST |
| 🔒 **Spring Security** | Autenticação e autorização |
| 🔑 **JWT** | Autenticação baseada em tokens |
| 🗄️ **Spring Data JPA / Hibernate** | Persistência de dados |
| 💾 **H2 Database** | Banco de dados em memória |
| 📦 **Maven** | Gerenciamento de dependências e build |
| 🐳 **Docker** | Conteinerização da aplicação |

---

## 🔒 Funcionalidades

- ✅ Autenticação de usuários utilizando JWT
- ✅ Geração e validação de tokens de acesso
- ✅ Proteção de endpoints com Spring Security
- ✅ Controle de acesso baseado em Roles
- ✅ Cadastro e gerenciamento de usuários
- ✅ Persistência de dados utilizando Spring Data JPA
- ✅ Console do H2 habilitado para desenvolvimento e testes
- ✅ Aplicação conteinerizada com Docker

---

## 📌 Principais Endpoints

| Método | Endpoint | Descrição |
| :---: | :--- | :--- |
| `POST` | `/auth/login` | Autentica o usuário e retorna um token JWT |
| `POST` | `/auth/register` | Cadastra um novo usuário |
| `GET` | `/h2-console` | Acessa o console web do banco H2 |

---

## 🏗️ Estrutura do Projeto

O projeto utiliza uma arquitetura organizada em camadas, separando as responsabilidades da aplicação:

```
src
└── main
    └── java
        └── ...
            ├── controller
            ├── service
            ├── repository
            ├── entity
            ├── dto
            └── security
```

## 🐳 Como Executar com Docker

Siga os passos abaixo para rodar o projeto de forma rápida.

### 📌 Pré-requisitos

Você precisa ter instalado em sua máquina:
- **[Git](https://git-scm.com)**
- **[Docker](https://docker.com)**

---

### ➡️ 1. Clonar o repositório

Abra o terminal e baixe o projeto:
```bash
git clone https://github.com/gabriel-landim1/security.git
```

### ➡️ 2. Entrar na pasta

Acesse a pasta criada pelo Git:
```
cd nome-da-pasta
```

### ➡️ 3. Construir a imagem

Gere a imagem Docker do projeto:
```
docker build -t security-app .
```

### ➡️ 4. Iniciar o container

Rode o projeto na sua máquina:
```
docker run --rm -p 8080:8080 security-app
```

### ➡️ 5. Acessar a Aplicação

Depois que o container inicializar com sucesso, abra o seu navegador e acesse:
```bash
http://localhost:8080/index.html
```

### ➡️ 6. Alterar um usuário para ADMIN

Por padrão, novos usuários são cadastrados com a Role `USER`.

Caso queira testar as permissões de um usuário `ADMIN`, é possível alterar a Role diretamente pelo **H2 Console**.

Abra o navegador e acesse o console do H2 em `http://localhost:8080/h2-console` e utilize as seguintes configurações de conexão:

| Campo | Valor |
| :--- | :--- |
| **JDBC URL** | `jdbc:h2:file:./data/security-lab` |
| **User Name** | `sa` |
| **Password** | *(deixe vazio)* |
| **Driver Class** | `org.h2.Driver` |

Em seguida, clique no botão **Connect**.

---

#### 1. Consultar o ID do usuário
No console do H2, execute o comando abaixo para listar todos os usuários cadastrados e identificar o ID da sua conta:

```
SELECT * FROM USUARIOS;
```

#### 2. Atualizar para ADMIN
Assim que descobrir o seu ID (vamos supor que seja o 1), apague o comando anterior da tela e execute o comando de atualização:

```
UPDATE USUARIOS SET ROLE = 'ADMIN' WHERE ID = 1;
```

#### 3. Confirmar a alteração
Apague o comando do UPDATE, coloque o comando de consulta novamente e execute, verifique se a coluna ROLE da sua conta agora está como ADMIN.

```
SELECT * FROM USUARIOS;
```

#### 4. Testar o login novamente
Pronto! Agora basta voltar para a sua aplicação, fazer logout e login novamente com a sua conta.

## 📖 Sobre
Este projeto foi desenvolvido como um estudo/portfólio para praticar o desenvolvimento de APIs REST seguras com Spring Boot, 
implementando autenticação e controle de acesso via JWT (JSON Web Tokens), configuração do Spring Security, persistência com Banco de Dados H2 e utilizando Docker.
