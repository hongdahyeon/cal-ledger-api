package com.dahyun.cal_ledger_api.entity;

import com.dahyun.cal_ledger_api.constant.UserStatus;
import com.dahyun.cal_ledger_api.entity.common.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.*;

/**
 * packageName    : com.dahyun.cal_ledger_api.entity
 * fileName       : MasterUser
 * author         : note
 * date           : 2026-12-11
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-11        note       최초 생성
 */
@Entity
@Table(name = "master_user")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class MasterUser extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private UserStatus status = UserStatus.USE;

    @Builder.Default
    @Column(name = "fail_cnt", nullable = false)
    private Integer failCnt = 0;
}
