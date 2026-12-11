package com.dahyun.cal_ledger_api.config.database;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

/**
 * packageName    : com.dahyun.cal_ledger_api.config.database
 * fileName       : LedgerDBConfiguration
 * author         : note
 * date           : 2026-12-11
 * description    : LedgerDB 설정 파일
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2026-12-11        note-hdh       최초 생성
 */
@EnableJpaRepositories(
        basePackages = "com.dahyun.cal_ledger_api.repository.ledger",
        entityManagerFactoryRef = "ledgerEntityManager",
        transactionManagerRef = "ledgerTransactionManager"
)
@Configuration
public class LedgerDBConfiguration {

    @Value("${spring.datasource.ledger.url}")
    private String url;

    @Value("${spring.datasource.ledger.driver-class-name}")
    private String driverClassName;

    @Value("${spring.datasource.ledger.username}")
    private String username;

    @Value("${spring.datasource.ledger.password}")
    private String password;

    @Primary
    @Bean(name = "ledgerTransactionManager")
    public PlatformTransactionManager ledgerTransactionManager(@Qualifier("ledgerEntityManager") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    @Bean(name = "ledgerEntityManager")
    public LocalContainerEntityManagerFactoryBean ledgerEntityManager(@Qualifier("ledgerDataSource") DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setDataSource(dataSource);
        factory.setPackagesToScan("com.dahyun.cal_ledger_api.repository.ledger");
        factory.setPersistenceUnitName("ledger");
        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        return factory;
    }

    @Bean(name = "ledgerDataSource")
    public HikariDataSource ledgerDataSource() {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(url);
        dataSource.setDriverClassName(driverClassName);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        return dataSource;
    }

}
