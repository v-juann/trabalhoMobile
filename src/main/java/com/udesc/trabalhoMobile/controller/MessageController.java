package com.udesc.trabalhoMobile.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import com.udesc.trabalhoMobile.model.Message;

import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;

public class MessageController {
    private final SimpMessagingTemplate messagingTemplate = null;

    @MessageMapping("/message")
    @SendTo("/chatroom/public")
    public Message sendMessage(@Payload Message message) {
        return message;
    }

    @MessageMapping("/private-message")
    public Message addUser(@Payload Message chatMessage) {
        messagingTemplate.convertAndSendToUser(chatMessage.getDestinatario(), "/private", chatMessage);
        return chatMessage;
    }
}
