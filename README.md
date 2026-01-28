# Lib Fabao Exceptions Starter

Biblioteca Spring Boot Starter para padronização e gestão centralizada de exceções em microsserviços.

## Requisitos Funcionais

- [x] Padronizar o retorno de erros da API usando `StandardError`.
- [x] Interceptar exceções globalmente via `@RestControllerAdvice`.
- [x] Ativação explicita via anotação `@GestaoDeExcecao`.
- [x] Auto-configuração compatível com Spring Boot 3.

## Instalação

Adicione a dependência no `pom.xml` do seu projeto:

```xml
<dependency>
    <groupId>br.com.fabioalvaro.bffs</groupId>
    <artifactId>lib-fabao-exceptions-starter</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Como Usar

Para ativar a gestão de exceções, adicione a anotação `@GestaoDeExcecao` na classe principal da sua aplicação Spring Boot:

```java
@SpringBootApplication
@GestaoDeExcecao
public class MinhaAplicacao {
    public static void main(String[] args) {
        SpringApplication.run(MinhaAplicacao.class, args);
    }
}
```

## Estrutura de Resposta de Erro

```json
{
  "timestamp": "2023-10-27T10:00:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Mensagem detalhada do erro",
  "path": "/api/exemplo"
}
```

## Desenvolvimento

Para compilar e instalar localmente:

```bash
mvn clean install
```
