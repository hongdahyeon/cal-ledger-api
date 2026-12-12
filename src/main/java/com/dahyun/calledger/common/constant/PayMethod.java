package com.dahyun.calledger.common.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * packageName    : com.dahyun.calledger.common.constant
 * fileName       : PayMethod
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
public enum PayMethod {
    CASH("CASH", "현금"),
    CARD("CARD", "카드"),
    TRANSFER("TRANSFER", "계좌이체");

    private final String code;
    private final String name;
}