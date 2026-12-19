package com.dahyun.calledger.service.auth;

import com.dahyun.calledger.dto.request.auth.LoginUserRequestDto;
import com.dahyun.calledger.dto.request.auth.RegisterRequestDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * packageName    : com.dahyun.calledger.service.auth
 * fileName       : AuthService
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
public interface AuthService {
    Long register(RegisterRequestDto request);
    void login(LoginUserRequestDto request, HttpServletResponse response);
    void reissue(HttpServletRequest request, HttpServletResponse response);
    void logout(Long userId, HttpServletResponse response);
}