package com.vito.akunkeuangan.audit.repository.sql;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.command.ActiveMQQueue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.jms.ConnectionFactory;
import javax.jms.Queue;
import javax.sql.DataSource;

@Configuration
public class AuditDataSourceConfig {

    // DataSource
    @Bean
    @AuditEventDataSource
    @ConfigurationProperties(prefix = "audit.datasource")
    public DataSource auditDataSource() {
        return DataSourceBuilder.create()
                .type(com.zaxxer.hikari.HikariDataSource.class)
                .build();
    }

    // JMS ConnectionFactory (ActiveMQ contoh)
    @Bean
    @AuditEventDataSource
    public ConnectionFactory connectionFactory(
            @Value("${spring.activemq.broker-url}") String brokerUrl,
            @Value("${spring.activemq.user}") String user,
            @Value("${spring.activemq.password}") String password
    ) {
        ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory(brokerUrl);
        factory.setUserName(user);
        factory.setPassword(password);
        return factory;
    }

    // Queue
    @Bean
    @AuditEventQueue
    public Queue auditQueue() {
        return new ActiveMQQueue("auditEventQueue");
    }
}
