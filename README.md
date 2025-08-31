# Project - Payment CRUD com Criptografia Transparente

Este projeto é um exemplo de aplicação Spring Boot que implementa um **CRUD de pagamentos** com criptografia transparente em campos sensíveis (`userDocument` e `creditCardToken`).  

A criptografia é feita de forma automática usando **AttributeConverter** do JPA, garantindo que os dados no banco não fiquem visíveis em texto claro, enquanto a API continua retornando valores descriptografados.

---

## Tecnologias utilizadas

- Java 17+
- Spring Boot 3.5.x
- Spring Data JPA
- H2 Database (em memória)
- Lombok
- Maven

---

## Estrutura da entidade `Payment`

| Campo             | Tipo   | Observações                          |
|------------------|--------|-------------------------------------|
| id                | Long   | Chave primária auto-incremental      |
| userDocument      | String | Campo sensível, criptografado        |
| creditCardToken   | String | Campo sensível, criptografado        |
| value             | Long   | Valor do pagamento                   |

---

## Endpoints da API

- **POST /payments** → Criar um pagamento  
  ```json
  {
    "userDocument": "36140781833",
    "creditCardToken": "abc123",
    "value": 5999
  }

---

Esse desafio está disponivel no repósitorio:  
https://github.com/backend-br/desafios/blob/master/cryptography/PROBLEM.md
