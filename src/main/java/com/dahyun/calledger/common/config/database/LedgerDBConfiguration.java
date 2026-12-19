package com.dahyun.calledger.common.config.database;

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
import java.util.HashMap;
import java.util.Map;

/**
 * packageName    : com.dahyun.calledger.common.config.database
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
        basePackages = {
                "com.dahyun.calledger.repository",
                "com.dahyun.calledger.repositoryImpl"
        },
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

    @Value("${spring.jpa.hibernate.ddl-auto}")
    private String ddlAuto;

    @Value("${spring.jpa.show-sql}")
    private String showSql;

    @Value("${spring.jpa.properties.hibernate.dialect}")
    private String hibernateDialect;

    @Value("${spring.jpa.properties.hibernate.format_sql}")
    private String hibernateFormatSql;

    @Primary
    @Bean(name = "ledgerTransactionManager")
    public PlatformTransactionManager ledgerTransactionManager(@Qualifier("ledgerEntityManager") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }

    @Bean(name = "ledgerEntityManager")
    public LocalContainerEntityManagerFactoryBean ledgerEntityManager(@Qualifier("ledgerDataSource") DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean factory = new LocalContainerEntityManagerFactoryBean();
        factory.setDataSource(dataSource);
        factory.setPackagesToScan("com.dahyun.calledger.entity");
        factory.setPersistenceUnitName("ledger");
        factory.setJpaVendorAdapter(new HibernateJpaVendorAdapter());

        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", ddlAuto);
        properties.put("hibernate.dialect", hibernateDialect);
        properties.put("hibernate.format_sql", hibernateFormatSql);
        properties.put("hibernate.show_sql", showSql);
        factory.setJpaPropertyMap(properties);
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
