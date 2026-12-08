# 🚀 API REST em Java e Spring Boot — Estrutura Profissional

Projeto desenvolvido como material prático de aula para demonstrar como evoluir de um CRUD simples para uma **API REST estruturada com boas práticas de mercado**, aplicando fundamentos de engenharia e arquitetura de software.

> **Nível:** Intermediário (ideal para quem já conhece o básico de Java e Spring Boot e deseja estruturar projetos de forma mais organizada e sustentável).

---

## 🛠️ Tecnologias e Bibliotecas Utilizadas

- **Java 21** (ou versão compatível do JDK utilizada no projeto)
- **Spring Boot**
  - Spring Web
  - Spring Data JPA
  - Bean Validation (`jakarta.validation`)
- **Banco de Dados:** H2 / PostgreSQL / MySQL *(ajuste conforme o banco configurado no projeto)*
- **ModelMapper:** Conversão entre Entidades e DTOs
- **Lombok:** Redução de código repetitivo (*boilerplate*)
- **Springdoc OpenAPI (Swagger):** Documentação interativa e testes dos endpoints

---

## 🏗️ Arquitetura e Fundamentos Aplicados

O projeto foi estruturado aplicando princípios fundamentais de organização de código e arquitetura em camadas:

- **Separação de Responsabilidades:** Divisão clara entre camadas de entrada (`controller`), regras de negócio (`service`), acesso a dados (`repository`) e modelo de domínio (`entity` / `enums`).
- **Padrão DTO (Data Transfer Object):** Isolamento entre o modelo interno de persistência e os contratos de entrada/saída da API, evitando exposição indevida de entidades.
- **Validação de Dados na Entrada:** Uso de anotações do Bean Validation para garantir integridade antes do processamento.
- **Tratamento Centralizado de Exceções:** Uso de `@RestControllerAdvice` e exceções personalizadas para retornar respostas de erro padronizadas e amigáveis ao cliente.
- **Domínio Expressivo com `Enum`:** Tipagem forte e padronização de valores fixos (ex.: `Linguagem`).
- **Documentação Viva:** Endpoints documentados com Swagger UI para facilitar o consumo e os testes da API.

---

## 📁 Estrutura de Pastas

```text
src/main/java/com/seuusuario/seuprojeto
├── controller       # Controladores REST (endpoints e respostas HTTP)
├── dto              # Objetos de transferência de dados.
├── entity           # Entidades JPA mapeadas para o banco de dados
├── enums            # Enumerações de domínio (ex.: Linguagem)
├── exception        # Exceções personalizadas e GlobalExceptionHandler
├── mapper           # Configuração do ModelMapper
├── repository       # Interfaces de acesso a dados (Spring Data JPA)
└── service          # Regras de negócio e orquestração das operações

📖 Documentação interativa (Swagger UI): http://localhost:8080/swagger-ui/index.html#/
