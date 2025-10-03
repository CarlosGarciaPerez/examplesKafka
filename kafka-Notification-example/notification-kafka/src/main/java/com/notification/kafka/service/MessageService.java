package com.notification.kafka.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.notification.kafka.dto.RequestMessageDTO;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class MessageService {

    private static final String TOPIC = "notification";
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public MessageService(KafkaTemplate<String, String> kafkaTemplate,
                          ObjectMapper objectMapper){
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendMessage(RequestMessageDTO requestMessageDTO){
        String message = null;
        try {
            message = objectMapper.writeValueAsString(requestMessageDTO);
            kafkaTemplate.send(TOPIC, message).whenComplete(
                 (res, e)->{
                    if(e == null) {
                        log.info("Message sent successfully");
                    }else {
                        log.error(e.getMessage(), e);
                    }
                 });
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }

}
