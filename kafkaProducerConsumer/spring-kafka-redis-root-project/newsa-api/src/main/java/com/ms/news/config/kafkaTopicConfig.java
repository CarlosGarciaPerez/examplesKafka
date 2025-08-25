package com.ms.news.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import static com.ms.news.utils.Constants.TOPIC_NAME;

@Configuration
public class kafkaTopicConfig {

    @Bean
    public NewTopic newsTopic(){
        return TopicBuilder.name(TOPIC_NAME).build();
    }

}
