# Cadastro de Ninjas 🥷

Aplicação web e API REST para cadastrar, consultar, atualizar e excluir ninjas, incluindo a associação com missões.

O projeto possui uma interface server-side com Thymeleaf e endpoints REST documentados com Swagger/OpenAPI.

## Tecnologias

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Thymeleaf
- H2 Database
- Flyway
- Swagger / OpenAPI (Springdoc)
- Maven
- Lombok

## Funcionalidades

- Cadastro de ninjas
- Listagem de todos os ninjas
- Consulta de ninja por ID
- Edição e exclusão de ninjas
- Cadastro e associação de missões
- Interface web responsiva com Thymeleaf
- Documentação interativa da API com Swagger
- Versionamento do banco de dados com Flyway

## Pré-requisitos

- JDK 21 ou superior
- Git
- Nenhuma instalação do Maven é necessária: o projeto inclui o Maven Wrapper.

## Como executar

1. Clone o repositório:

```bash
git clone https://github.com/Kaylaineasb/CadastroDeNinjas.git
cd CadastroDeNinjas
```

2. Defina as variáveis de ambiente do banco H2.

No PowerShell:

```powershell
$env:DATABASE_URL="jdbc:h2:mem:cadastrodeninjas"
$env:DATABASE_USERNAME="sa"
$env:DATABASE_PASSWORD=""
```

3. Inicie a aplicação:

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

## Interface web

| Página | URL |
| --- | --- |
| Listagem de ninjas | `http://localhost:8080/ninjas/ui/listar` |
| Cadastro de ninja | `http://localhost:8080/ninjas/ui/cadastrar` |
| Detalhes de um ninja | `http://localhost:8080/ninjas/ui/listar/{id}` |
| Edição de um ninja | `http://localhost:8080/ninjas/ui/alterar/{id}` |

## API REST

| Método | Endpoint | Descrição |
| --- | --- | --- |
| `POST` | `/ninjas/criar` | Cria um ninja |
| `GET` | `/ninjas/listar` | Lista todos os ninjas |
| `GET` | `/ninjas/listar/{id}` | Busca um ninja por ID |
| `PUT` | `/ninjas/atualizar/{id}` | Atualiza um ninja |
| `DELETE` | `/ninjas/deletar/{id}` | Remove um ninja |

### Exemplo de requisição

```json
{
  "nome": "Naruto Uzumaki",
  "idade": 17,
  "email": "naruto@konoha.com",
  "imgUrl": "https://exemplo.com/naruto.jpg",
  "rank": "Genin"
}
```

## Documentação da API

Com a aplicação em execução, acesse:

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Banco de dados

O projeto utiliza H2 e Flyway. As migrações ficam em:

```
src/main/resources/db/migrations
```

O console do H2 está disponível em:

```
http://localhost:8080/h2-console
```

Use os mesmos dados definidos nas variáveis de ambiente para se conectar.

## Estrutura do projeto

```
src/main/
├── java/dev/java10x/CadastroDeNinjas/
│   ├── Ninjas/
│   └── Missoes/
└── resources/
    ├── db/migrations/
    ├── static/css/
    └── templates/
```

## Autora

Desenvolvido por [Kaylaineasb](https://github.com/Kaylaineasb).
