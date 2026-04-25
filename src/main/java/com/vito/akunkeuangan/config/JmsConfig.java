package com.vito.akunkeuangan.config;

import javax.jms.ConnectionFactory;
import javax.jms.Destination;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.command.ActiveMQQueue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;
import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.jms.core.JmsTemplate;

@Configuration
public class JmsConfig {

    @Bean
    public Destination siUpdateNotificationsQueue() {
        return new ActiveMQQueue("siUpdateNotifications");
    }

//    @Bean
//    public ConnectionFactory jmsConnectoinFactory() {
//        ActiveMQConnectionFactory activeMQ =
//                new ActiveMQConnectionFactory("tcp://localhost:61617");
//        activeMQ.setUserName("admin");
//        activeMQ.setPassword("admin");
//        CachingConnectionFactory caching =
//                new CachingConnectionFactory(activeMQ);
//
//        caching.setSessionCacheSize(100);
//        caching.setCacheProducers(true);
//        caching.setCacheConsumers(false);
//
//        return caching;
//    }
//
//    @Bean
//    public JmsTemplate jmsTemplate(ConnectionFactory jmsConnectoinFactory) {
//        return new JmsTemplate(jmsConnectoinFactory);
//    }
//
//    @Bean(name = "jmsListenerContainerFactory")
//    public DefaultJmsListenerContainerFactory jmsListenerContainerFactory(
//            ConnectionFactory jmsConnectionFactory) {
//
//        DefaultJmsListenerContainerFactory factory =
//                new DefaultJmsListenerContainerFactory();
//
//        factory.setConnectionFactory(jmsConnectionFactory);
//        factory.setConcurrency("5-20");
//
//        return factory;
//    }
}
