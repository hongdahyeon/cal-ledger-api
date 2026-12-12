package com.dahyun.calledger.dto.response.auth;

import com.dahyun.calledger.common.constant.UserRole;
import com.dahyun.calledger.entity.MasterUser;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * packageName    : com.dahyun.calledger.dto.response.auth
 * fileName       : LoginUserResponseDto
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginUserResponseDto {
    private Long userId;
    private String email;
    private String name;
    private UserRole role;

    public static LoginUserResponseDto of(MasterUser user, UserRole role) {
        return LoginUserResponseDto.builder()
                .userId(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .role(role)
                .build();
    }
}
