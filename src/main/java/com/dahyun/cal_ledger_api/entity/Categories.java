package com.dahyun.cal_ledger_api.entity;

import com.dahyun.cal_ledger_api.constant.YnCode;
import com.dahyun.cal_ledger_api.entity.common.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.*;

/**
 * packageName    : com.dahyun.cal_ledger_api.entity
 * fileName       : Categories
 * author         : note
 * date           : 2026-12-11
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-11        note       최초 생성
 */

@Entity
@Table(name = "categories")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Categories extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "upper_category", length = 50)
    private String upperCategory;

    @Column(name = "category", nullable = false, unique = true, length = 50)
    private String category;

    @Column(name = "description", length = 255)
    private String description;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "use_at", nullable = false, length = 1)
    private YnCode useAt = YnCode.Y;
}