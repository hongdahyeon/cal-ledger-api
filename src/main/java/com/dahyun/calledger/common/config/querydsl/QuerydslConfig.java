package com.dahyun.calledger.common.config.querydsl;

import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 * packageName    : com.dahyun.calledger.common.config.querydsl
 * fileName       : QuerydslConfig
 * author         : note
 * date           : 2026-12-12
 * description    :
 *
 *  다음과 같은 Querydsl 사용을 위해 Config 파일을 생성해야 하는 이유는 다음과 같다.
 *  1. 매번 반복해서 의존성 주입을 막기 위함
 *  - QueryDSL을 실행하기 위해서는 내부적으로 JPA의 EntityManager을 감싼 JPAQueryFactory 객체가 필요하다.
 *  - 하지만 이를 Bean으로 등록해두지 않으면, 매번 @PersistenceContext EntityManager em; 을 선언하고,
 *    이를 QueryFactory에 담아서 생성해야 한다.
 * - 따라서 미리 다음과 같이 Bean으로 등록해두고, 빈으로 등록한 QueryFactory를 가져다 사용하도록 한다.
 * 2. 다중 DB 사용을 위해
 * - 다중 DB를 사용하는 곳이라면 더욱 필수적인데, 이유는 다음과 같다. 앞서 언급했듯이 빈을 등록해두지 않으면
 *   가능한 방법의 경우 단일DB인 경우이다.
 *   2개의 DB 설정 파일을 각각 선언해두었다면, 별도의 EntityManager을 생성했을 것이고, 각각의 QueryFactory가 필요로 해진다.
 *
 * 00. 추가
 * - 만일 멀티DB로 인해 JPAQueryFactory 여러개가 빈으로 등록되었다면, 사용 시점에 Qualifier을 통해 선언해주어야 하지만
 *   ledgerQueryFactory의 경우 Primary 선언을 해두었기에 필요없다.
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-12        note       최초 생성
 */
@Configuration
public class QuerydslConfig {

    @PersistenceContext(unitName = "ledger")
    private EntityManager ledgerEntityManager;

    @Primary
    @Bean(name = "ledgerQueryFactory")
    public JPAQueryFactory ledgerQueryFactory() {
        return new JPAQueryFactory(ledgerEntityManager);
    }
}
