package com.dahyun.calledger.repository.user;

import com.dahyun.calledger.entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * packageName    : com.dahyun.calledger.repository.user
 * fileName       : UserDetailsRepository
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
public interface UserDetailsRepository extends JpaRepository<UserDetails, Long>, UserDetailsRepositoryCustom {

    Optional<UserDetails> findByUserId(Long userId);
}
