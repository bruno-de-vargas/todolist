# ToDoList API

## Autor
**Nome:** Bruno de Vargas  
**Tema:** Gerenciador de Tarefas Pessoais


---

## 📌 Descrição
Esta é uma API desenvolvida em **Java Spring Boot** para gerenciamento de tarefas (ToDoList).  
O sistema utiliza autenticação com **Google OAuth2** para login e persistência dos dados em **PostgreSQL**.  

---

## Tecnologias utilizadas
- Java 17
- Spring Boot 3
- Spring Security + OAuth2 (Google)
- PostgreSQL

---

## 🚀 Configuração do ambiente

### 1. Pré-requisitos
Certifique-se de ter instalado no seu computador:
- [Java 17+](https://www.oracle.com/java/technologies/downloads/)
- [PostgreSQL](https://www.postgresql.org/download/)

---

### 2. Clonar o repositório
```bash
git clone https://github.com/bruno-de-vargas/todolist.git
cd todolist
```

---

### 3. Configuração do banco de dados
1. Acesse o PostgreSQL e crie um banco de dados chamado `todolist`:
   ```sql
   CREATE DATABASE todolist;
    ```
2. Configure o usuário e a senha no arquivo `application.properties`:
    ```bash
    spring.datasource.url=jdbc:postgresql://localhost:5432/todolist
    spring.datasource.username=seu_usuario
    spring.datasource.password=sua_senha
   ```




