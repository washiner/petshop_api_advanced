# 📝 tome_nota — petshop-api-advanced

---

## Validações (Bean Validation)

- Anotações ficam no DTO de **request** — nunca no response
- `@Valid` no controller **ativa** as validações — sem ele nada funciona
- `@NotBlank` → String não nula e não vazia
- `@NotNull` → qualquer tipo (Long, Integer, Enum, BigDecimal)
- `@Email` → formato de e-mail
- `@Positive` → número maior que zero
- `@Future` → data no futuro
- `@Pattern(regexp)` → formato via regex
- Quando falha → Spring lança `MethodArgumentNotValidException`
- Handler no `GlobalExceptionHandler` captura e devolve todos os campos com erro de uma vez

---

## Swagger / OpenAPI

- `@Tag` na classe → agrupa endpoints na UI
- `@Operation` em cada método → descreve o que faz
- `@ApiResponses` + `@ApiResponse` → documenta os retornos possíveis
- `@Schema` no DTO request → mostra exemplos de valores na UI
- `OpenApiConfig` na pasta config → configuração global (título, versão, Bearer token)
- UI: `http://localhost:8080/swagger-ui/index.html`

---

## Problema do Pageable no Swagger — como resolver

**O problema:** Swagger renderiza `Pageable` como objeto JSON. A URL gerada fica `sort=["nome,asc"]` com colchetes — o JPA não aceita e retorna 500.

**A solução:** Criar um `OperationCustomizer` no `OpenApiConfig` que:
1. Remove o parâmetro `pageable` confuso
2. Adiciona `page`, `size` e `sort` como campos simples separados

**ATENÇÃO:** O nome do bean DEVE ser `swaggerPageableCustomizer` — nunca `pageableCustomizer` porque esse nome já existe internamente no Spring Boot e causa `BeanDefinitionOverrideException`.

**Como usar o sort no Swagger:**
```
sort: nome,asc    ← campo vírgula direção — sem colchetes
```

---

## JWT com RSA — diferença do que você aprendeu antes

Antes você usava **HMAC** — uma chave secreta única pra assinar e verificar.
Agora usamos **RSA** — par de chaves: privada pra assinar, pública pra verificar.

Gerar as chaves (Git Bash no IntelliJ):
```bash
openssl genrsa -out src/main/resources/private.pem 2048
openssl rsa -in src/main/resources/private.pem -pubout -out src/main/resources/public.pem
```

No `application.properties`:
```properties
jwt.public.key=classpath:public.pem
jwt.private.key=classpath:private.pem
```

---

## Regra de ouro das migrations (ordem por FK)

Toda coluna que termina em `_id` é uma dependência.
A tabela que ela referencia DEVE existir antes no Flyway.
Tabelas sem `_id` → livres, podem vir em qualquer ordem.

---

## Senha nunca no response

`UsuarioResponse` tem: id, nome, email, role.
Senha não aparece — nem criptografada. Nunca.

---

## Dependências manuais no pom.xml (não têm no Initializr)

MapStruct:
```xml
<dependency>
    <groupId>org.mapstruct</groupId>
    <artifactId>mapstruct</artifactId>
    <version>1.5.5.Final</version>
</dependency>
```

Swagger:
```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.8.8</version>
</dependency>
```

Plugin do compilador — Lombok ANTES do MapStruct:
```xml
<annotationProcessorPaths>
    <path><groupId>org.projectlombok</groupId><artifactId>lombok</artifactId></path>
    <path><groupId>org.mapstruct</groupId><artifactId>mapstruct-processor</artifactId><version>1.5.5.Final</version></path>
</annotationProcessorPaths>
```
