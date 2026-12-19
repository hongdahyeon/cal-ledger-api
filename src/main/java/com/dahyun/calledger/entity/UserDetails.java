package com.dahyun.calledger.entity;

import com.dahyun.calledger.common.constant.Gender;
import com.dahyun.calledger.common.constant.UserRole;
import com.dahyun.calledger.entity.common.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.*;

/**
 * packageName    : com.dahyun.calledger.entity
 * fileName       : UserDetails
 * author         : note
 * date           : 2026-12-11
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-11        note       최초 생성
 */

@Entity
@Table(name = "user_details")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class UserDetails extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long uuid;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "master_user_id", nullable = false, unique = true)
    private MasterUser user;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 10)
    private Gender gender;

    @Column(name = "profile_id")
    private Long profileId;

    @Column(name = "tel_no", length = 20)
    private String telNo;

    @Column(name = "address", length = 255)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 20)
    private UserRole role;
}
