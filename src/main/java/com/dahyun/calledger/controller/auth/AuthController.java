package com.dahyun.calledger.controller.auth;

import com.dahyun.calledger.dto.common.ApiResponse;
import com.dahyun.calledger.dto.request.auth.LoginUserRequestDto;
import com.dahyun.calledger.dto.request.auth.RegisterRequestDto;
import com.dahyun.calledger.dto.response.auth.LoginUserResponseDto;
import com.dahyun.calledger.service.auth.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * packageName    : com.dahyun.calledger.controller.auth
 * fileName       : AuthController
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */

@Tag(name = "Auth", description = "인증 및 토큰 관리 API")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "회원가입", description = "회원 기본정보 및 상세정보를 등록하고 생성된 회원 ID를 반환합니다.")
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Long>> register(@Valid @RequestBody RegisterRequestDto request) {
        Long userId = authService.register(request);
        return ResponseEntity.ok(ApiResponse.success(userId));
    }

    @Operation(summary = "로그인", description = "이메일/비밀번호 검증 후 AT(30분), RT(10일)를 쿠키로 발급합니다.")
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Void>> login(@Valid @RequestBody LoginUserRequestDto request,
                                                   HttpServletResponse response) {
        authService.login(request, response);
        return ResponseEntity.ok(ApiResponse.success());
    }

    @Operation(summary = "Access Token 재발급", description = "쿠키의 RT가 유효하면 AT만 재발급하고, 만료 시 모든 토큰을 폐기합니다.")
    @PostMapping("/reissue")
    public ResponseEntity<ApiResponse<Void>> reissue(HttpServletRequest request,
                                                     HttpServletResponse response) {
        authService.reissue(request, response);
        return ResponseEntity.ok(ApiResponse.success());
    }

    @Operation(summary = "로그아웃", description = "DB의 활성 AT/RT를 모두 폐기하고 인증 쿠키를 삭제합니다.")
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(@AuthenticationPrincipal LoginUserResponseDto loginUser,
                                                    HttpServletResponse response) {
        authService.logout(loginUser.getUserId(), response);
        return ResponseEntity.ok(ApiResponse.success());
    }
}