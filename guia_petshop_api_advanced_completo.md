# 📚 Guia Completo — petshop-api-advanced

---

## 🗺️ Sequência de construção (ordem que faz sentido)

```
1.  Spring Initializr         → criar o projeto
2.  pom.xml                   → adicionar dependências manuais
3.  Estrutura de pacotes      → organizar o projeto
4.  application.properties    → configurar banco, JPA, JWT, Swagger
5.  Docker Compose            → subir Postgres + pgAdmin
6.  Flyway Migrations         → criar as tabelas (ordem por FK)
7.  Enums                     → usados pelas Entities
8.  Entities                  → espelham as tabelas
9.  DTOs request              → com validações Bean Validation
10. DTOs response             → sem validações
11. Mappers                   → MapStruct Entity ↔ DTO
12. Repositories              → interface JPA
13. Exceptions                → ResourceNotFoundException, BusinessException, GlobalExceptionHandler
14. Services                  → regras de negócio
15. Security                  → UserDetailsServiceImpl, TokenService, SecurityConfig
16. Config                    → OpenApiConfig (Swagger)
17. Controllers               → endpoints com anotações Swagger
```

---

## PASSO 1 — Spring Initializr

```
Project:      Maven
Language:     Java
Spring Boot:  4.0.6
Group:        com.washiner
Artifact:     petshop-api-advanced
Java:         25

Dependências:
✅ Spring Web
✅ Spring Data JPA
✅ PostgreSQL Driver
✅ Flyway Migration
✅ Validation
✅ Spring Security
✅ OAuth2 Resource Server
✅ Lombok
✅ Spring Boot DevTools
```

---

## PASSO 2 — pom.xml completo

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
	<modelVersion>4.0.0</modelVersion>

	<!-- Spring Boot pai — gerencia versões de todas as dependências automaticamente -->
	<parent>
		<groupId>org.springframework.boot</groupId>
		<artifactId>spring-boot-starter-parent</artifactId>
		<version>4.0.6</version>
		<relativePath/>
	</parent>

	<groupId>com.washiner</groupId>
	<artifactId>petshop-api-advanced</artifactId>
	<version>0.0.1-SNAPSHOT</version>

	<properties>
		<java.version>25</java.version>
	</properties>

	<dependencies>
		<!-- Servidor web — habilita controllers, REST, HTTP -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-webmvc</artifactId>
		</dependency>

		<!-- JPA + Hibernate — ORM, mapeamento Entity → tabela -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-data-jpa</artifactId>
		</dependency>

		<!-- Driver do Postgres -->
		<dependency>
			<groupId>org.postgresql</groupId>
			<artifactId>postgresql</artifactId>
			<scope>runtime</scope>
		</dependency>

		<!-- Flyway — controle de migrations SQL -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-flyway</artifactId>
		</dependency>

		<!-- Suporte Flyway específico pro Postgres -->
		<dependency>
			<groupId>org.flywaydb</groupId>
			<artifactId>flyway-database-postgresql</artifactId>
		</dependency>

		<!-- Spring Security — filtros, cadeia de segurança -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-security</artifactId>
		</dependency>

		<!-- OAuth2 Resource Server — suporte a JWT com RSA -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-security-oauth2-resource-server</artifactId>
		</dependency>

		<!-- Bean Validation — @NotBlank, @Size, @Pattern, etc -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-validation</artifactId>
		</dependency>

		<!-- Lombok — gera getters, setters, construtores -->
		<dependency>
			<groupId>org.projectlombok</groupId>
			<artifactId>lombok</artifactId>
			<optional>true</optional>
		</dependency>

		<!-- MapStruct — mapeamento automático Entity ↔ DTO -->
		<dependency>
			<groupId>org.mapstruct</groupId>
			<artifactId>mapstruct</artifactId>
			<version>1.5.5.Final</version>
		</dependency>

		<!-- Swagger / OpenAPI — documentação interativa -->
		<dependency>
			<groupId>org.springdoc</groupId>
			<artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
			<version>2.8.8</version>
		</dependency>

		<!-- DevTools — reinicia automático ao salvar -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-devtools</artifactId>
			<scope>runtime</scope>
			<optional>true</optional>
		</dependency>

		<!-- dependências de teste geradas pelo Initializr -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-data-jpa-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-flyway-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-security-oauth2-resource-server-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-security-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-validation-test</artifactId>
			<scope>test</scope>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-webmvc-test</artifactId>
			<scope>test</scope>
		</dependency>
	</dependencies>

	<build>
		<plugins>
			<!-- Plugin do Spring Boot — empacota em .jar executável -->
			<plugin>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-maven-plugin</artifactId>
				<configuration>
					<excludes>
						<!-- Lombok não vai pro .jar final -->
						<exclude>
							<groupId>org.projectlombok</groupId>
							<artifactId>lombok</artifactId>
						</exclude>
					</excludes>
				</configuration>
			</plugin>

			<!-- Plugin do compilador — processa anotações Lombok e MapStruct -->
			<plugin>
				<groupId>org.apache.maven.plugins</groupId>
				<artifactId>maven-compiler-plugin</artifactId>
				<configuration>
					<annotationProcessorPaths>
						<!-- Lombok PRIMEIRO — gera getters/setters antes do MapStruct ler -->
						<path>
							<groupId>org.projectlombok</groupId>
							<artifactId>lombok</artifactId>
						</path>
						<!-- MapStruct DEPOIS — lê os getters/setters que o Lombok gerou -->
						<path>
							<groupId>org.mapstruct</groupId>
							<artifactId>mapstruct-processor</artifactId>
							<version>1.5.5.Final</version>
						</path>
					</annotationProcessorPaths>
				</configuration>
			</plugin>
		</plugins>
	</build>
</project>
```

---

## PASSO 3 — Estrutura de pacotes

```
src/main/java/com/washiner/petshop_api_advanced/
├── config/
├── controller/
├── domain/
│   ├── entity/
│   └── enums/
├── dto/
│   ├── request/
│   └── response/
├── exception/
├── mapper/
├── repository/
├── security/
└── service/
```

---

## PASSO 4 — application.properties

```properties
# ===== BANCO DE DADOS =====
spring.datasource.url=jdbc:postgresql://localhost:5432/petshop_db
spring.datasource.username=postgres
spring.datasource.password=postgres

# ===== JPA =====
# validate — Hibernate confere se tabelas batem com Entities
# quem CRIA as tabelas é o Flyway, não o Hibernate
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true

# desativa open-in-view — evita queries durante renderização
spring.jpa.open-in-view=false

# ===== FLYWAY =====
spring.flyway.locations=classpath:db/migration

# ===== JWT =====
api.security.token.secret=petshop-api-advanced-secret-key-washiner-2025

# ===== CHAVES RSA =====
# chaves geradas com openssl no Git Bash
jwt.public.key=classpath:public.pem
jwt.private.key=classpath:private.pem

# ===== SWAGGER =====
springdoc.swagger-ui.path=/swagger-ui.html
# corrige integração Swagger com Pageable
springdoc.pageable-converter-enabled=true
```

---

## PASSO 5 — Docker Compose

```yaml
# docker-compose.yml na raiz do projeto
services:

  postgres:
    image: postgres:16
    container_name: petshop_postgres
    environment:
      POSTGRES_DB: petshop_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
    ports:
      - "5432:5432"

  pgadmin:
    image: dpage/pgadmin4
    container_name: petshop_pgadmin
    environment:
      PGADMIN_DEFAULT_EMAIL: admin@admin.com
      PGADMIN_DEFAULT_PASSWORD: admin
    ports:
      - "5050:80"
    depends_on:
      - postgres
```

Subir: `docker compose up -d`
pgAdmin: `http://localhost:5050`

---

## PASSO 6 — Flyway Migrations

### Regra de ouro das migrations
Toda coluna que termina em `_id` é uma dependência.
A tabela que ela referencia DEVE existir antes.

```
usuarios    → sem _id → livre
donos       → sem _id → livre
servicos    → sem _id → livre
pets        → tem dono_id → depende de donos
agendamentos → tem pet_id e servico_id → vem por último
```

**`V1__create-table-usuarios.sql`**
```sql
CREATE TABLE usuarios (
    id       BIGSERIAL PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    email    VARCHAR(100) NOT NULL UNIQUE,
    senha    VARCHAR(255) NOT NULL,
    role     VARCHAR(20)  NOT NULL
);
```

**`V2__create-table-donos.sql`**
```sql
CREATE TABLE donos (
    id       BIGSERIAL PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    email    VARCHAR(100) NOT NULL UNIQUE,
    telefone VARCHAR(20)  NOT NULL,
    cpf      VARCHAR(14)  NOT NULL UNIQUE
);
```

**`V3__create-table-pets.sql`**
```sql
CREATE TABLE pets (
    id       BIGSERIAL PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    especie  VARCHAR(20)  NOT NULL,
    raca     VARCHAR(100),
    peso     DECIMAL(5,2) NOT NULL,
    dono_id  BIGINT NOT NULL,
    CONSTRAINT fk_pet_dono FOREIGN KEY (dono_id) REFERENCES donos(id)
);
```

**`V4__create-table-servicos.sql`**
```sql
CREATE TABLE servicos (
    id         BIGSERIAL PRIMARY KEY,
    nome       VARCHAR(100)   NOT NULL,
    descricao  VARCHAR(255),
    preco      DECIMAL(10,2)  NOT NULL
);
```

**`V5__create-table-agendamentos.sql`**
```sql
CREATE TABLE agendamentos (
    id          BIGSERIAL PRIMARY KEY,
    data_hora   TIMESTAMP    NOT NULL,
    status      VARCHAR(20)  NOT NULL,
    observacao  VARCHAR(255),
    pet_id      BIGINT NOT NULL,
    servico_id  BIGINT NOT NULL,
    CONSTRAINT fk_agendamento_pet     FOREIGN KEY (pet_id)     REFERENCES pets(id),
    CONSTRAINT fk_agendamento_servico FOREIGN KEY (servico_id) REFERENCES servicos(id)
);
```

---

## PASSO 7 — Enums

```java
// domain/enums/EspeciePet.java
public enum EspeciePet {
    CACHORRO, GATO, PASSARO, ROEDOR, REPTIL, OUTRO
}

// domain/enums/StatusAgendamento.java
public enum StatusAgendamento {
    AGENDADO, CONFIRMADO, CANCELADO, CONCLUIDO
}

// domain/enums/RoleUsuario.java
public enum RoleUsuario {
    ADMIN, USER
}
```

---

## PASSO 8 — Entities

```java
// domain/entity/Usuario.java
@Entity
@Table(name = "usuarios")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String nome;
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    @Column(nullable = false)
    private String senha;
    // STRING salva o nome do enum — nunca use sem isso
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RoleUsuario role;
}
```

```java
// domain/entity/Dono.java
@Entity @Table(name = "donos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Dono {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100) private String nome;
    @Column(nullable = false, unique = true, length = 100) private String email;
    @Column(nullable = false, length = 20) private String telefone;
    @Column(nullable = false, unique = true, length = 14) private String cpf;
    @OneToMany(mappedBy = "dono")
    private List<Pet> pets;
}
```

```java
// domain/entity/Servico.java
@Entity @Table(name = "servicos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Servico {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100) private String nome;
    @Column(length = 255) private String descricao;
    // BigDecimal — tipo correto pra dinheiro, nunca use double
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;
}
```

```java
// domain/entity/Pet.java
@Entity @Table(name = "pets")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pet {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100) private String nome;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20) private EspeciePet especie;
    @Column(length = 100) private String raca;
    @Column(nullable = false, precision = 5, scale = 2) private BigDecimal peso;
    @ManyToOne
    @JoinColumn(name = "dono_id", nullable = false)
    private Dono dono;
    @OneToMany(mappedBy = "pet")
    private List<Agendamento> agendamentos;
}
```

```java
// domain/entity/Agendamento.java
@Entity @Table(name = "agendamentos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Agendamento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private LocalDateTime dataHora;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20) private StatusAgendamento status;
    @Column(length = 255) private String observacao;
    @ManyToOne @JoinColumn(name = "pet_id", nullable = false)
    private Pet pet;
    @ManyToOne @JoinColumn(name = "servico_id", nullable = false)
    private Servico servico;
}
```

---

## PASSO 9 — DTOs Request (com validações)

### Regra das validações
- `@NotBlank` → String não nula e não vazia
- `@NotNull` → qualquer tipo não nulo (use em Long, Integer, Enum, BigDecimal)
- `@Size` → tamanho mínimo/máximo de String
- `@Pattern` → formato via regex
- `@Email` → formato de e-mail
- `@Positive` → número maior que zero
- `@Future` → data no futuro
- `@Schema` → documenta o campo no Swagger (opcional no response)

```java
// dto/request/DonoRequest.java
public record DonoRequest(
    @Schema(description = "Nome completo", example = "João Silva")
    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    String nome,

    @Schema(description = "E-mail", example = "joao@email.com")
    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "E-mail inválido")
    String email,

    @Schema(description = "Telefone", example = "11999999999")
    @NotBlank(message = "Telefone é obrigatório")
    @Size(min = 10, max = 20, message = "Telefone inválido")
    String telefone,

    @Schema(description = "CPF", example = "123.456.789-00")
    @NotBlank(message = "CPF é obrigatório")
    @Size(min = 11, max = 14, message = "CPF inválido")
    String cpf
) {}
```

---

## PASSO 10 — DTOs Response (sem validações)

```java
// dto/response/DonoResponse.java
// response não leva @NotBlank, @NotNull etc
// você que monta o objeto — se vier nulo é bug seu, não do cliente
public record DonoResponse(Long id, String nome, String email, String telefone, String cpf) {}

// dto/response/LoginResponse.java
public record LoginResponse(String token, String tipo, String nome, String email) {}

// dto/response/UsuarioResponse.java
// NUNCA inclui senha no response — mesmo criptografada
public record UsuarioResponse(Long id, String nome, String email, RoleUsuario role) {}
```

---

## PASSO 11 — Mappers

```java
// mapper/PetMapper.java
@Mapper(componentModel = "spring")
public interface PetMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "agendamentos", ignore = true)
    @Mapping(target = "dono", ignore = true) // dono é setado pelo Service
    Pet toEntity(PetRequest request);

    @Mapping(source = "dono.nome", target = "nomeDono") // navega dentro do objeto
    PetResponse toResponse(Pet pet);
}

// mapper/AgendamentoMapper.java
@Mapper(componentModel = "spring")
public interface AgendamentoMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true) // status definido pelo Service
    @Mapping(target = "pet", ignore = true)
    @Mapping(target = "servico", ignore = true)
    Agendamento toEntity(AgendamentoRequest request);

    @Mapping(source = "pet.nome", target = "nomePet")
    @Mapping(source = "servico.nome", target = "nomeServico")
    @Mapping(source = "pet.dono.nome", target = "nomeDono") // navega 2 níveis
    AgendamentoResponse toResponse(Agendamento agendamento);
}
```

---

## PASSO 12 — Repositories

```java
// repository/UsuarioRepository.java
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email); // usado pelo Spring Security no login
    boolean existsByEmail(String email);
}

// repository/DonoRepository.java
public interface DonoRepository extends JpaRepository<Dono, Long> {
    boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);
}
```

---

## PASSO 13 — Exceptions

```java
// exception/ResourceNotFoundException.java
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String mensagem) { super(mensagem); }
}

// exception/BusinessException.java
public class BusinessException extends RuntimeException {
    public BusinessException(String mensagem) { super(mensagem); }
}

// exception/GlobalExceptionHandler.java
@RestControllerAdvice
public class GlobalExceptionHandler {

    // captura quando @Valid falha — retorna todos os campos com erro de uma vez
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationErrors(MethodArgumentNotValidException ex) {
        ProblemDetail problem = ProblemDetail.forStatus(400);
        problem.setTitle("Erro de validação");
        Map<String, String> erros = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                erros.put(error.getField(), error.getDefaultMessage()));
        problem.setProperty("campos", erros);
        return problem;
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleNotFound(ResourceNotFoundException ex) {
        ProblemDetail problem = ProblemDetail.forStatus(404);
        problem.setTitle("Recurso não encontrado");
        problem.setDetail(ex.getMessage());
        return problem;
    }

    @ExceptionHandler(BusinessException.class)
    public ProblemDetail handleBusiness(BusinessException ex) {
        ProblemDetail problem = ProblemDetail.forStatus(422);
        problem.setTitle("Erro de negócio");
        problem.setDetail(ex.getMessage());
        return problem;
    }
}
```

---

## PASSO 14 — Services

```java
// service/UsuarioService.java — ponto mais importante
@Service @RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder; // injetado do SecurityConfig

    @Transactional
    public UsuarioResponse criar(UsuarioRequest request) {
        if (usuarioRepository.existsByEmail(request.email()))
            throw new BusinessException("E-mail já cadastrado: " + request.email());
        Usuario usuario = usuarioMapper.toEntity(request);
        usuario.setSenha(passwordEncoder.encode(request.senha())); // NUNCA salva senha pura
        usuario.setRole(RoleUsuario.USER); // role definida pelo sistema
        return usuarioMapper.toResponse(usuarioRepository.save(usuario));
    }
}
```

---

## PASSO 15 — Security

### JWT com RSA — diferença do HMAC

| | HMAC (simples) | RSA (profissional) |
|---|---|---|
| Chaves | Uma chave secreta | Par público + privado |
| Quem assina | A chave secreta | A chave privada |
| Quem verifica | A mesma chave secreta | A chave pública |
| Segurança | Menor | Maior |

### Gerar as chaves RSA (Git Bash)

```bash
# abre o Git Bash no IntelliJ: Terminal → setinha → Git Bash
openssl genrsa -out src/main/resources/private.pem 2048
openssl rsa -in src/main/resources/private.pem -pubout -out src/main/resources/public.pem
```

Os dois arquivos `.pem` ficam em `src/main/resources/`.

```java
// security/UserDetailsServiceImpl.java
@Service @RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UsuarioRepository usuarioRepository;

    // Spring Security chama esse método na hora do login
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        var usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + email));
        return User.builder()
                .username(usuario.getEmail())
                .password(usuario.getSenha())
                .roles(usuario.getRole().name())
                .build();
    }
}
```

```java
// security/TokenService.java
@Service
public class TokenService {
    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;

    public TokenService(JwtEncoder jwtEncoder, JwtDecoder jwtDecoder) {
        this.jwtEncoder = jwtEncoder;
        this.jwtDecoder = jwtDecoder;
    }

    public String gerarToken(Usuario usuario) {
        Instant agora = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("petshop-api")
                .subject(usuario.getEmail())
                .issuedAt(agora)
                .expiresAt(agora.plus(2, ChronoUnit.HOURS))
                .claim("role", usuario.getRole().name())
                .build();
        return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }

    public String extrairEmail(String token) {
        return jwtDecoder.decode(token).getSubject();
    }
}
```

```java
// security/SecurityConfig.java
@Configuration @EnableWebSecurity
public class SecurityConfig {

    @Value("${jwt.public.key}") private RSAPublicKey publicKey;
    @Value("${jwt.private.key}") private RSAPrivateKey privateKey;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/v1/auth/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/v1/usuarios").permitAll()
                        .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt.decoder(jwtDecoder())))
                .build();
    }

    @Bean public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public JwtEncoder jwtEncoder() {
        var jwk = new RSAKey.Builder(publicKey).privateKey(privateKey).build();
        return new NimbusJwtEncoder(new ImmutableJWKSet<>(new JWKSet(jwk)));
    }

    @Bean
    public JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder.withPublicKey(publicKey).build();
    }
}
```

---

## PASSO 16 — Config (OpenApiConfig)

### Problema do Pageable no Swagger — explicação completa

**O problema:** O Swagger UI renderiza o `Pageable` do Spring como um objeto JSON único. Quando você tenta executar, ele manda na URL algo como `sort=["nome,asc"]` com colchetes — o JPA não aceita esse formato e retorna 500.

**Por que acontece:** O Spring Data `Pageable` é uma interface complexa. O Swagger não sabe como desmontá-la em parâmetros simples automaticamente nessa versão.

**A solução:** Criar um `OperationCustomizer` que remove o parâmetro `pageable` confuso e adiciona três parâmetros simples no lugar: `page`, `size` e `sort` — cada um como campo de texto separado.

**Por que o nome do bean importa:** O Spring Boot já tem internamente um bean chamado `pageableCustomizer`. Se você criar outro com o mesmo nome, o Spring lança `BeanDefinitionOverrideException`. A solução é usar um nome diferente — usamos `swaggerPageableCustomizer`.

```java
// config/OpenApiConfig.java
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "bearerAuth";
        return new OpenAPI()
                .info(new Info()
                        .title("Petshop API Advanced")
                        .version("v1")
                        .description("API para gerenciamento de petshop")
                )
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                        )
                );
    }

    // IMPORTANTE: nome deve ser swaggerPageableCustomizer
    // NÃO use pageableCustomizer — conflita com bean interno do Spring Boot
    @Bean
    public OperationCustomizer swaggerPageableCustomizer() {
        return (operation, handlerMethod) -> {
            // remove o parâmetro pageable confuso
            if (operation.getParameters() != null) {
                operation.getParameters().removeIf(p -> p.getName().equals("pageable"));
            }

            // verifica se o método realmente usa Pageable
            boolean hasPageable = Arrays.stream(handlerMethod.getMethodParameters())
                    .anyMatch(p -> p.getParameterType().equals(Pageable.class));

            if (hasPageable) {
                // adiciona page, size e sort como campos simples separados
                operation.addParametersItem(new QueryParameter()
                        .name("page")
                        .description("Número da página (começa em 0)")
                        .schema(new IntegerSchema().example(0)));
                operation.addParametersItem(new QueryParameter()
                        .name("size")
                        .description("Quantidade de itens por página")
                        .schema(new IntegerSchema().example(10)));
                operation.addParametersItem(new QueryParameter()
                        .name("sort")
                        .description("Ordenação: campo,direção (ex: nome,asc)")
                        .schema(new StringSchema().example("nome,asc")));
            }
            return operation;
        };
    }
}
```

**Imports necessários no OpenApiConfig:**
```java
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.IntegerSchema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.QueryParameter;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Pageable;
import java.util.Arrays;
```

---

## PASSO 17 — Controllers

### Anotações Swagger nos controllers

| Anotação | Onde fica | O que faz |
|---|---|---|
| `@Tag` | Na classe | Agrupa endpoints na UI |
| `@Operation` | Em cada método | Descreve o que o endpoint faz |
| `@ApiResponses` | Em cada método | Documenta os possíveis retornos |
| `@ApiResponse` | Dentro de @ApiResponses | Um retorno específico |
| `@Valid` | No parâmetro do body | Ativa as validações do DTO |

```java
// controller/AuthController.java
@RestController
@RequestMapping("/v1/auth")
@Tag(name = "Autenticação", description = "Login e geração de token JWT")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UsuarioService usuarioService;

    @Operation(summary = "Realizar login")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login realizado com sucesso"),
            @ApiResponse(responseCode = "401", description = "Credenciais inválidas")
    })
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        var authToken = new UsernamePasswordAuthenticationToken(request.email(), request.senha());
        authenticationManager.authenticate(authToken);
        var usuario = usuarioService.buscarPorEmail(request.email());
        var token = tokenService.gerarToken(usuario);
        return ResponseEntity.ok(new LoginResponse(token, "Bearer", usuario.getNome(), usuario.getEmail()));
    }
}
```

---

## Testar no Swagger

1. Acessa `http://localhost:8080/swagger-ui/index.html`
2. **POST /v1/usuarios** → cadastra um usuário
3. **POST /v1/auth/login** → faz login e copia o token
4. Clica em **Authorize** 🔒 → cola o token (sem "Bearer") → Authorize → Close
5. Testa qualquer endpoint protegido

### Usando o sort corretamente no Swagger
```
page: 0
size: 10
sort: nome,asc   ← campo vírgula direção — sem colchetes, sem espaço
```

---

## Dependências que você usa — lista completa

| O que faz | Nome no Initializr |
|---|---|
| Servidor web | Spring Web |
| ORM, JPA | Spring Data JPA |
| Banco Postgres | PostgreSQL Driver |
| Migrations | Flyway Migration |
| Validações | Validation |
| Segurança | Spring Security |
| JWT com RSA | OAuth2 Resource Server |
| Swagger | springdoc (manual no pom.xml) |
| Reinicia automático | Spring Boot DevTools |
| Geração de código | Lombok |
| Mapeamento | MapStruct (manual no pom.xml) |
