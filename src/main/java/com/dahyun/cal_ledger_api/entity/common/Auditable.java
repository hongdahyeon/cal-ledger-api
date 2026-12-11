package com.dahyun.cal_ledger_api.entity.common;

import java.time.LocalDateTime;

/**
 * packageName    : com.dahyun.cal_ledger_api.entity.common
 * fileName       : Auditable
 * author         : note
 * date           : 2026-12-11
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-11        note       최초 생성
 */
public interface Auditable {
    LocalDateTime getRegDt();
    LocalDateTime getUpdtDt();
    Long getRegId();
    Long getUpdtId();
}
