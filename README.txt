# PROJETO GAMESTORE
**Sistema de gerenciamento de jogos digitais**

## 1. DESCRIÇÃO

O GameStore é uma aplicação web desenvolvida em Java para o gerenciamento de um catálogo de jogos digitais.

O sistema permite cadastrar, listar, editar e excluir jogos, armazenando as informações em um banco de dados MySQL.

## 2. TECNOLOGIAS UTILIZADAS

- Java 17
- Eclipse IDE
- Apache Tomcat 9.0
- MySQL Server 8.4
- MySQL Connector/J
- JSP
- JSTL 1.2
- HTML5
- CSS3
- JavaScript
- JDBC
- Servlet API (`javax.servlet`)

## 3. PADRÕES E ARQUITETURA

O projeto utiliza a arquitetura MVC e os seguintes padrões e recursos:

- MVC (Model-View-Controller)
- Front Controller
- Command
- Factory
- DAO
- Singleton
- Filters
- Listeners
- View Helper

## 4. BANCO DE DADOS

**Nome do banco:** gamestore

**Nome da tabela:** produto

**Campos:**
- id: identificador do jogo.
- nome: nome do jogo.
- preco: preço do jogo.
- estoque: quantidade disponível.

### Script SQL

```sql
CREATE DATABASE gamestore
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE gamestore;

CREATE TABLE produto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    preco DECIMAL(10,2) NOT NULL,
    estoque INT NOT NULL
);
```

## 5. FUNCIONALIDADES

- Cadastro de jogos.
- Listagem de jogos.
- Edição de jogos.
- Exclusão de jogos.
- Validação de dados no JavaScript e Java.
- Formatação de preços em reais.
- Controle de sessões.
- Registro de requisições.
- Exibição da quantidade de usuários online.

## 6. CONFIGURAÇÃO

É necessário possuir:

- Java JDK 17.
- MySQL Server 8.4.
- Apache Tomcat 9.
- Eclipse IDE com suporte a projetos web.

O banco de dados deve ser criado conforme o script SQL apresentado neste documento.

As credenciais de acesso ao MySQL devem ser configuradas no arquivo `ConexaoFactory.java`.

As bibliotecas MySQL Connector/J e JSTL devem estar disponíveis no diretório `WEB-INF/lib`.

## 7. EXECUÇÃO

1. Abra o projeto no Eclipse.
2. Verifique a configuração do banco de dados.
3. Execute o projeto utilizando **Run on Server**.
4. Selecione o Apache Tomcat 9.
5. Acesse o sistema pelo navegador.

**Endereço de acesso:**

http://localhost:8080/Gamestore/

## 8. DESENVOLVIMENTO

Projeto acadêmico desenvolvido para demonstrar a aplicação de conceitos de Java Web, arquitetura MVC, padrões de projeto, programação orientada a objetos e integração com banco de dados.