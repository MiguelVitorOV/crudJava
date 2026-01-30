# User CRUD API

API REST completa para gerenciamento de usuários (CRUD) desenvolvida com **Spring Boot 3** e **PostgreSQL**.

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.5.10**
  - Spring Data JPA
  - Spring Web
- **PostgreSQL 18.1**
- **Lombok**
- **Maven**
- **Hibernate**

## 📋 Funcionalidades

- ✅ Criar usuário (POST)
- ✅ Listar todos os usuários (GET)
- ✅ Buscar usuário por ID (GET)
- ✅ Buscar usuário por email (GET)
- ✅ Atualizar usuário (PUT)
- ✅ Deletar usuário por ID (DELETE)
- ✅ Deletar usuário por email (DELETE)


## ⚙️ Configuração

### **1. Pré-requisitos**

- JDK 17 ou superior
- PostgreSQL 12 ou superior
- Maven 3.6+

### **2. Banco de Dados**

Crie o banco de dados no PostgreSQL:

```SQL
CREATE DATABASE cadastro_usuarios;

```

Configure estas variáveis antes de rodar:

```bash
export DATABASE_USER=postgres
export DATABASE_PASSWORD=sua_senha

```

Rodar em: 
http://localhost:8080
ENDPOINTS com /user
