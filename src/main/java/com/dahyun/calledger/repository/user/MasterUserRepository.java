package com.dahyun.calledger.repository.user;

import com.dahyun.calledger.entity.MasterUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * packageName    : com.dahyun.calledger.repository.user
 * fileName       : MasterUserRepository
 * author         : note
 * date           : 2026-12-12
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
public interface MasterUserRepository extends JpaRepository<MasterUser, Long>, MasterUserRepositoryCustom {

    Optional<MasterUser> findByEmail(String email);

    boolean existsByEmail(String email);
}
