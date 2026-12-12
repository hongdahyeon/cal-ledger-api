package com.dahyun.calledger.common.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

/**
 * packageName    : com.dahyun.calledger.common.constant
 * fileName       : ErrorCode
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // 공통
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "C001", "잘못된 입력값입니다."),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "C002", "허용되지 않은 HTTP 메서드입니다."),
    ENTITY_NOT_FOUND(HttpStatus.NOT_FOUND, "C003", "요청한 데이터를 찾을 수 없습니다."),
    INVALID_TYPE_VALUE(HttpStatus.BAD_REQUEST, "C004", "요청 파라미터 타입이 올바르지 않습니다."),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C999", "서버 내부 오류가 발생했습니다."),

    // 인증, 인가, 토큰
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "A001", "인증이 필요한 요청입니다."),
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "A002", "해당 리소스에 대한 접근 권한이 없습니다."),
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "A003", "유효하지 않은 토큰입니다."),
    // TODO: EXPIRED_TOKEN을 받은 프론트는 "/api/auth/reissue" 호출하도록 한다
    EXPIRED_TOKEN(HttpStatus.UNAUTHORIZED, "A004", "만료된 Access Token입니다. 토큰을 재발급해주세요."),
    DISCARDED_TOKEN(HttpStatus.UNAUTHORIZED, "A005", "폐기된 토큰입니다. 다시 로그인해주세요."),
    // TODO: EXPIRED_REFRESH_TOKEN을 받은 프론트는 로그인 페이지로 유저를 리디렉션 시킨다
    EXPIRED_REFRESH_TOKEN(HttpStatus.UNAUTHORIZED, "A006", "만료된 Refresh Token입니다. 다시 로그인해주세요."),

    // 계정, 로그인
    LOGIN_FAILED(HttpStatus.UNAUTHORIZED, "A005", "이메일 또는 비밀번호가 일치하지 않습니다."),
    ACCOUNT_LOCKED(HttpStatus.FORBIDDEN, "A006", "로그인 실패 횟수 초과로 잠금 처리된 계정입니다."),
    ACCOUNT_LEAVED(HttpStatus.FORBIDDEN, "A007", "탈퇴 처리된 계정입니다."),

    // 유저
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "U001", "존재하지 않는 사용자입니다."),
    DUPLICATE_EMAIL(HttpStatus.CONFLICT, "U002", "이미 사용 중인 이메일입니다.")
    ;

    private final HttpStatus status;
    private final String code;
    private final String message;
}
