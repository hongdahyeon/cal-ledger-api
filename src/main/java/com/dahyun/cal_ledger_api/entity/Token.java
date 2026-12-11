package com.dahyun.cal_ledger_api.entity;

import com.dahyun.cal_ledger_api.constant.TokenStatus;
import com.dahyun.cal_ledger_api.constant.TokenType;
import com.dahyun.cal_ledger_api.constant.YnCode;
import com.dahyun.cal_ledger_api.entity.common.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

/**
 * packageName    : com.dahyun.cal_ledger_api.entity
 * fileName       : Token
 * author         : note
 * date           : 2026-12-11
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-11        note       최초 생성
 *                              - index 용도: 매 API 요청마다 발생하는 Full Table Scan 방지
 *                              - master_user_id & status -> 단일 브라우저 정책
 */

@Entity
@Table(name = "token", indexes = {
        @Index(name = "idx_token_value", columnList = "token_value"),
        @Index(name = "idx_token_user_status", columnList = "master_user_id, status")
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Token extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "master_user_id", nullable = false)
    private MasterUser user;

    @Enumerated(EnumType.STRING)
    @Column(name = "token_type", nullable = false, length = 10)
    private TokenType tokenType;

    @Column(name = "token_value", nullable = false, length = 512)
    private String tokenValue;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TokenStatus status = TokenStatus.USE;

    @Column(name = "expired_dt", nullable = false)
    private LocalDateTime expiredDt;

    public void discard() {
        this.status = TokenStatus.DISCARD;
    }
}
