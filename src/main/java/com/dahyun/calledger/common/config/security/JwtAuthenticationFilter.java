package com.dahyun.calledger.common.config.security;

import com.dahyun.calledger.common.config.security.token.JwtProvider;
import com.dahyun.calledger.common.constant.ErrorCode;
import com.dahyun.calledger.common.constant.SecurityConstants;
import com.dahyun.calledger.common.constant.TokenStatus;
import com.dahyun.calledger.common.constant.TokenType;
import com.dahyun.calledger.common.error.CustomException;
import com.dahyun.calledger.dto.response.auth.LoginUserResponseDto;
import com.dahyun.calledger.entity.Token;
import com.dahyun.calledger.repository.common.TokenRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;

/**
 * packageName    : com.dahyun.calledger.common.config.security
 * fileName       : JwtAuthenticationFilter
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;
    private final TokenRepository tokenRepository;
    private static final AntPathMatcher pathMatcher = new AntPathMatcher();

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return Arrays.stream(SecurityConstants.PUBLIC_URLS)
                .anyMatch(pattern -> pathMatcher.match(pattern, path));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String accessToken = extractTokenFromCookie(request, "accessToken");
        System.out.println("accessToken = " + accessToken);
        if (StringUtils.hasText(accessToken)) {
            try {
                // AT 서명 및 만료 시간(exp) 검증
                jwtProvider.validateToken(accessToken);

                // 토큰 타입이 AT가 맞는지 체크
                if (!TokenType.AT.getCode().equals(jwtProvider.getTokenType(accessToken))) {
                    throw new CustomException(ErrorCode.INVALID_TOKEN);
                }

                // DB에서 AT 정보 조회
                Token storedAt = tokenRepository.findTokenByTokenValueAndTokenType(accessToken, TokenType.AT)
                        .orElseThrow(() -> new CustomException(ErrorCode.INVALID_TOKEN));

                // AT가 폐기된 토큰인지 확인
                if (storedAt.getStatus() == TokenStatus.DISCARD) {
                    throw new CustomException(ErrorCode.DISCARDED_TOKEN);
                }

                // 검증 통과 -> CustomAuthentication 생성 후 SecurityContext 등록
                LoginUserResponseDto jwtTokenLoginUser = jwtProvider.getLoginUser(accessToken);
                CustomAuthentication authentication = new CustomAuthentication(jwtTokenLoginUser);
                SecurityContextHolder.getContext().setAuthentication(authentication);

            } catch (CustomException e) {
                request.setAttribute("exception", e.getErrorCode());
            }
        }

        filterChain.doFilter(request, response);
    }

    private String extractTokenFromCookie(HttpServletRequest request, String cookieName) {
        if (request.getCookies() == null) return null;
        return Arrays.stream(request.getCookies())
                .filter(cookie -> cookieName.equals(cookie.getName()))
                .map(Cookie::getValue)
                .findFirst()
                .orElse(null);
    }
}
