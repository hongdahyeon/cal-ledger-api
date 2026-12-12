package com.dahyun.calledger.common.constant;

/**
 * packageName    : com.dahyun.calledger.common.constant
 * fileName       : SecurityConstants
 * author         : note
 * date           : 2026-12-12
 * description    : AT 없이도 외부에서 접근 가능한 허용 URI
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
public final class SecurityConstants {

    private SecurityConstants() {
    }

    public static final String[] PUBLIC_URLS = {
            "/health-check",
            "/auth/register",
            "/auth/login",
            "/auth/signup",
            "/auth/reissue",
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/h2-console/**"
    };
}
