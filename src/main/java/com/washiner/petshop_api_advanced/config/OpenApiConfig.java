package com.washiner.petshop_api_advanced.config;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.IntegerSchema;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.QueryParameter;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.Components;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        // nome do esquema de segurança — referenciado nos controllers
        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                .info(new Info()
                        .title("Petshop API Advanced")
                        .version("v1")
                        .description("API para gerenciamento de petshop — donos, pets, serviços e agendamentos")
                )
                // diz ao Swagger que toda a API usa Bearer Token por padrão
                .addSecurityItem(new SecurityRequirement()
                        .addList(securitySchemeName))
                // define como o Bearer Token funciona na UI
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

    @Bean
    public OperationCustomizer swaggerPageableCustomizer() {
        return (operation, handlerMethod) -> {
            // remove o parâmetro pageable confuso do Swagger
            if (operation.getParameters() != null) {
                operation.getParameters().removeIf(p -> p.getName().equals("pageable"));
            }

            // verifica se o método tem Pageable como parâmetro
            boolean hasPageable = Arrays.stream(handlerMethod.getMethodParameters())
                    .anyMatch(p -> p.getParameterType().equals(Pageable.class));

            if (hasPageable) {
                // adiciona os parâmetros separados no lugar do pageable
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