package com.dahyun.calledger.repositoryImpl.common;

import com.dahyun.calledger.common.constant.TokenStatus;
import com.dahyun.calledger.common.constant.TokenType;
import com.dahyun.calledger.repository.common.TokenRepositoryCustom;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

import static com.dahyun.calledger.entity.QToken.token;

/**
 * packageName    : com.dahyun.calledger.repositoryImpl.common
 * fileName       : TokenRepositoryImpl
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */

@Repository
@RequiredArgsConstructor
public class TokenRepositoryImpl implements TokenRepositoryCustom {
    private final JPAQueryFactory queryFactory;
    private final EntityManager entityManager;

    @Override
    public long discardAllActiveTokensByUserId(Long userId) {
        long updatedCount = queryFactory
                .update(token)
                .set(token.status, TokenStatus.DISCARD)
                .set(token.updtDt, LocalDateTime.now())
                .set(token.updtId, userId)
                .where(
                    token.user.id.eq(userId),
                    token.status.eq(TokenStatus.USE)
                )
                .execute();

        entityManager.flush();
        entityManager.clear();
        return updatedCount;
    }

    @Override
    public long discardActiveTokensByUserIdAndTokenType(Long userId, TokenType tokenType) {
        long updatedCount = queryFactory
                .update(token)
                .set(token.status, TokenStatus.DISCARD)
                .set(token.updtDt, LocalDateTime.now())
                .set(token.updtId, userId)
                .where(
                    token.user.id.eq(userId),
                    token.tokenType.eq(tokenType),
                    token.status.eq(TokenStatus.USE)
                )
                .execute();

        entityManager.flush();
        entityManager.clear();
        return updatedCount;
    }
}
