package com.dahyun.calledger.dto.common;

import com.dahyun.calledger.common.constant.ErrorCode;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import org.springframework.validation.BindingResult;

import java.time.LocalDateTime;
import java.util.List;

/**
 * packageName    : com.dahyun.calledger.common.dto.common
 * fileName       : ApiResponse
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
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private final LocalDateTime timestamp;
    private final int status;
    private final String code;
    private final String message;
    private final T data;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private final List<FieldErrorDetail> errors;

    // 1. 성공 응답 (data 포함)
    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .code("S000")
                .message("요청이 성공적으로 처리되었습니다.")
                .data(data)
                .build();
    }

    // 2. 성공 응답 (data 없음)
    public static ApiResponse<Void> success() {
        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(200)
                .code("S000")
                .message("요청이 성공적으로 처리되었습니다.")
                .build();
    }

    // 3. 에러 응답 (기본 메시지)
    public static ApiResponse<Void> fail(ErrorCode errorCode) {
        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(errorCode.getStatus().value())
                .code(errorCode.getCode())
                .message(errorCode.getMessage())
                .build();
    }

    // 4. 에러 응답 (커스텀 상세 메시지)
    public static ApiResponse<Void> fail(ErrorCode errorCode, String customMessage) {
        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(errorCode.getStatus().value())
                .code(errorCode.getCode())
                .message(customMessage)
                .build();
    }

    // 5. 에러 응답 (@Valid 유효성 검증 실패)
    public static ApiResponse<Void> fail(ErrorCode errorCode, BindingResult bindingResult) {
        List<FieldErrorDetail> fieldErrors = bindingResult.getFieldErrors().stream()
                .map(error -> new FieldErrorDetail(
                        error.getField(),
                        error.getRejectedValue() == null ? "" : error.getRejectedValue().toString(),
                        error.getDefaultMessage()
                ))
                .toList();

        return ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(errorCode.getStatus().value())
                .code(errorCode.getCode())
                .message(errorCode.getMessage())
                .errors(fieldErrors)
                .build();
    }

    @Getter
    public static class FieldErrorDetail {
        private final String field;
        private final String value;
        private final String reason;

        public FieldErrorDetail(String field, String value, String reason) {
            this.field = field;
            this.value = value;
            this.reason = reason;
        }
    }
}
