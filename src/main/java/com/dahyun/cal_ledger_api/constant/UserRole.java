package com.dahyun.cal_ledger_api.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * packageName    : com.dahyun.cal_ledger_api.constant
 * fileName       : UserRole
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
public enum UserRole {
    SYSTEM("ROLE_SYSTEM", "시스템"),
    ADMIN("ROLE_ADMIN", "관리자"),
    USER("ROLE_USER", "일반 사용자");

    private final String code;
    private final String name;
}
