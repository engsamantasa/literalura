# 📚 LiterAlura - Catálogo de Livros

Um catálogo interativo de livros desenvolvido em linha de comando (CLI) utilizando **Java** e **Spring Boot**. Este projeto foca na integração e consumo de uma API externa de domínio público (Gutendex), manipulação de dados em formato JSON e persistência robusta em um banco de dados relacional.

## 🎯 Objetivo do Projeto
O LiterAlura foi construído para demonstrar o ciclo completo de desenvolvimento de uma aplicação Backend: desde a requisição de dados em uma API RESTful, desserialização desses dados para objetos Java, até a modelagem e persistência em um banco de dados **PostgreSQL** utilizando **Spring Data JPA**.

## 🚀 Funcionalidades

O sistema conta com um menu interativo que permite ao usuário:
- [x] **Buscar livro pelo título:** Consome a API Gutendex, converte os dados e salva o livro e o autor automaticamente no banco de dados.
- [x] **Listar livros registrados:** Retorna todos os livros já persistidos no banco local.
- [x] **Listar autores registrados:** Retorna os autores salvos e seus respectivos livros cadastrados.
- [x] **Listar autores vivos em determinado ano:** Utiliza *Queries JPQL personalizadas* para filtrar autores por período de vida.
- [x] **Listar livros em determinado idioma:** Filtra o catálogo local com base nas siglas de idioma (ex: `pt`, `en`, `fr`).

## 🛠️ Tecnologias Utilizadas

- **Java (25)**
- **Spring Boot (3.2.x)**
- **Spring Data JPA** (Mapeamento Objeto-Relacional e persistência)
- **PostgreSQL** (Banco de Dados Relacional)
- **Jackson (ObjectMapper)** (Desserialização de JSON)
- **Maven** (Gerenciamento de dependências)

## ⚙️ Como Executar

### Pré-requisitos
- Ter o **Java JDK** instalado (versão 17 ou superior).
- Ter o **PostgreSQL** instalado e rodando na porta padrão (`5432`).

### Passos
1. Clone este repositório:
   ```bash
   git clone [https://github.com/SEU_USUARIO/literalura.git](https://github.com/SEU_USUARIO/literalura.git)