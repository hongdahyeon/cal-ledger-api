package com.dahyun.calledger.controller;

import com.dahyun.calledger.dto.common.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * packageName    : com.dahyun.calledger.controller
 * fileName       : HealthCheckController
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */

@Tag(name = "Health Check", description = "서버 상태 및 공통 예외 응답 테스트 API")
@RestController
public class HealthCheckController {

    @Operation(summary = "서버 헬스 체크", description = "API 서버의 정상 구동 여부를 공통 응답 규격(ApiResponse)으로 반환합니다.")
    @GetMapping("/health-check")
    public ResponseEntity<ApiResponse<String>> healthCheck() {
        return ResponseEntity.ok(ApiResponse.success("CalLedger API Server is running!"));
    }
}
