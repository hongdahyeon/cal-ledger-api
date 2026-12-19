package com.dahyun.calledger.serviceImpl.auth;

import com.dahyun.calledger.common.constant.ErrorCode;
import com.dahyun.calledger.common.constant.UserRole;
import com.dahyun.calledger.common.constant.UserStatus;
import com.dahyun.calledger.common.error.CustomException;
import com.dahyun.calledger.dto.request.auth.LoginUserRequestDto;
import com.dahyun.calledger.dto.request.auth.RegisterRequestDto;
import com.dahyun.calledger.dto.response.auth.LoginUserResponseDto;
import com.dahyun.calledger.entity.MasterUser;
import com.dahyun.calledger.entity.Token;
import com.dahyun.calledger.entity.UserDetails;
import com.dahyun.calledger.repository.user.MasterUserRepository;
import com.dahyun.calledger.repository.user.UserDetailsRepository;
import com.dahyun.calledger.service.auth.AuthService;
import com.dahyun.calledger.service.token.TokenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * packageName    : com.dahyun.calledger.serviceImpl.auth
 * fileName       : AuthServiceImpl
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthServiceImpl implements AuthService {

    private final MasterUserRepository masterUserRepository;
    private final UserDetailsRepository userDetailsRepository;
    private final TokenService tokenService;
    private final PasswordEncoder passwordEncoder;

    // 회원가입
    @Override
    @Transactional
    public Long register(RegisterRequestDto request) {
        if (masterUserRepository.existsByEmail(request.email())) {
            throw new CustomException(ErrorCode.DUPLICATE_EMAIL);
        }

        MasterUser user = MasterUser.builder()
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .name(request.name())
                .status(UserStatus.USE)
                .failCnt(0)
                .build();
        MasterUser savedUser = masterUserRepository.save(user);

        UserRole assignedRole = (request.role() != null) ? request.role() : UserRole.USER;

        UserDetails userDetails = UserDetails.builder()
                .user(savedUser)
                .gender(request.gender())
                .telNo(request.telNo())
                .address(request.address())
                .role(assignedRole)
                .build();
        userDetailsRepository.save(userDetails);

        return savedUser.getId();
    }

    // 로그인: 기존 AT/RT 전부 폐기 후 신규 AT(30분), RT(10일) 발급
    @Override
    public void login(LoginUserRequestDto request, HttpServletResponse response) {
        MasterUser user = masterUserRepository.findByEmail(request.email())
                .orElseThrow(() -> new CustomException(ErrorCode.LOGIN_FAILED));

        if (user.getStatus() == UserStatus.LOCK) {
            throw new CustomException(ErrorCode.ACCOUNT_LOCKED);
        }
        if (user.getStatus() == UserStatus.LEAVE) {
            throw new CustomException(ErrorCode.ACCOUNT_LEAVED);
        }
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new CustomException(ErrorCode.LOGIN_FAILED);
        }

        UserDetails userDetails = userDetailsRepository.findByUserId(user.getId())
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        LoginUserResponseDto loginUser = LoginUserResponseDto.of(user, userDetails.getRole());
        tokenService.issueTokens(user, loginUser, response);
    }

    // AT 재발급: RT 검증 후 유효 시 AT만 재발급 / 만료 시 AT·RT 일괄 폐기
    @Override
    @Transactional(noRollbackFor = CustomException.class) // 예외가 발생해도 AT, RT 폐기 처리를 위함
    public void reissue(HttpServletRequest request, HttpServletResponse response) {
        // 쿠키에서 RT 추출 및 유효성(DB 상태 + 만료 + 서명) 검증
        Token storedRt = tokenService.validateAndGetRefreshToken(request, response);
        MasterUser user = storedRt.getUser();

        UserDetails userDetails = userDetailsRepository.findByUserId(user.getId())
                .orElseThrow(() -> new CustomException(ErrorCode.USER_NOT_FOUND));

        LoginUserResponseDto loginUser = LoginUserResponseDto.of(user, userDetails.getRole());
        tokenService.reissueAccessToken(user, loginUser, response);
    }

    // 로그아웃: 해당 유저의 모든 활성 토큰 폐기 및 쿠키 삭제
    @Override
    public void logout(Long userId, HttpServletResponse response) {
        tokenService.discardAllTokensAndClearCookies(userId, response);
    }
}