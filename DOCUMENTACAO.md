# Documentação

## 1. Autenticação com Google OAuth2

Para acessar os endpoints, você precisará de um token de acesso válido do Google. Você pode gerar um usando o [OAuth 2.0 Playground](https://developers.google.com/oauthplayground):

1. Abra o OAuth 2.0 Playground.
2. Cole esse escopo:
```https
https://www.googleapis.com/auth/userinfo.email
```
3. Clique em **Authorize APIs** e faça login com uma conta Google.
4. Clique em **Exchange authorization code for tokens**.
5. Copie o **id_token** gerado.
6. Use o token no header `Authorization` das requisições.

---

## 2. ToDoList API - Endpoints

### Endpoints de Usuário

<details>
<summary><strong>GET /users/me</strong> - Obter usuário autenticado</summary>

**Descrição**: Retorna os dados do usuário autenticado via Google OAuth2. Se o usuário estiver logando pela primeira vez, ele será criado no banco e retornado com status 201 Created. Caso o usuário já exista, o status será 200 OK.

**Autenticação**: Bearer Token

**Exemplo de requisição**:
```http
GET http://localhost:8080/users/me
Authorization: Bearer <id_token>
```

**Exemplo de resposta**:
```json
{
  "id": "ff7bb6a5-d94e-4fb7-97df-9a03df637496",
  "email": "usuario@gmail.com",
  "googleId": "109876543210987654321"
}
```

</details>

---

### Endpoints de Categorias

<details>
<summary><strong>POST /categories</strong> - Criar uma categoria</summary>

**Descrição**: Cria uma nova categoria associada ao usuário autenticado.

**Autenticação**: Bearer Token

**Exemplo de requisição**:
```http
POST http://localhost:8080/categories
Authorization: Bearer <id_token>
Content-Type: application/json
```

**Body**:
```json
{
  "title": "Trabalho",
  "color": "#C7A2D6"
}
```

**Exemplo de resposta**:
```json
{
  "id": "3cc9693d-f3ad-4b7a-89d2-0087af6c6496",
  "title": "Trabalho",
  "color": "#C7A2D6",
  "user": {
    "id": "ff7bb6a5-d94e-4fb7-97df-9a03df637496",
    "email": "usuario@gmail.com",
    "googleId": "109876543210987654321"
  }
}
```

</details>

<details>
<summary><strong>GET /categories</strong> - Obter categorias</summary>

**Descrição**: Retorna as categorias do usuário.

**Autenticação**: Bearer Token

**Exemplo de requisição**:
```http
GET http://localhost:8080/categories
Authorization: Bearer <id_token>
```

**Exemplo de resposta**:
```json
[
  {
    "id": "3cc9693d-f3ad-4b7a-89d2-0087af6c6496",
    "title": "Trabalho",
    "color": "#C7A2D6",
    "user": {
      "id": "ff7bb6a5-d94e-4fb7-97df-9a03df637496",
      "email": "usuario@gmail.com",
      "googleId": "109876543210987654321"
    }
  }
]
```

</details>

<details>
<summary><strong>DELETE /categories/{id}</strong> - Deletar categoria</summary>

**Descrição**: Deleta uma categoria e retorna um status 204 ou 404 se não encontrar a categoria, e retorna 400 caso existirem tarefas associadas a esta categoria.

**Autenticação**: Bearer Token

**Exemplo de requisição**:
```http
DELETE http://localhost:8080/categories/ee71e1e0-d0aa-4d9f-bb8b-2d42f0ff344a
Authorization: Bearer <id_token>
```

**Possíveis respostas**:
- **204**: Categoria deletada com sucesso
- **400**: Categoria possui tarefas associadas
- **404**: Categoria não encontrada

</details>

---

### Endpoints de Tarefas

<details>
<summary><strong>POST /tasks</strong> - Criar uma tarefa</summary>

**Descrição**: Cria uma nova tarefa associada ao usuário autenticado e a uma categoria.

**Autenticação**: Bearer Token

**Exemplo de requisição**:
```http
POST http://localhost:8080/tasks
Authorization: Bearer <id_token>
Content-Type: application/json
```

**Body**:
```json
{
  "title": "Titúlo da tarefa",
  "description": "Descrição da tarefa",
  "categoryId": "20a83061-97bf-45e0-97c0-1645370bbdfc",
  "startTime": "2025-08-29T20:00:00",
  "endTime": "2025-08-29T21:00:00",
  "status": "PENDING"
}
```

**Exemplo de resposta**:
```json
{
  "id": "3edf0638-6876-4bcd-a278-f0548750d414",
  "title": "Titúlo da tarefa",
  "description": "Descrição da tarefa",
  "startTime": "2025-08-29T20:00:00",
  "endTime": "2025-08-29T21:00:00",
  "status": "PENDING",
  "category": {
    "id": "20a83061-97bf-45e0-97c0-1645370bbdfc",
    "title": "Trabalho",
    "color": "#C7A2D6"
  },
  "user": {
    "id": "ff7bb6a5-d94e-4fb7-97df-9a03df637496",
    "email": "usuario@gmail.com",
    "googleId": "109876543210987654321"
  }
}
```

</details>

<details>
<summary><strong>PUT /tasks/{id}</strong> - Atualizar uma tarefa</summary>

**Descrição**: Atualiza uma tarefa buscando pelo id.

**Autenticação**: Bearer Token

**Exemplo de requisição**:
```http
PUT http://localhost:8080/tasks/f0b0afd5-86f4-4931-9e80-ac67d1b939b6
Authorization: Bearer <id_token>
Content-Type: application/json
```

**Body**:
```json
{
  "title": "Titúlo da tarefa",
  "description": "Descrição da tarefa",
  "categoryId": "20a83061-97bf-45e0-97c0-1645370bbdfc",
  "startTime": "2025-08-29T20:00:00",
  "endTime": "2025-08-29T21:00:00",
  "status": "PENDING"
}
```

**Exemplo de resposta**:
```json
{
  "id": "3edf0638-6876-4bcd-a278-f0548750d414",
  "title": "Titúlo da tarefa",
  "description": "Descrição da tarefa",
  "startTime": "2025-08-29T20:00:00",
  "endTime": "2025-08-29T21:00:00",
  "status": "PENDING",
  "category": {
    "id": "20a83061-97bf-45e0-97c0-1645370bbdfc",
    "title": "Trabalho",
    "color": "#C7A2D6"
  },
  "user": {
    "id": "ff7bb6a5-d94e-4fb7-97df-9a03df637496",
    "email": "usuario@gmail.com",
    "googleId": "109876543210987654321"
  }
}
```

</details>

<details>
<summary><strong>GET /tasks</strong> - Obter tarefas</summary>

**Descrição**: Retorna as tarefas de um usuário dentro de um intervalo de datas, e podendo retornar tarefas de uma categoria específica.

**Autenticação**: Bearer Token

**Parâmetros de query**:
- `categoryId` (opcional): ID da categoria para filtrar
- `start` (obrigatório): data inicial, ex: `2025-08-29T00:00:00`
- `end` (obrigatório): data final, ex: `2025-08-30T00:00:00`

**Exemplo de requisição**:
```http
GET http://localhost:8080/tasks?start=2025-08-29T00:00:00&end=2025-08-30T00:00:00
Authorization: Bearer <id_token>
```

**Exemplo de resposta**:
```json
[
  {
    "id": "3edf0638-6876-4bcd-a278-f0548750d414",
    "title": "Titúlo da tarefa",
    "description": "Descrição da tarefa",
    "startTime": "2025-08-29T20:00:00",
    "endTime": "2025-08-29T21:00:00",
    "status": "PENDING",
    "category": {
      "id": "20a83061-97bf-45e0-97c0-1645370bbdfc",
      "title": "Trabalho",
      "color": "#C7A2D6"
    },
    "user": {
      "id": "ff7bb6a5-d94e-4fb7-97df-9a03df637496",
      "email": "usuario@gmail.com",
      "googleId": "109876543210987654321"
    }
  }
]
```

</details>

<details>
<summary><strong>GET /tasks/{id}</strong> - Obter tarefa por ID</summary>

**Descrição**: Retorna a tarefa buscando por ID específico.

**Autenticação**: Bearer Token

**Exemplo de requisição**:
```http
GET http://localhost:8080/tasks/807be96d-228c-46f1-bee4-fd6a0b089965
Authorization: Bearer <id_token>
```

**Exemplo de resposta**:
```json
{
  "id": "3edf0638-6876-4bcd-a278-f0548750d414",
  "title": "Titúlo da tarefa",
  "description": "Descrição da tarefa",
  "startTime": "2025-08-29T20:00:00",
  "endTime": "2025-08-29T21:00:00",
  "status": "PENDING",
  "category": {
    "id": "20a83061-97bf-45e0-97c0-1645370bbdfc",
    "title": "Trabalho",
    "color": "#C7A2D6"
  },
  "user": {
    "id": "ff7bb6a5-d94e-4fb7-97df-9a03df637496",
    "email": "usuario@gmail.com",
    "googleId": "109876543210987654321"
  }
}
```

</details>

<details>
<summary><strong>DELETE /tasks/{id}</strong> - Deletar tarefa</summary>

**Descrição**: Deleta uma tarefa e retorna um status 204 ou 404 se não encontrar a tarefa.

**Autenticação**: Bearer Token

**Exemplo de requisição**:
```http
DELETE http://localhost:8080/tasks/ee71e1e0-d0aa-4d9f-bb8b-2d42f0ff344a
Authorization: Bearer <id_token>
```

**Possíveis respostas**:
- **204**: Tarefa deletada com sucesso
- **404**: Tarefa não encontrada

</details>

---

## Resumo dos Endpoints

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/users/me` | Obter usuário autenticado |
| POST | `/categories` | Criar categoria |
| GET | `/categories` | Listar categorias |
| DELETE | `/categories/{id}` | Deletar categoria |
| POST | `/tasks` | Criar tarefa |
| PUT | `/tasks/{id}` | Atualizar tarefa |
| GET | `/tasks` | Listar tarefas |
| GET | `/tasks/{id}` | Obter tarefa por ID |
| DELETE | `/tasks/{id}` | Deletar tarefa |