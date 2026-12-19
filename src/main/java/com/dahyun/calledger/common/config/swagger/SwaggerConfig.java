package com.dahyun.calledger.common.config.swagger;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * packageName    : com.dahyun.calledger.common.config.swagger
 * fileName       : SwaggerConfig
 * author         : note
 * date           : 2026-12-11
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-11        note       최초 생성
 */

@Configuration
public class SwaggerConfig {

    @Value("${spring.application.name}")
    private String applicationName;

    @Bean
    public OpenAPI openAPI() {
        String jwtSchemeName = "bearerAuth";

        // API 요청 헤더에 인증 토큰을 포함시키기 위한 설정
        SecurityRequirement securityRequirement = new SecurityRequirement().addList(jwtSchemeName);

        // JWT Bearer 인증 스키마 정의
        Components components = new Components()
                .addSecuritySchemes(jwtSchemeName, new SecurityScheme()
                        .name(jwtSchemeName)
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT"));

        // context-path(/api)가 반영된 로컬 서버 URL 명시
        Server localServer = new Server()
                .url("http://cal-ledger:8081/api")
                .description("Local Development Server");

        return new OpenAPI()
                .info(new Info()
                        .title("CalLedger API 명세서")
                        .description("가계부 & 캘린더 통합 웹 서비스 백엔드 REST API 문서")
                        .version("v1.0.0"))
                .servers(List.of(localServer))
                .addSecurityItem(securityRequirement)
                .components(components);
    }

}
