package com.dahyun.calledger.serviceImpl.token;

import com.dahyun.calledger.common.config.security.token.JwtProvider;
import com.dahyun.calledger.common.constant.ErrorCode;
import com.dahyun.calledger.common.constant.TokenStatus;
import com.dahyun.calledger.common.constant.TokenType;
import com.dahyun.calledger.common.error.CustomException;
import com.dahyun.calledger.common.util.CookieUtil;
import com.dahyun.calledger.dto.response.auth.LoginUserResponseDto;
import com.dahyun.calledger.entity.MasterUser;
import com.dahyun.calledger.entity.Token;
import com.dahyun.calledger.repository.common.TokenRepository;
import com.dahyun.calledger.service.token.TokenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

/**
 * packageName    : com.dahyun.calledger.serviceImpl.token
 * fileName       : TokenServiceImpl
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TokenServiceImpl implements TokenService {

    private static final String ACCESS_TOKEN_COOKIE = "accessToken";
    private static final String REFRESH_TOKEN_COOKIE = "refreshToken";

    private final TokenRepository tokenRepository;
    private final JwtProvider jwtProvider;

    @Override
    @Transactional
    public void issueTokens(MasterUser user, LoginUserResponseDto loginUser, HttpServletResponse response) {
        // 단일 브라우저 정책: 기존 활성 AT, RT 일괄 폐기
        tokenRepository.discardAllActiveTokensByUserId(user.getId());

        createAndSaveTokenWithCookie(user, loginUser, TokenType.AT, response);
        createAndSaveTokenWithCookie(user, loginUser, TokenType.RT, response);
    }

    @Override
    @Transactional
    public void reissueAccessToken(MasterUser user, LoginUserResponseDto loginUser, HttpServletResponse response) {
        // 기존 AT만 폐기 후 새 AT만 발급 (RT 유지)
        tokenRepository.discardActiveTokensByUserIdAndTokenType(user.getId(), TokenType.AT);
        createAndSaveTokenWithCookie(user, loginUser, TokenType.AT, response);
    }

    @Override
    @Transactional(noRollbackFor = CustomException.class) // 예외가 발생해도 AT, RT 폐기 처리를 위함
    public Token validateAndGetRefreshToken(HttpServletRequest request, HttpServletResponse response) {
        String refreshToken = CookieUtil.getCookieValue(request, REFRESH_TOKEN_COOKIE);
        System.out.println("refreshToken = " + refreshToken);
        if (!StringUtils.hasText(refreshToken)) {
            throw new CustomException(ErrorCode.UNAUTHORIZED);
        }

        // 1. JWT 자체 서명 및 만료(exp) 검증 (validateToken 활용)
        try {
            jwtProvider.validateToken(refreshToken);
        } catch (CustomException e) {
            // JWT 자체 만료(EXPIRED_TOKEN)인 경우 -> DB에 해당 RT가 존재하면 연관된 활성 토큰 일괄 폐기 + 쿠키 삭제
            if (e.getErrorCode() == ErrorCode.EXPIRED_TOKEN) {
                tokenRepository.findTokenByTokenValueAndTokenType(refreshToken, TokenType.RT)
                        .ifPresent(rt -> discardAllTokensAndClearCookies(rt.getUser().getId(), response));
                throw new CustomException(ErrorCode.EXPIRED_REFRESH_TOKEN);
            }
            // 서명 위변조 등 INVALID_TOKEN인 경우 쿠키만 정리하고 예외 전달
            CookieUtil.deleteCookie(response, ACCESS_TOKEN_COOKIE);
            CookieUtil.deleteCookie(response, REFRESH_TOKEN_COOKIE);
            throw e;
        }

        // 토큰 타입이 RT가 맞는지 검증 (AT를 refreshToken 쿠키에 넣어 보내는 경우 차단)
        if (!TokenType.RT.getCode().equals(jwtProvider.getTokenType(refreshToken))) {
            throw new CustomException(ErrorCode.INVALID_TOKEN);
        }

        // DB(QueryDSL)에서 RT 조회 및 폐기/만료 상태 교차 검증
        Token storedRt = tokenRepository.findTokenByTokenValueAndTokenType(refreshToken, TokenType.RT)
                .orElseThrow(() -> new CustomException(ErrorCode.INVALID_TOKEN));

        if (storedRt.getStatus() == TokenStatus.DISCARD) {
            CookieUtil.deleteCookie(response, ACCESS_TOKEN_COOKIE);
            CookieUtil.deleteCookie(response, REFRESH_TOKEN_COOKIE);
            throw new CustomException(ErrorCode.DISCARDED_TOKEN);
        }

        if (storedRt.getExpiredDt().isBefore(LocalDateTime.now())) {
            discardAllTokensAndClearCookies(storedRt.getUser().getId(), response);
            throw new CustomException(ErrorCode.EXPIRED_REFRESH_TOKEN);
        }

        return storedRt;
    }

    @Override
    @Transactional
    public void discardAllTokensAndClearCookies(Long userId, HttpServletResponse response) {
        tokenRepository.discardAllActiveTokensByUserId(userId);
        CookieUtil.deleteCookie(response, ACCESS_TOKEN_COOKIE);
        CookieUtil.deleteCookie(response, REFRESH_TOKEN_COOKIE);
    }

    // 토큰 발급 + DB 저장 + HttpOnly 쿠키 세팅 공통 처리
    private void createAndSaveTokenWithCookie(
            MasterUser user,
            LoginUserResponseDto loginUser,
            TokenType tokenType,
            HttpServletResponse response
    ) {
        boolean isAccessToken = (tokenType == TokenType.AT);
        long expireSeconds = isAccessToken
                ? jwtProvider.getAccessTokenExpireSeconds()
                : jwtProvider.getRefreshTokenExpireSeconds();
        String tokenValue = isAccessToken
                ? jwtProvider.createAccessToken(loginUser)
                : jwtProvider.createRefreshToken(loginUser);
        String cookieName = isAccessToken ? ACCESS_TOKEN_COOKIE : REFRESH_TOKEN_COOKIE;

        tokenRepository.save(Token.builder()
                .user(user)
                .tokenType(tokenType)
                .tokenValue(tokenValue)
                .status(TokenStatus.USE)
                .expiredDt(LocalDateTime.now().plusSeconds(expireSeconds))
                .build());

        long cookieMaxAgeSeconds = jwtProvider.getRefreshTokenExpireSeconds();
        CookieUtil.addHttpOnlyCookie(response, cookieName, tokenValue, cookieMaxAgeSeconds);
    }
}
