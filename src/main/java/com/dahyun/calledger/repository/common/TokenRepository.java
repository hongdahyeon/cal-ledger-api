package com.dahyun.calledger.repository.common;

import com.dahyun.calledger.common.constant.TokenType;
import com.dahyun.calledger.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * packageName    : com.dahyun.calledger.repository.common
 * fileName       : TokenRepository
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
public interface TokenRepository extends JpaRepository<Token, Long>, TokenRepositoryCustom {

    // 토큰 문자열과 유형(AT/RT)으로 단건 조회
    Optional<Token> findTokenByTokenValueAndTokenType(String tokenValue, TokenType tokenType);
}
