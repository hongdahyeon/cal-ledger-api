package com.dahyun.calledger.common.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * packageName    : com.dahyun.calledger.common.constant
 * fileName       : CalendarType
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
public enum CalendarType {
    PERSONAL("PERSONAL", "개인 캘린더"),
    SHARED("SHARED", "공유 캘린더");

    private final String code;
    private final String name;
}