package com.iprody.crm.inquiry_service.config;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class KafkaConfig {

    @Value("${spring.kafka.payment-topic}")
    private String PAYMENT_TOPIC;

    @Bean
    public NewTopic createPaymentTopic() {
        return new NewTopic(PAYMENT_TOPIC, 3, (short) 1);
    }

}
