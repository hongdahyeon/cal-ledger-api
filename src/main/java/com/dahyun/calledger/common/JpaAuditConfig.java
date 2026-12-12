package com.dahyun.calledger.common;

import com.dahyun.calledger.common.config.security.CustomAuthentication;
import com.dahyun.calledger.dto.response.auth.LoginUserResponseDto;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

/**
 * packageName    : com.dahyun.calledger.common
 * fileName       : JpaAuditConfig
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
@Configuration
@EnableJpaAuditing
public class JpaAuditConfig {

    @Bean
    public AuditorAware<Long> auditorAware() {
        return () -> {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            // 비로그인(회원가입, 로그인, 배치 등) 상태일 때는 시스템 기본 ID(0L) 반환
            if (authentication == null || !authentication.isAuthenticated()
                    || !(authentication instanceof CustomAuthentication)) {
                return Optional.of(0L);
            }

            LoginUserResponseDto loginUser = (LoginUserResponseDto) authentication.getPrincipal();
            return Optional.ofNullable(loginUser.getUserId()).or(() -> Optional.of(0L));
        };
    }
}
