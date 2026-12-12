package com.dahyun.calledger.repository.common;

import com.dahyun.calledger.common.constant.TokenType;
import com.dahyun.calledger.entity.Token;

import java.util.Optional;

/**
 * packageName    : com.dahyun.calledger.repository.common
 * fileName       : TokenRepositoryCustom
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
public interface TokenRepositoryCustom {
    // 특정 유저의 모든 USE 상태 토큰(AT, RT) 일괄 DISCARD 처리 (로그인, 로그아웃, RT 만료 시)
    long discardAllActiveTokensByUserId(Long userId);

    // 특정 유저의 특정 유형(AT 또는 RT) USE 상태 토큰만 DISCARD 처리 (AT 단독 재발급 시)
    long discardActiveTokensByUserIdAndTokenType(Long userId, TokenType tokenType);
}
