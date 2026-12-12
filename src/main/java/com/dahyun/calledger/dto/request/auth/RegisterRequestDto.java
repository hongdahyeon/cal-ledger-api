package com.dahyun.calledger.dto.request.auth;

import com.dahyun.calledger.common.constant.Gender;
import com.dahyun.calledger.common.constant.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * packageName    : com.dahyun.calledger.dto.request.auth
 * fileName       : RegisterRequestDto
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
public record RegisterRequestDto(
        @NotBlank
        String email,

        @NotBlank
        String password,

        @NotBlank
        String name,

        @NotNull
        Gender gender,

        String telNo,

        String address,

        UserRole role
) {
}
