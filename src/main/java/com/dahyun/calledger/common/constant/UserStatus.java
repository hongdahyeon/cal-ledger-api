package com.dahyun.calledger.common.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * packageName    : com.dahyun.calledger.common.constant
 * fileName       : UserStatus
 * author         : note
 * date           : 2026-12-11
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-11        note       최초 생성
 */
@Getter
@RequiredArgsConstructor
public enum UserStatus {
    USE("USE", "사용"),
    LOCK("LOCK", "잠금"),
    WITHDRAW("LEAVE", "탈퇴");

    private final String code;
    private final String name;

    public boolean isEnabled() {
        return this == USE;
    }

    public boolean isAccountNonLocked() {
        return this != LOCK;
    }
}
