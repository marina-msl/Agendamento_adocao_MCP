# 🐕 Scheduler Adoption MCP

Um **MCP Server** (Model Context Protocol Server) construído com Spring Boot que fornece ferramentas de inteligência artificial para agendamento e gerenciamento de adoções de cães.

## 📋 Sobre

Este projeto é um complemento do [projeto Adoção](https://github.com/marina-msl/Adocao), funcionando como um servidor MCP que expõe funcionalidades para:

- **Agendamento de Adoções** - Ferramentas para gerenciar cronogramas de adoção
- **Catálogo de Cães** - Integração com o catálogo de cães disponíveis para adoção

## 🛠 Tecnologias

- **Java 21**
- **Spring Boot 3.5.10**
- **Spring AI** - Com suporte para Model Context Protocol (MCP)
- **Maven** - Build automation

## 🚀 Como Usar

### Pré-requisitos

- Java 21+
- Maven 3.8+

### Executar o servidor

```bash
./mvnw spring-boot:run
```

O servidor iniciará e disponibilizará as ferramentas de MCP para consumo por clientes compatíveis.

## 📦 Estrutura

```
src/
├── main/
│   ├── java/com/example/scheduler/
│   │   ├── SchedulerApplication.java          # Aplicação principal
│   │   └── service/
│   │       ├── DogAdoptionScheduler.java      # Serviço de agendamento
│   │       └── DogCatalogService.java         # Serviço de catálogo
│   └── resources/
│       └── application.properties             # Configuração
```

## 🔗 Relacionado

Este projeto trabalha em conjunto com:
- [Adoção](https://github.com/marina-msl/Adocao) - Projeto principal de adoção de cães

## � Referências

- [Your First Spring AI](https://spring.io/blog/2025/05/20/your-first-spring-ai-1) - Tutorial oficial do Spring sobre Spring AI

## �📝 License

MIT

---

Desenvolvido como parte do ecossistema de adoção de cães com IA 🤖
