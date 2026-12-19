package com.dahyun.calledger.dto.request.auth;

import jakarta.validation.constraints.NotBlank;

/**
 * packageName    : com.dahyun.calledger.dto.request.auth
 * fileName       : LoginUserRequestDto
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
public record LoginUserRequestDto(
        @NotBlank
        String email,

        @NotBlank
        String password
) {
}
