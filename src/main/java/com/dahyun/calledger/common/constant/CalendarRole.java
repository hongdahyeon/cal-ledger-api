package com.dahyun.calledger.common.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * packageName    : com.dahyun.calledger.common.constant
 * fileName       : CalendarRole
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
public enum CalendarRole {
    OWNER("OWNER", "소유자"),
    EDITOR("EDITOR", "편집자"),
    VIEWER("VIEWER", "조회자");

    private final String code;
    private final String name;
}