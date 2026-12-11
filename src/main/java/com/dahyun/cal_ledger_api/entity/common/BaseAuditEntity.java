package com.dahyun.cal_ledger_api.entity.common;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * packageName    : com.dahyun.cal_ledger_api.entity.common
 * fileName       : BaseAuditEntity
 * author         : note
 * date           : 2026-12-11
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-11        note       최초 생성
 */
@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseAuditEntity implements Auditable {

    @CreatedDate
    @Column(name = "reg_dt", nullable = false, updatable = false)
    private LocalDateTime regDt;

    @LastModifiedDate
    @Column(name = "updt_dt", nullable = false)
    private LocalDateTime updtDt;

    @CreatedBy
    @Column(name = "reg_id", nullable = false, updatable = false)
    private Long regId;

    @LastModifiedBy
    @Column(name = "updt_id", nullable = false)
    private Long updtId;
}
