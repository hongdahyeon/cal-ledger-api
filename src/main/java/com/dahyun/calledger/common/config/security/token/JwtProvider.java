package com.dahyun.calledger.common.config.security.token;

import com.dahyun.calledger.common.constant.ErrorCode;
import com.dahyun.calledger.common.constant.TokenType;
import com.dahyun.calledger.common.constant.UserRole;
import com.dahyun.calledger.common.error.CustomException;
import com.dahyun.calledger.dto.response.auth.LoginUserResponseDto;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * packageName    : com.dahyun.calledger.common.config.security.token
 * fileName       : JwtProvider
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
@Component
public class JwtProvider {

    @Value("${jwt.secret}")
    private String secretKeyPlain;

    @Getter
    @Value("${jwt.access-token-expire-seconds:1800}")
    private long accessTokenExpireSeconds;

    @Getter
    @Value("${jwt.refresh-token-expire-seconds:864000}")
    private long refreshTokenExpireSeconds;

    private SecretKey secretKey;

    @PostConstruct
    protected void init() {
        this.secretKey = Keys.hmacShaKeyFor(secretKeyPlain.getBytes(StandardCharsets.UTF_8));
    }

    // Access Token 생성
    public String createAccessToken(LoginUserResponseDto loginUser) {
        return createToken(TokenType.AT, loginUser);
    }

    // Refresh Token 생성
    public String createRefreshToken(LoginUserResponseDto loginUser) {
        return createToken(TokenType.RT, loginUser);
    }

    private String createToken(TokenType tokenType, LoginUserResponseDto loginUser) {
        long expireSeconds = (tokenType == TokenType.AT)
                ? accessTokenExpireSeconds
                : refreshTokenExpireSeconds;

        Date now = new Date();
        Date expiry = new Date(now.getTime() + expireSeconds * 1000L);

        JwtBuilder builder = Jwts.builder()
                .subject(String.valueOf(loginUser.getUserId()))
                .claim("tokenType", tokenType.getCode())
                .issuedAt(now)
                .expiration(expiry)
                .signWith(secretKey);

        // AT일 때만 사용자 부가 정보 클레임 세팅
        if (tokenType == TokenType.AT) {
            builder.claim("email", loginUser.getEmail())
                    .claim("name", loginUser.getName())
                    .claim("role", loginUser.getRole() != null ? loginUser.getRole().name() : null);
        }

        return builder.compact();
    }

    // 토큰 유효성 검증
    public void validateToken(String token) {
        try {
            parseClaims(token);
        } catch (ExpiredJwtException e) {
            throw new CustomException(ErrorCode.EXPIRED_TOKEN);
        } catch (JwtException | IllegalArgumentException e) {
            throw new CustomException(ErrorCode.INVALID_TOKEN);
        }
    }

    // boolean 반환용 유효성 체크
    public boolean isTokenValid(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    // 토큰 클레임에서 LoginUserDto 복원 (JwtAuthenticationFilter 인증 객체 생성 시 활용 가능)
    public LoginUserResponseDto getLoginUser(String token) {
        Claims claims = parseClaims(token);
        String roleStr = claims.get("role", String.class);

        return LoginUserResponseDto.builder()
                .userId(Long.valueOf(claims.getSubject()))
                .email(claims.get("email", String.class))
                .name(claims.get("name", String.class))
                .role(roleStr != null ? UserRole.valueOf(roleStr) : null)
                .build();
    }

    public String getTokenType(String token) {
        return parseClaims(token).get("tokenType", String.class);
    }

    private Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

}
