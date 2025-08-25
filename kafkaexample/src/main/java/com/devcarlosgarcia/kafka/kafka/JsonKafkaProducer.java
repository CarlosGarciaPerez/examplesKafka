package com.devcarlosgarcia.kafka.kafka;

import com.devcarlosgarcia.kafka.payload.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class JsonKafkaProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(JsonKafkaProducer.class);

    private KafkaTemplate<String, User> kafkaTemplate;

    public JsonKafkaProducer(KafkaTemplate<String, User> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(User userdata){
        LOGGER.info(String.format("Message sent -> %s", userdata.toString()));
        Message<User> menssage = MessageBuilder
                  .withPayload(userdata)
                  .setHeader(KafkaHeaders.TOPIC, "javaguides_json")
                  .build();

        kafkaTemplate.send(menssage);
    }

}
