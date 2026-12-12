package com.dahyun.calledger.service.token;

import com.dahyun.calledger.dto.response.auth.LoginUserResponseDto;
import com.dahyun.calledger.entity.MasterUser;
import com.dahyun.calledger.entity.Token;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * packageName    : com.dahyun.calledger.service.token
 * fileName       : TokenService
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
public interface TokenService {

    // 로그인 시 기존 토큰 폐기 후 AT/RT 발급·저장 및 쿠키 등록
    void issueTokens(MasterUser user, LoginUserResponseDto loginUser, HttpServletResponse response);

    // AT 재발급 (기존 AT 폐기 후 신규 AT 발급·저장 및 쿠키 등록)
    void reissueAccessToken(MasterUser user, LoginUserResponseDto loginUser, HttpServletResponse response);

    // 쿠키에서 RT 추출 및 유효성(DB 상태 + 만료 + 서명) 검증
    Token validateAndGetRefreshToken(HttpServletRequest request, HttpServletResponse response);

    // 해당 유저의 모든 활성 토큰 폐기 및 브라우저 쿠키 삭제
    void discardAllTokensAndClearCookies(Long userId, HttpServletResponse response);
}
