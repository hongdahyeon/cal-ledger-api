package com.dahyun.calledger.common.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * packageName    : com.dahyun.calledger.common.constant
 * fileName       : Gender
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
@Getter
@RequiredArgsConstructor
public enum Gender {
    MALE("MALE", "남성"),
    FEMALE("FEMALE", "여성");

    private final String code;
    private final String name;
}