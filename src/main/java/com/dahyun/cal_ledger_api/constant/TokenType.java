package com.dahyun.cal_ledger_api.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * packageName    : com.dahyun.cal_ledger_api.constant
 * fileName       : TokenType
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
public enum TokenType {
    AT("AT", "Access Token"),
    RT("RT", "Refresh Token");

    private final String code;
    private final String name;
}