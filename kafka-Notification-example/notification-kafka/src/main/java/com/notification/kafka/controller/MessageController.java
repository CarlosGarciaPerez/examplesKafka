package com.notification.kafka.controller;

import com.notification.kafka.dto.RequestMessageDTO;
import com.notification.kafka.service.MessageService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public String sendMessage(@RequestBody RequestMessageDTO requestMessageDTO) {
        this.messageService.sendMessage(requestMessageDTO);
        return "Message sent successfully";
    }


}
