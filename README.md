# 📽️ Desafio: ScreenMatch Frases

Este projeto é um desafio prático de consolidação de conhecimentos em **Java com Spring Boot**, onde o objetivo é construir uma API REST do zero para fornecer dados a uma aplicação Front-end de frases clássicas de filmes e séries.

O desafio propõe a criação de uma ferramenta que, ao ser acionada, busca e exibe uma citação aleatória, o personagem que a disse e o pôster correspondente, funcionando de forma similar a uma "API de café" ou geradores de dados aleatórios.

## 🎯 Objetivo do Projeto
Desenvolver uma aplicação completamente independente para gerenciar e servir frases icônicas, como a famosa citação de Walter White em *Breaking Bad*: *"Eu não estou em perigo, eu sou o perigo"*.

**A aplicação deve ser capaz de:**
*   Persistir dados de filmes, séries e suas respectivas frases em um banco de dados.
*   Disponibilizar um endpoint específico que retorne uma frase aleatória a cada requisição.
*   Comunicar-se perfeitamente com um Front-end já existente, respeitando os contratos de dados estabelecidos.

## 🛠️ Tecnologias e Ferramentas
Para a construção desta API, foram utilizadas as seguintes tecnologias:

*   **Spring Initializr**: Configuração inicial do projeto.
*   **Spring Web**: Criação dos endpoints REST e integração com o servidor Tomcat.
*   **Spring Data JPA**: Mapeamento objeto-relacional e consultas ao banco.
*   **PostgreSQL**: Persistência robusta dos dados.
*   **Lombok**: Redução de código boilerplate (Getters, Setters, etc.).
*   **Spring DevTools**: Agilidade no desenvolvimento com hot swap.

## 📐 Estrutura da API
A API foi desenhada seguindo as melhores práticas de organização em pacotes:

*   **Model**: Representação das entidades no banco de dados.
*   **Repository**: Interface para comunicação e consultas ao banco (incluindo queries nativas para aleatoriedade).
*   **DTO (Data Transfer Object)**: Padrão de transferência de dados para garantir que o Front-end receba exatamente o que precisa: `titulo`, `frase`, `personagem` e `poster`.
*   **Service**: Camada de lógica de negócio para buscar e processar as frases.
*   **Controller**: Exposição do endpoint `/series/frases` para o consumo do Front-end.

## 🔌 Integração e Contrato (CORS)
Um dos pontos chave do desafio foi a configuração de **CORS (Cross-Origin Resource Sharing)**. Essa configuração permite que o Front-end (rodando localmente em porta distinta) acesse os dados da API sem bloqueios de segurança do navegador, garantindo uma experiência de usuário fluida ao clicar no botão *"Ver outras frases"*.