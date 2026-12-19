package com.dahyun.calledger.common.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;

import java.util.Arrays;

/**
 * packageName    : com.dahyun.calledger.common.util
 * fileName       : CookieUtil
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
public final class CookieUtil {

    private CookieUtil() {
    }

    // HttpOnly 보안 쿠키 생성 (토큰 등 민감 정보용)
    public static void addHttpOnlyCookie(HttpServletResponse response, String name, String value, long maxAgeSeconds) {
        addCookie(response, name, value, maxAgeSeconds, true);
    }

    // 일반 쿠키 생성 (프론트 JS에서도 접근 가능한 UI 상태값 등)
    public static void addCookie(HttpServletResponse response, String name, String value, long maxAgeSeconds) {
        addCookie(response, name, value, maxAgeSeconds, false);
    }

    // 공통 쿠키 생성 내부 메서드
    public static void addCookie(HttpServletResponse response, String name, String value, long maxAgeSeconds, boolean httpOnly) {
        ResponseCookie cookie = ResponseCookie.from(name, value)
                .path("/")
                .httpOnly(httpOnly)
                .secure(false) // HTTPS 운영 환경 전환 시 true로 변경
                .sameSite("Lax")
                .maxAge(maxAgeSeconds)
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

    // 쿠키 삭제 (만료 시간 0 설정)
    public static void deleteCookie(HttpServletResponse response, String name) {
        ResponseCookie cookie = ResponseCookie.from(name, "")
                .path("/")
                .httpOnly(true)
                .maxAge(0)
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }

    // 쿠키 조회
    public static String getCookieValue(HttpServletRequest request, String name) {
        if (request.getCookies() == null) {
            return null;
        }
        return Arrays.stream(request.getCookies())
                .filter(cookie -> name.equals(cookie.getName()))
                .map(Cookie::getValue)
                .findFirst()
                .orElse(null);
    }
}
